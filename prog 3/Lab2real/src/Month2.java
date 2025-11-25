/**
 * Noah Pouliot 2332606
 */
public class Month2 {

    private int monthNumber;

    public Month2() {
        this.monthNumber = 1;
    }

    public Month2(int monthNumber) throws InvalidMonthNumberException{
        if(monthNumber>0 && monthNumber<13){
            this.monthNumber = monthNumber;
        }else
            throw new InvalidMonthNumberException();
    }

    public Month2(String monthName) throws InvalidMonthNameException {
        switch (monthName.toLowerCase()) {
            case "january":
                this.monthNumber = 1;
                break;
            case "february":
                this.monthNumber = 2;
                break;
            case "march":
                this.monthNumber = 3;
                break;
            case "april":
                this.monthNumber = 4;
                break;
            case "may":
                this.monthNumber = 5;
                break;
            case "june":
                this.monthNumber = 6;
                break;
            case "july":
                this.monthNumber = 7;
                break;
            case "august":
                this.monthNumber = 8;
                break;
            case "september":
                this.monthNumber = 9;
                break;
            case "october":
                this.monthNumber = 10;
                break;
            case "november":
                this.monthNumber = 11;
                break;
            case "december":
                this.monthNumber = 12;
                break;
            default:
                throw new InvalidMonthNameException();
        }
    }


    public int getMonthNumber() {
        return monthNumber;
    }

    public String getMonthName() throws InvalidMonthNumberException{
        switch (monthNumber) {
            case 1:
                return "January";
            case 2:
                return "February";
            case 3:
                return "March";
            case 4:
                return "April";
            case 5:
                return "May";
            case 6:
                return "June";
            case 7:
                return "July";
            case 8:
                return "August";
            case 9:
                return "September";
            case 10:
                return "October";
            case 11:
                return "November";
            case 12:
                return "December";
            default:
                throw new InvalidMonthNumberException();
        }
    }

    public void setMonthNumber(int monthNumber) throws InvalidMonthNumberException{
        if(monthNumber>0 && monthNumber<13){
            this.monthNumber = monthNumber;
        }else
            throw new InvalidMonthNumberException();

    }

    public String toString() {
        switch (monthNumber) {
            case 1:
                return "January";
            case 2:
                return "February";
            case 3:
                return "March";
            case 4:
                return "April";
            case 5:
                return "May";
            case 6:
                return "June";
            case 7:
                return "July";
            case 8:
                return "August";
            case 9:
                return "September";
            case 10:
                return "October";
            case 11:
                return "November";
            case 12:
                return "December";
            default:
                return "Invalid month";
        }
    }

    public boolean equals(Month2 otherMonth) {
        return this.monthNumber == otherMonth.monthNumber;
    }

    public boolean greaterThan(Month2 otherMonth) {
        return this.monthNumber > otherMonth.monthNumber;
    }

    public boolean lessThan(Month2 otherMonth) {
        return this.monthNumber < otherMonth.monthNumber;
    }


}
