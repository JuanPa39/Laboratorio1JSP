package org.mypackage.hello;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.time.LocalTime;

public class StudentHandler implements Serializable {

    private String name;
    private String birthDate;

    public StudentHandler() {
        name = null;
        birthDate = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public int getAge() {
        if (birthDate == null || birthDate.isEmpty()) {
            return 0;
        }
        LocalDate birth = LocalDate.parse(birthDate);
        return Period.between(birth, LocalDate.now()).getYears();
    }

    public String getGreeting() {
        int hour = LocalTime.now().getHour();

        if (hour >= 5 && hour < 12) {
            return "Buenos días";
        } else if (hour >= 12 && hour < 18) {
            return "Buenas tardes";
        } else {
            return "Buenas noches";
        }
    }
}