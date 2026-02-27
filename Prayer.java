

public class Prayer {
    String name;
    int hour;
    int min;


    public Prayer(String name, int hour, int minute) {
        this.name = name;
        this.hour = hour;
        this.min = minute;
    }
    public String getName() {
        return name;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return min;
    }
}
