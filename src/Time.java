//27.	Write a Java program to add two Time(hr,min,sec) objects
class Time {
    int hours;
    int minutes;
    int seconds;
    public Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }
    public void displayTime() {
        System.out.printf("%02d:%02d:%02d\n", hours, minutes, seconds);
    }
    public static Time add(Time t1, Time t2) {
        int totalSeconds = t1.seconds + t2.seconds;
        int totalMinutes = t1.minutes + t2.minutes;
        int totalHours = t1.hours + t2.hours;
        if (totalSeconds >= 60) {
            totalMinutes += totalSeconds / 60;
            totalSeconds = totalSeconds % 60;
        }
        if (totalMinutes >= 60) {
            totalHours += totalMinutes / 60;
            totalMinutes = totalMinutes % 60;
        }

        return new Time(totalHours, totalMinutes, totalSeconds);
    }
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        Time time1 = new Time(2, 45, 30);
        System.out.print("Time 1: ");
        time1.displayTime();
        Time time2 = new Time(3, 20, 45);
        System.out.print("Time 2: ");
        time2.displayTime();
        Time sumTime = add(time1, time2);
        System.out.print("Sum of times: ");
        sumTime.displayTime();
    }

}


