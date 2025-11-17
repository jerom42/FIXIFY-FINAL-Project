package com.example.fixify.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DaySchedule implements Serializable {
    private String day;
    private List<TimeSlot> timeSlots;

    public DaySchedule(String day) {
        this.day = day;
        this.timeSlots = new ArrayList<>();
    }

    public void addTimeSlot(String time, boolean available) {
        timeSlots.add(new TimeSlot(day, time, available));
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlot> timeSlots) {
        this.timeSlots = timeSlots;
    }

    // Inner class for TimeSlot
    public static class TimeSlot implements Serializable {
        private String day;
        private String time;
        private boolean available;

        public TimeSlot(String day, String time, boolean available) {
            this.day = day;
            this.time = time;
            this.available = available;
        }

        public String getDay() {
            return day;
        }

        public void setDay(String day) {
            this.day = day;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public boolean isAvailable() {
            return available;
        }

        public void setAvailable(boolean available) {
            this.available = available;
        }
    }
}