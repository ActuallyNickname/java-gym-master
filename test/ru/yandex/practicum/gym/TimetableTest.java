package ru.yandex.practicum.gym;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        LinkedList<TrainingSession> dayTimetable =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assert.assertEquals(dayTimetable.size(), 1);
        //Проверить, что за вторник не вернулось занятий
        dayTimetable =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assert.assertEquals((dayTimetable.isEmpty()), true);

    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        LinkedList<TrainingSession> dayTimetable =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assert.assertEquals(dayTimetable.size(), 1);

        // Проверить, что за четверг вернулось два занятия
        // в правильном порядке: сначала в 13:00, потом в 20:00
        List<TimeOfDay> eventAt13And20 = new LinkedList<>(){{
            add(new TimeOfDay(13, 0));
            add(new TimeOfDay(20, 0));
        }};
        dayTimetable = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        while (!eventAt13And20.isEmpty()){
            Assert.assertEquals
                    (dayTimetable.removeFirst().getTimeOfDay(), eventAt13And20.removeFirst());
        }
        Assert.assertEquals(dayTimetable.size(),eventAt13And20.size());

        // Проверить, что за вторник не вернулось занятий
        dayTimetable =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assert.assertEquals(dayTimetable.isEmpty(), true);
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        HashSet<TrainingSession> dayTimetable =
                timetable.getTrainingSessionsForDayAndTime
                        (DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        Assert.assertEquals(dayTimetable.size(), 1);

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        dayTimetable =
                timetable.getTrainingSessionsForDayAndTime
                        (DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        Assert.assertEquals(dayTimetable.isEmpty(), true);
    }
}
