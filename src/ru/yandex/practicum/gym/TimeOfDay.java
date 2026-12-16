package ru.yandex.practicum.gym;

import java.util.Objects;

public class TimeOfDay implements Comparable<TimeOfDay> {

    private static final int DAY_START_HOUR = 0;
    private static final int DAY_END_HOUR = 23;

    private static final int TIME_START_MINUTES = 0;
    private static final int TIME_END_MINUTES = 59;

    //часы (от 0 до 23)
    private int hours;
    //минуты (от 0 до 59)
    private int minutes;

    public TimeOfDay(int hours, int minutes) {
        this.minutes = minutes % TIME_END_MINUTES;
        int hoursFromMins = minutes / TIME_END_MINUTES;
        this.hours = (hours + hoursFromMins) % DAY_END_HOUR;
    }

    @Override
    public int compareTo(TimeOfDay o) {
        if (hours != o.hours) return hours - o.hours;
        return minutes - o.minutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TimeOfDay timeOfDay = (TimeOfDay) o;
        return hours == timeOfDay.hours && minutes == timeOfDay.minutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, minutes);
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public static TimeOfDay max(TimeOfDay t1, TimeOfDay t2){
        if (t1.getHours() >= t2.getHours()) return t1;
        else if (t1.getMinutes() >= t2.getMinutes()) return t1;
        else return t2;
    }

    public static TimeOfDay min(TimeOfDay t1, TimeOfDay t2){
        if (t1.getHours() <= t2.getHours()) return t1;
        else if (t1.getMinutes() <= t2.getMinutes()) return t1;
        else return t2;
    }

    private boolean isDayTime(int hours){
        return ((hours >= DAY_START_HOUR)
                && (hours <= DAY_END_HOUR));
    }

    private boolean areCurrectMinutes(int minutes){
        return ((minutes >= TIME_START_MINUTES)
                && (minutes <= TIME_END_MINUTES));
    }
}
