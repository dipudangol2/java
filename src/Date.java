//29.	Create a class Date with three integer instance variables named day, month, year. It has a constructor with three parameters for initializing the instance variables, and it has one-member function named daySinceJan1 (). It computes and returns the number of days since January 1 of the same year, including January 1 and the day in the Date object. For example, if day is a Date object with day = 1, month = 3 and year = 2000, then the call date.daySinceJan1() should return 61 since there are 61 days between the dates of January 1, 2000, and March 1, 2000, including January 1 and March 1. Then define main () method to handle Date class. Don’t forget leap years.
class Date {
    int day;
    int month;
    int year;
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }
    private boolean isLeapYear() {
        return (this.year % 4 == 0 && this.year % 100 != 0) || (this.year % 400 == 0);
    }
    public int daySinceJan1() {
        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeapYear()) {
            daysInMonth[2] = 29;
        }
        int totalDays = 0;
        for (int i = 1; i < this.month; i++) {
            totalDays += daysInMonth[i];
        }
        totalDays += this.day;
        return totalDays;
    }
    public static void main(String[] args) {
        Date leapYearDate = new Date(1, 3, 2000);
        System.out.println("Date: " + leapYearDate.month + "/" + leapYearDate.day + "/" + leapYearDate.year);
        System.out.println("Days since January 1: " + leapYearDate.daySinceJan1());
        Date nonLeapYearDate = new Date(1, 3, 2001);
        System.out.println("Date: " + nonLeapYearDate.month + "/" + nonLeapYearDate.day + "/" + nonLeapYearDate.year);
        System.out.println("Days since January 1: " + nonLeapYearDate.daySinceJan1());
    }
}
