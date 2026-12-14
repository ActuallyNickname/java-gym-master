package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {
    // "Не забудьте учесть, что в одно время может
    // начинаться сразу несколько тренировок!"
    // 1. HashSet для измежания коллизий и быстродействия
    // буду пользоваться двумерным массивом --
    // 2. ограничений по памяти нет,
    // + ну и это же расписание: по идее могут быть заняты все слоты
    // 3. Set поможет исключить на уровне
    // модели обработки дубликаты (Если говорить про MVC)
    private HashSet<TrainingSession>[][] timetable;

    public Timetable (int startWorkingDayTime,
                      int endWorkingDayTime, int slotTime,
                      TimetableType type){
        // валидация разницы старт и енд и слот не ноль
        timetable = new HashSet[type.getSectionsCount()]
                [getSlots(startWorkingDayTime,
                endWorkingDayTime, slotTime)];
    }

    private int getSlots(int startWorkDayTime,
                         int endWorkingDayTime, int slotTime) {
        return Math.abs(endWorkingDayTime - startWorkDayTime) / slotTime;
    }


    public void addNewTrainingSession(TrainingSession trainingSession) {
        // для дня [n][...] будем брать поле
        // index класса enum DayOfWeek
        int day = trainingSession.getDayOfWeek().getAsArrayIndex();
        // для слота [...][n] будем считать слот
        // как целое от делимого на slotTime
        int slot = trainingSession.getTimeOfDay();

        timetable[day][slot].add(trainingSession);
    }

    public HashSet<TrainingSession>[] getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        return timetable[dayOfWeek.getAsArrayIndex()];
    }

    public HashSet<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        int day = dayOfWeek.getAsArrayIndex();
        int slot = timeOfDay;
        return timetable[day][slot];
    }
}
