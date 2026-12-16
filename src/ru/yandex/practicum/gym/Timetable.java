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

    TimeOfDay startWorkingDayTime;
    TimeOfDay endWorkingDayTime;
    int slotTime;

    public Timetable (TimeOfDay startWorkingDayTime,
                      TimeOfDay endWorkingDayTime, int slotTime,
                      TimetableType type){
        if (slotTime == 0) return;

        this.startWorkingDayTime = TimeOfDay.max(startWorkingDayTime, endWorkingDayTime);
        this.endWorkingDayTime = TimeOfDay.min(startWorkingDayTime, endWorkingDayTime);
        this.slotTime = slotTime;

        timetable = new HashSet[type.getSectionsCount()]
                [getSlots()];
    }

    private int getSlots() {
        return Math.abs(endWorkingDayTime.getHours() -
                startWorkingDayTime.getHours()) / slotTime;
    }


    public void addNewTrainingSession(TrainingSession trainingSession) {
        // для дня [n][...] будем брать поле
        // index класса enum DayOfWeek
        int day = trainingSession.getDayOfWeek().getAsArrayIndex();
        // для слота [...][n] будем считать слот
        // как целое от делимого на slotTime
        int slot = (trainingSession.getTimeOfDay().getHours() -
                startWorkingDayTime.getHours()) / slotTime;

        timetable[day][slot].add(trainingSession);
    }

    public HashSet<TrainingSession>[] getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable[dayOfWeek.getAsArrayIndex()];
    }

    public HashSet<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        int day = dayOfWeek.getAsArrayIndex();
        int slot = (timeOfDay.getHours()  -
                startWorkingDayTime.getHours()) / slotTime;
        return timetable[day][slot];
    }
}
