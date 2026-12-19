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
        Assert.assertEquals(1, dayTimetable.size());
        //Проверить, что за вторник не вернулось занятий
        dayTimetable =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assert.assertEquals(true, dayTimetable.isEmpty());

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
        Assert.assertEquals(1, dayTimetable.size());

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
        Assert.assertEquals(eventAt13And20.size() , dayTimetable.size());

        // Проверить, что за вторник не вернулось занятий
        dayTimetable =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assert.assertEquals(true, dayTimetable.isEmpty());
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
        Assert.assertEquals(1, dayTimetable.size());

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        dayTimetable =
                timetable.getTrainingSessionsForDayAndTime
                        (DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        Assert.assertEquals(true, dayTimetable.isEmpty() );
    }

    @Test
    void timetableShouldContainTwoRecordsAtTheSameTime(){
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession firstTrainingSession = new TrainingSession(group1, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Group group2 = new Group("Водное поло для взрослых", Age.ADULT, 60);
        TrainingSession secondTrainingSession = new TrainingSession(group2, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);

        var currentDaySlot = timetable.getTrainingSessionsForDayAndTime
                (DayOfWeek.MONDAY, new TimeOfDay(13,0));

        Assert.assertEquals(2, currentDaySlot.size());
    }

    @Test
    void falseToAddCurruptedTrainingSession(){
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession secondTrainingSession = new TrainingSession(null, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Assert.assertEquals(false, timetable.addNewTrainingSession(secondTrainingSession));
    }

    private static Timetable eventsTimetableForCoachesCheck(){
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession firstTrainingSession = new TrainingSession(group1, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Group group2 = new Group("Водное поло для взрослых", Age.ADULT, 60);
        TrainingSession secondTrainingSession = new TrainingSession(group2, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);

        return timetable;
    }

    @Test
    void allUniqueCoachesEvents(){
        Timetable timetable = eventsTimetableForCoachesCheck();

        var trainingStaff =
                eventsTimetableForCoachesCheck().getTrainingStaff();

        Assert.assertEquals(1, trainingStaff.getAll().size());
    }

    @Test
    void correctCoachTrainingsCount(){
        Timetable timetable = eventsTimetableForCoachesCheck();

        var trainingStaff =
                eventsTimetableForCoachesCheck().getTrainingStaff();
        Coach c =  trainingStaff.getCoach("Васильев Николай Сергеевич");

        Assert.assertEquals(2, c.getTrainingCount());
    }
}
