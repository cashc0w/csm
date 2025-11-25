
package lab4.pkg2data;

public class Tax {
    public static final int SINGLE_FILER = 0;
    public static final int MARRIED_JOINTLY_OR_QUALIFYING_WIDOW = 1;
    public static final int MARRIED_SEPARATELY = 2;
    public static final int HEAD_OF_HOUSEHOLD = 3;
    public static final int[][][] BRACKETS = new int[][][]{
        {{0, 27050, 65550, 136750, 297350},
        {0, 45200, 109250, 166500, 297350},
        {0, 22600, 54625, 83250, 148675},
        {0, 36250, 93650, 151650, 297350}},
        
        {{0, 8350, 33950, 82250, 171550, 372950},
        {0, 16700, 67900, 137050, 208850, 372950},
        {0, 8350, 33950, 68520, 104425, 186475},
        {0, 11950, 45500, 117450, 190200, 372950}}};
        
    
    public static final double[][] RATES = new double[][]{
        {0.15,0.275,0.305,0.355,0.391},
        {0.1,0.15,0.25,0.28,0.33, 0.35}};
    
    private int filingStatus;
    private int[][] brackets;
    private double[] rates;
    private double taxableIncome;
    private int year;
    
    public Tax() {
        
    }
    public Tax(int year){
        switch(year){
            case 2001:
                this.brackets = BRACKETS[0];
                this.rates = RATES[0];
                break;
            case 2009:
                this.brackets = BRACKETS[1];
                this.rates = RATES[1];
                break;
            default:break;
        }
    }
    public Tax(int filingStatus, int year, double taxableIncome) {
        this.filingStatus = filingStatus;
        switch(year){
            case 2001:
                this.brackets = BRACKETS[0];
                this.rates = RATES[0];
                break;
            case 2009:
                this.brackets = BRACKETS[1];
                this.rates = RATES[1];
                break;
            default:break;
        }
        this.taxableIncome = taxableIncome;
    }

    // Getter and setter methods for each data field
    public int getFilingStatus() {
        return filingStatus;
    }

    public void setFilingStatus(int filingStatus) {
        this.filingStatus = filingStatus;
    }

    public int[][] getBrackets() {
        return brackets;
    }

    public void setBrackets(int[][] brackets) {
        this.brackets = brackets;
    }

    public double[] getRates() {
        return rates;
    }

    public void setRates(double[] rates) {
        this.rates = rates;
    }

    public double getTaxableIncome() {
        return taxableIncome;
    }

    public void setTaxableIncome(double taxableIncome) {
        this.taxableIncome = taxableIncome;
    }

    // Method to calculate and return the tax
    public double getTax() {
        int[] bracket = brackets[filingStatus];
        double tax = 0;
        double income = taxableIncome;
        /*
        brackets must be of format: {0, 27500, 65550, 136750, 297350} (0, upperband.1, upperband.2, ...)
        rates: {0.15,0.275,0.305,0.355,0.391}
        */
        for (int i = 1; i < bracket.length; i++) {
            double range=bracket[i]-bracket[i-1];
            if (taxableIncome <= bracket[i]) {
                tax += income * rates[i-1];
                System.out.println("part bracket reached");
                break;
            } else {
                tax += range * rates[i-1];
                income = taxableIncome-bracket[i];
            }
        }
        if(taxableIncome>bracket[bracket.length-1]){
            tax+=income*rates[rates.length-1];
        }
        System.out.println(income);
        return tax;
    }
}

/*
{27500, 65550, 136750,297350}
*/