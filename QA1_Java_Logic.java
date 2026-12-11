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

class UserAccount{

  private BigDecimal AkaunPersaraan;
  private BigDecimal AKaunSejahtera;
  private BigDecimal AkaunFleksibel;


  public void UserAccount(BigDecimal AkaunPersaraan, BigDecimal AKaunSejahtera, BigDecimal AkaunFleksibel){
    this.AkaunPersaraan = AkaunPersaraan;
    this.AKaunSejahtera = AKaunSejahtera;
    this.AkaunFleksibel = AkaunFleksibel;
  }

  public setter();

  public getter();
}

public class ContributionService{

  private static final BigDecimal WAGE_THRESHOLD = new BigDecimal("5000.00")

  public UserAccount allocateContribution(BigDecimal monthlyWage, int age, boolean isCitizen){

    int employee = 0;
    int employer = 0
    BigDecimal totalContribution = 0;
    UserAccount currentUser = new UserAccount();

    //======== Validate inputs ========
    // age < 14, monthlyWage > 0, monthlyWage != null

    if(age < 14 || age == null ){
      return;
    }

    // ======= Tax Calculation ==================

    // ========== Citizen ==================
    //  (1) If citizen and age < 60: 
    // employee = 11%, 
    // employer = 13% (if wage <= RM5,000)
    // employer = 12% (if wage > RM5,000). 

    if(isCitizen){

      if(age>60){

      }else{

        employee = 11;
        employer = monthlyWage <= 5000 ? 13 : 12;

      }

    // ========= Non-Citizen ===============
    // (2) If non-citizen: employee = 2%, employer = 2%. 


    }else{
      employee = 2;
      employer = 2;
    } 


    // Total monthly EPF contribution
    totalContribution = (monthlyWage * employee) + (monthlyWage * employer);

    // Split across 3 accounts
    // Akaun Persaraan (75%), 
    // Akaun Sejahtera (15%), and 
    // Akaun Fleksibel (10%) for members aged below 55. 
    if(age < 55){
      currentUser.setAkaunPersaraan(totalContribution * 0.75);
      currentUser.setAkaunSejahtera(totalContribution * 0.15);
      currentUser.setAkaunFleksibel(totalContribution * 0.1);
    }
  }
} 


