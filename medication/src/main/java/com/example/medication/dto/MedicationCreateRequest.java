package com.example.medication.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class MedicationCreateRequest {
    @NotBlank private String name;
    private String dose;
    private String timing;
    @NotEmpty private List<String> schedules;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDose() { return dose; }
    public void setDose(String dose) { this.dose = dose; }

    public String getTiming() { return timing; }
    public void setTiming(String timing) { this.timing = timing; }

    public List<String> getSchedules() { return schedules; }
    public void setSchedules(List<String> schedules) { this.schedules = schedules; }
}

