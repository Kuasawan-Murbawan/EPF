/*
  ======= Part A: Practical Programming & Core Business Logic (Java / JavaScript)  ================
  
  Question A1 (Statutory Contribution & 3-Account Allocation Engine)

  Prompt: Write a clean Java method `allocateContribution(BigDecimal monthlyWage, int age, boolean isCitizen)` 
  that calculates the total monthly EPF contribution and splits it across Akaun Persaraan (75%), Akaun Sejahtera (15%), 
  and Akaun Fleksibel (10%) for members aged below 55. 
  
  Rules:  (1) If citizen and age < 60: employee = 11%, employer = 13% (if wage <= RM5,000) or 12% (if wage > RM5,000). 
          (2) If non-citizen: employee = 2%, employer = 2%. 
          (3) Validate invalid inputs (null/negative wage, age < 14). 
          (4) Explain why `double` must NOT be used and how you handle rounding so the 3 account splits ALWAYS sum 
              exactly to the total contribution.

*/

var allocateContribution = function(BigDecimal monthlyWage, int age, boolean isCitizen){

  int employee = 0;
  int employer = 0

  //======== Validate inputs ========
  // age < 14, monthlyWage > 0, monthlyWage != null
  if(age < 14 || age == null ){
    return 0;
  }

  // ======= Tax Calculation ==================

  // ========== Citizen ==================
  //  (1) If citizen and age < 60: employee = 11%, employer = 13% (if wage <= RM5,000) or 12% (if wage > RM5,000). 

  if(isCitizen){



  }else{

  }

  // ========= Non-Citizen ===============
  // (2) If non-citizen: employee = 2%, employer = 2%. 


  


  // Total monthly EPF contribution

  // Split across 3 accounts
}

