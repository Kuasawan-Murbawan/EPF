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

// double & float use base 2, so 1/3 = 0.333333, so its not accurate, 0.11 is 0.110000000003213
// BigDecimal use base 10, so there will be no 1/3, it is more accurate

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

    //======== Validate inputs ========
    // age < 14, monthlyWage > 0, monthlyWage != null

    // Separate errors
    if(monthlyWage == null || monthlyWage.compareTo(BigDecimal.ZERO)){
      throw new IllegalArgumentException("Monthly wage must be greater than zero")
    }

    if(age < 14 || age ){
      throw new IllegalArgumentException("Age must be above 14");
    }

    // ======= Tax Calculation ==================
    BigDecimal employeeRate;
    BigDecimal employerRate;

    // ========== Citizen ==================
    //  (1) If citizen and age < 60: 
    // employee = 11%, 
    // employer = 13% (if wage <= RM5,000)
    // employer = 12% (if wage > RM5,000). 
    if(!isCitizen){
      employeeRate = new BigDecimal("0.02");
      employerRate = new BigDecimal("0.02");
    }else if(age < 60){
      employeeRate = new BigDecimal("0.11");
      employerRate = monthlyWage > WAGE_THRESHOLD ? new BigDecimal("0.12") : new BigDecimal("0.13");
    }else{
      employeeRate = new BigDecimal.ZERO;
      employerRate = new BigDecimal.ZERO;
    }

    // Total monthly EPF contribution
    BigDecimal employeeShare = monthlyWage.multiply(employeeRate).setScale(2, RoundingMode.HALF_UP);
    BigDecimal employerShare = monthlyWage.multiply(employerRate).setScale(2, RoundingMode.HALF_UP);
    BigDecimal totalContribution = employeeShare.add(employerShare);


    // Split across 3 accounts
    // Akaun Persaraan (75%), 
    // Akaun Sejahtera (15%), and 
    // Akaun Fleksibel (10%) for members aged below 55. 
    if(age < 55){
      
      BigDecimal Sejahtera = totalContribution.multiply(new BigDecimal("0.15")).setScale(2, RoundingMode.HALF_UP);
      BigDecimal Persaraan = totalContribution.multiply(new BigDecimal("0.75")).setScale(2, RoundingMode.HALF_UP);
      BigDecimal Fleksibel = totalContribution.subtract(Sejahtera).subtract(Persaraan); // we subtract to make sure the total will produce the same num

      return new UserAccount(persaraan, sejahtera, fleksibel);      
    }

    return new UserAccount(totalContribution, BigDecimal.ZERO, BigDecimal.ZERO);
  
} 


