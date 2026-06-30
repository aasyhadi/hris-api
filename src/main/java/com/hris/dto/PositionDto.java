package com.hris.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PositionDto {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Department is required")
    private Long departmentId;

    public PositionDto() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(
            String title) {

        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description) {

        this.description = description;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(
            Long departmentId) {

        this.departmentId = departmentId;
    }
}