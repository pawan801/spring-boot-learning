package com.mentor.first_spring_app.Day_5.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public class StudentRequestDto {

    @Schema(description = "Student's Full Name", example = "Nimal Perera")
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be 2 and 50 Characters")
    private String name;

    @Min(value = 16, message = "Age must be at least 16 ")
    @Max(value = 100, message = "Age must be 100 or less")
    private int age;
    @NotBlank(message = "Course is required")
    private String course;

    @Schema(description = "Student's NIC Number", example = "200329293932")
    @NotBlank(message = "NIC is required")
    @Pattern(regexp = "^(\\d{9}[VvXx]|\\d{12})$", message = "NIC must be 9 digits + V")
    private String nic;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getNic() {
        return nic;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }
}
