/**
 * Noah Pouliot 2332606
 */
public class Month1 {
    private int monthNumber;

    public Month1() {
        this.monthNumber = 1;
    }
    public Month1(int monthNumber) {
        this.monthNumber = monthNumber;
    }
    public Month1(String monthName) {
        switch (monthName.toLowerCase()){
            case "january":this.monthNumber=1;break;
            case "february":this.monthNumber=2;break;
            case "march":this.monthNumber=3;break;
            case "april":this.monthNumber=4;break;
            case "may":this.monthNumber=5;break;
            case "june":this.monthNumber=6;break;
            case "july":this.monthNumber=7;break;
            case "august":this.monthNumber=8;break;
            case "september":this.monthNumber=9;break;
            case "october":this.monthNumber=10;break;
            case "november":this.monthNumber=11;break;
            case "december":this.monthNumber=12;break;
            default:
                System.out.println("Error");
        }
    }

    public int getMonthNumber() {
        return monthNumber;
    }
    public String getMonthName() {
        switch (monthNumber) {
            case 1: return "January";
            case 2: return "February";
            case 3: return "March";
            case 4: return "April";
            case 5: return "May";
            case 6: return "June";
            case 7: return "July";
            case 8: return "August";
            case 9: return "September";
            case 10: return "October";
            case 11: return "November";
            case 12: return "December";
            default: return "Invalid month";
        }
    }
    public void setMonthNumber(int monthNumber) {
        this.monthNumber = monthNumber;
    }
    public String toString() {
        switch (monthNumber) {
            case 1: return "January";
            case 2: return "February";
            case 3: return "March";
            case 4: return "April";
            case 5: return "May";
            case 6: return "June";
            case 7: return "July";
            case 8: return "August";
            case 9: return "September";
            case 10: return "October";
            case 11: return "November";
            case 12: return "December";
            default: return "Invalid month";
        }
    }

    public boolean equals(Month1 otherMonth) {
        return this.monthNumber == otherMonth.monthNumber;
    }
    public boolean greaterThan(Month1 otherMonth) {
        return this.monthNumber > otherMonth.monthNumber;
    }
    public boolean lessThan(Month1 otherMonth) {
        return this.monthNumber < otherMonth.monthNumber;
    }

}
