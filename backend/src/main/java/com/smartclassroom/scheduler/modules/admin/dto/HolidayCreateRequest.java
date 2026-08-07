package com.smartclassroom.scheduler.modules.admin.dto;

import com.smartclassroom.scheduler.modules.admin.entity.HolidayType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class HolidayCreateRequest {

    @NotBlank(message = "Holiday name is required")
    private String name;

    @NotNull(message = "Holiday date is required")
    private LocalDate holidayDate;

    private HolidayType holidayType = HolidayType.NATIONAL;
    private Boolean isRecurring = false;
    private String description;

    public HolidayCreateRequest() {
    }

    public HolidayCreateRequest(String name, LocalDate holidayDate, HolidayType holidayType, Boolean isRecurring, String description) {
        this.name = name;
        this.holidayDate = holidayDate;
        this.holidayType = holidayType != null ? holidayType : HolidayType.NATIONAL;
        this.isRecurring = isRecurring != null ? isRecurring : false;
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
