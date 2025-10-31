package com.example.medication.dto;

import java.util.List;

public class MedicationResponse {
    private Long id;
    private String name;
    private String dose;
    private String timing;
    private List<ScheduleResponse> schedules;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() {return name; }
    public void setName(String name) {this.name = name; }

    public String getDose() {return dose; }
    public void setDose(String dose) {this.dose = dose; }

    public String getTiming() {return timing; }
    public void setTiming(String timing) { this.timing = timing; }

    public List<ScheduleResponse> getSchedules() {return schedules; }
    public void setSchedules(List<ScheduleResponse> schedules) {this.schedules = schedules;}


}
