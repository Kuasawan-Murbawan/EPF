/*
  Prompt: You are given two Microsoft SQL Server tables:
• `Employers(employer_id, company_name, status)`
• `Contributions(contrib_id, employer_id, member_id, wage_month, expected_amount, paid_amount, paid_date)`

  Write a T-SQL query to find the TOP 10 active employers for `wage_month = '2026-10'` whose total `paid_amount` 
  is less than their total `expected_amount` (including employers who made NO payment rows at all), ordered by 
  the largest shortfall.

*/

/*
    After Attempt 1:
    1. fix null problem
        - use isNull(var, 0)
        - so if var == null, it will return 0
    2. select e.employer_id
        - in group by, we use c.employer_id, so the select must follow the same thing
    3. if an employer dont conrtibute in 2026-10, it will filter out from the table
        - we want them to include in this table bc they may be missing payments,
        - WHERE statement will filter out data AFTER we join them, so although we left join employers (all employers is present),
          but if the employer dont pay on 2026-10, it will still be filtered out
        - solution = put '2026-10' in join clause so that only 2026-10 contributions is join, then left join all employers
    4. currently we group by contributions.employer_id
        - but if we use id from contributions, all the payment that have no id will have 1 singular employer_id, 
        - we still want to know each companies that havent pay
        - so group by employer.employer_id
    5. if we want to display data of a grouped rows, we must also specify in group by,
        - so we mention employer name in group by
    6. becuase we just order by shortfall desc, the overpaid employer will be at the top
        - so use having

*/

SELECT TOP 10 
  e.employer_id,  -- must follow the group by clause
  e.employer_name
  ISNULL(SUM(c.expected_amount)) AS total_expected,
  ISNULL(SUM(c.paid_amount)) AS total_paid,
  ISNULL(SUM(c.expected_amount), 0) - ISNULL(SUM(c.paid_amount), 0) AS shortfall
FROM Employers e
LEFT JOIN Contributions c         -- use left join bc need to include employer who made no payments, so contribution will be no record
  ON e.employer_id = c.employer_id 
  AND c.wage_month = '2026-10'
WHERE e.status = 'active' 
GROUP BY 
  e.employer_id,
  e.employer_name
HAVING 
  ISNULL(SUM(c.paid_amount), 0) < ISNULL(SUM(c.expected_amount), 0)
  OR COUNT(c.contrib_id) = 0
ORDER BY shortfall DESC