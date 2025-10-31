package com.example.medication.dto;

public class ScheduleResponse {
    private Long id;
    private String time;
    private boolean taken;

    public ScheduleResponse(Long id, String time, boolean taken) {
        this.id = id;
        this.time = time;
        this.taken = taken;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public boolean isTaken() { return taken; }
    public void setTaken(boolean taken) { this.taken = taken; }
}
