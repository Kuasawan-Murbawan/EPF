/*
  Prompt: You are given two Microsoft SQL Server tables:
• `Employers(employer_id, company_name, status)`
• `Contributions(contrib_id, employer_id, member_id, wage_month, expected_amount, paid_amount, paid_date)`

  Write a T-SQL query to find the TOP 10 active employers for `wage_month = '2026-10'` whose total `paid_amount` 
  is less than their total `expected_amount` (including employers who made NO payment rows at all), ordered by 
  the largest shortfall.

*/

SELECT TOP 10 
  e.employer_id, 
  (sum(c.expected_amount) - sum(c.paid_amount)) as shortfall
FROM Employers e
LEFT JOIN Contributions c         -- use left join bc need to include employer who made no payments, so contribution will be no record
ON e.employer_id = c.employer_id
WHERE e.status = 'active' AND wage_month = '2026-10'
GROUP BY c.employer_id
ORDER BY shortfall DESC