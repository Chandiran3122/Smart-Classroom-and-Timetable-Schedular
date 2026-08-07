package com.smartclassroom.scheduler.modules.department.dto;

import com.smartclassroom.scheduler.modules.department.entity.DepartmentStatus;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class DepartmentUpdateRequest {

    @Size(min = 3, max = 255, message = "Name must be between 3 and 255 characters")
    private String name;

    @Size(max = 50, message = "Short name must be at most 50 characters")
    private String shortName;

    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    private DepartmentType departmentType;
    private String schoolName;
    private String hodUserId;

    @Email(message = "Invalid contact email format")
    private String contactEmail;

    private String contactPhone;
    private String officeLocation;
    private DepartmentStatus status;

    public DepartmentUpdateRequest() {
    }

    public DepartmentUpdateRequest(String name, String shortName, String description, DepartmentType departmentType, String schoolName, String hodUserId, String contactEmail, String contactPhone, String officeLocation, DepartmentStatus status) {
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.departmentType = departmentType;
        this.schoolName = schoolName;
        this.hodUserId = hodUserId;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.officeLocation = officeLocation;
        this.status = status;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public DepartmentType getDepartmentType() { return departmentType; }
    public void setDepartmentType(DepartmentType departmentType) { this.departmentType = departmentType; }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

    public String getHodUserId() { return hodUserId; }
    public void setHodUserId(String hodUserId) { this.hodUserId = hodUserId; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public String getOfficeLocation() { return officeLocation; }
    public void setOfficeLocation(String officeLocation) { this.officeLocation = officeLocation; }

    public DepartmentStatus getStatus() { return status; }
    public void setStatus(DepartmentStatus status) { this.status = status; }
}
