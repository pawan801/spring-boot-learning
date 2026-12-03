package com.mentor.first_spring_app.Day_5.controller;

import com.mentor.first_spring_app.Day_5.dto.StudentRequestDto;
import com.mentor.first_spring_app.Day_5.dto.StudentResponseDto;
import com.mentor.first_spring_app.Day_5.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="Students", description ="Student Management endpoint")
@RestController
@RequestMapping("api/v2/students")
public class StudentV2Controller {

    private final StudentService studentService;

    public StudentV2Controller(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentResponseDto> getAll(
            @RequestParam(defaultValue = "id") String sortBy,
             @RequestParam(defaultValue="asc") String direction,
            @RequestParam(defaultValue = "0") int page,
           @RequestParam(defaultValue = "10") int size) {
        return studentService.getStudents(sortBy,direction,page,size);
    }






    @Operation(summary = "Get a Student By id")
    @ApiResponse(responseCode = "200", description = "Student Found")
    @ApiResponse(responseCode = "404", description="Student Not Found")
    @GetMapping("/{id}")
    public StudentResponseDto getById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @Operation(summary = "Create a new Student account")
    @PostMapping
    public ResponseEntity<StudentResponseDto> create(@Valid  @RequestBody StudentRequestDto request){

        StudentResponseDto created = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Deleted Student account")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

}
