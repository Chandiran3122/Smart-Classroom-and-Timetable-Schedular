package com.smartclassroom.scheduler.modules.admin.dto;

import com.smartclassroom.scheduler.modules.admin.entity.HolidayType;

import java.time.LocalDate;

public class HolidayUpdateRequest {

    private String name;
    private LocalDate holidayDate;
    private HolidayType holidayType;
    private Boolean isRecurring;
    private String description;

    public HolidayUpdateRequest() {
    }

    public HolidayUpdateRequest(String name, LocalDate holidayDate, HolidayType holidayType, Boolean isRecurring, String description) {
        this.name = name;
        this.holidayDate = holidayDate;
        this.holidayType = holidayType;
        this.isRecurring = isRecurring;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getHolidayDate() { return holidayDate; }
    public void setHolidayDate(LocalDate holidayDate) { this.holidayDate = holidayDate; }

    public HolidayType getHolidayType() { return holidayType; }
    public void setHolidayType(HolidayType holidayType) { this.holidayType = holidayType; }

    public Boolean getIsRecurring() { return isRecurring; }
    public void setIsRecurring(Boolean isRecurring) { this.isRecurring = isRecurring; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
