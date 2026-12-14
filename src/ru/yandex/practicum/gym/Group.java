package ru.yandex.practicum.gym;

import java.util.Objects;

public class Group {
    //название группы
    private String title;
    //тип (взрослая или детская)
    private Age age;
    //длительность (в минутах)
    private int duration;

    public Group(String title, Age age, int duration) {
        this.title = title;
        this.age = age;
        this.duration = duration;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null ||
                (obj.getClass() != this.getClass())) return false;
        Group groupWrapperObj = (Group) obj;
        return Objects.equals(title, groupWrapperObj.title)
                && Objects.equals(age, groupWrapperObj.age)
                && Objects.equals(duration, groupWrapperObj.duration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, age, duration);
    }

    public String getTitle() {
        return title;
    }

    public Age getAge() {
        return age;
    }

    public int getDuration() {
        return duration;
    }
}
