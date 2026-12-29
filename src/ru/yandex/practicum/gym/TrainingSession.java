package ru.yandex.practicum.gym;

import java.util.Objects;

public class TrainingSession {

    //группа
    private Group group;
    //тренер
    private Coach coach;
    //день недели
    private DayOfWeek dayOfWeek;
    //время начала занятия
    private TimeOfDay timeOfDay;

    public TrainingSession(Group group, Coach coach, DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        this.group = group;
        this.coach = coach.setTraining();
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj == null) ||
                (this.getClass() != obj.getClass())) {
            return false;
        }

        TrainingSession trainingSessionWrapperObj = (TrainingSession) obj;
        return (Objects.equals(coach, trainingSessionWrapperObj.coach)
                && Objects.equals(group, trainingSessionWrapperObj.group));
    }

    @Override
    public int hashCode() {
        return (group.hashCode() * 31 + coach.hashCode());
    }

    public Group getGroup() {
        return group;
    }

    public Coach getCoach() {
        return coach;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }

    public boolean isCorrupted() {
        return (this.group == null)
                || (this.coach == null)
                || (this.dayOfWeek == null)
                || (this.timeOfDay == null);
    }
}
