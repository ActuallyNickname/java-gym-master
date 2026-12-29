package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashSet<TrainingSession>[][] timetable;
    private TimeOfDay startWorkingDayTime;
    private TimeOfDay endWorkingDayTime;
    private int slotTime;

    private TrainingStaff<Coach> trainingStaff = new TrainingStaff<>();

    public Timetable() {
        this.startWorkingDayTime = new TimeOfDay(0, 0);
        this.endWorkingDayTime = new TimeOfDay(23, 59);
        this.slotTime = 1;

        timetable = new HashSet[TimetableType.WEEK.getSectionsCount()][getSlotsCount()];
    }

    public Timetable(TimeOfDay startWorkingDayTime,
                     TimeOfDay endWorkingDayTime, int slotTime,
                     TimetableType type) {
        if (slotTime == 0) return;

        this.startWorkingDayTime = TimeOfDay.max(startWorkingDayTime, endWorkingDayTime);
        this.endWorkingDayTime = TimeOfDay.min(startWorkingDayTime, endWorkingDayTime);
        this.slotTime = slotTime;

        timetable = new HashSet[type.getSectionsCount()][getSlotsCount()];
    }

    private int getSlotsCount() {
        return getSlotIndex(startWorkingDayTime, endWorkingDayTime);
    }

    private int getSlotIndex(TimeOfDay t1,
                             TimeOfDay t2) {
        return Math.abs(t1.getHours() - t2.getHours()) / slotTime;
    }

    public TrainingStaff<Coach> getTrainingStaff() {
        return this.trainingStaff;
    }


    public boolean addNewTrainingSession(TrainingSession trainingSession) {
        if (trainingSession == null || trainingSession.isCorrupted()) return false;

        int day = trainingSession.getDayOfWeek().getAsArrayIndex();
        int slot = getSlotIndex(trainingSession.getTimeOfDay(), startWorkingDayTime);
        if (timetable[day][slot] == null) {
            timetable[day][slot] = new HashSet<>();
        }
        trainingStaff.addNewbie(trainingSession.getCoach());
        return timetable[day][slot].add(trainingSession);
    }

    public LinkedList<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        int day = dayOfWeek.getAsArrayIndex();

        LinkedList<TrainingSession> result = new LinkedList<>();
        for (HashSet<TrainingSession> daySessions : timetable[day]) {
            if (daySessions == null) continue;
            for (TrainingSession training : daySessions) {
                if (training != null) {
                    result.add(training);
                }
            }

        }
        return result;
    }

    public HashSet<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        int day = dayOfWeek.getAsArrayIndex();
        int slot = getSlotIndex(timeOfDay, startWorkingDayTime);

        HashSet<TrainingSession> sessions = timetable[day][slot];
        if (sessions == null) {
            return timetable[day][slot] = new HashSet<>();
        } else return sessions;
    }


    public void printCountByCoaches() {
        for (Map.Entry<String, Coach> member : trainingStaff.getAll().entrySet()) {
            System.out.printf("%s -- записан на %d тренировок",
                    member.getKey(), member.getValue().getTrainingCount());
        }
    }
}
