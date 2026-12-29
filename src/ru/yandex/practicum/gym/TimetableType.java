package ru.yandex.practicum.gym;

public enum TimetableType {
    WEEK(DayOfWeek.getWeekSize());

    private final int sections;

    TimetableType(int sections) {
        this.sections = sections;
    }

    public int getSectionsCount() {
        return this.sections;
    }
}
