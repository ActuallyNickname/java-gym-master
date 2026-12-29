package ru.yandex.practicum.gym;

import java.util.*;

public class TrainingStaff<T extends Coach> {

    private Map<String, T> staff = new HashMap<>();
    

    public TrainingStaff() {
    }

    public TrainingStaff(List<T> list) {
        for (T coach : list) {
            addNewbie(coach);
        }
    }

    private String createKey(T c) {
        return (c.getSurname() + " " + c.getName() + " " + c.getMiddleName());
    }

    public T getCoach(String c) {
        return staff.get(c);
    }

    public void addNewbie(T c) {
        staff.put(
                (createKey(c)), c);
    }

    public T removeCoach(T c) {
        return staff.remove(createKey(c));
    }

    public Map<String, T> getAll() {
        return staff;
    }
}
