package ru.yandex.practicum.gym;

public enum DayOfWeek {
    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7);

    private final int index;

    DayOfWeek(int index) {
        this.index = index;
    }

    public int getAsArrayIndex() {
        return getIndex() - 1;
    }

    public int getIndex() {
        return this.index;
    }

    private static final int SIZE = countWeekSize();

    public static int getWeekSize() {
        return SIZE;
    }

    private static int countWeekSize() {
        int i = 0;
        for (DayOfWeek value : DayOfWeek.values()) {
            i++;
        }
        return i;
    }

}
