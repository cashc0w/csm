import java.util.Date;
public class NewLoan {
    private double annualInterestRate;
    private int numberOfYears;
    private double loanAmount;
    private Date loanDate;

    // Default values
    public NewLoan() {
        this(2.5, 1, 1000);
    }
    
    public NewLoan(double annualInterestRate, int numberOfYears, double loanAmount) {
        if(annualInterestRate<=0){
            throw new IllegalArgumentException("Annual interest rate must be positive");
        }
        else{this.annualInterestRate = annualInterestRate;}
        if(numberOfYears<=0){
            throw new IllegalArgumentException("Annual interest rate must be positive");
        }
        else{this.numberOfYears = numberOfYears;}
        if(loanAmount<=0){
            throw new IllegalArgumentException("Annual interest rate must be positive");
        }
        else{this.loanAmount = loanAmount;}
        this.loanDate = new Date();
    }

    // Getters
    public double getAnnualInterestRate() {
        return annualInterestRate;
    }
    public int getNumberOfYears() {
        return numberOfYears;
    }
    public double getLoanAmount() {
        return loanAmount;
    }
    public Date getLoanDate() {
        return loanDate;
    }

    // Setters
    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }
    public void setNumberOfYears(int numberOfYears) {
        this.numberOfYears = numberOfYears;
    }
    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    //calculations
    public double getMonthlyPayment() {
        double monthlyInterestRate = annualInterestRate / 1200;
        double monthlyPayment = loanAmount * monthlyInterestRate / (1 - (1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12)));
        return monthlyPayment;
    }

    public double getTotalPayment() {
        return getMonthlyPayment() * numberOfYears * 12;
    }
}
