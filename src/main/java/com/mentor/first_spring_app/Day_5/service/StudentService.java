package com.mentor.first_spring_app.Day_5.service;

import com.mentor.first_spring_app.Day_5.dto.PageResponse;
import com.mentor.first_spring_app.Day_5.dto.StudentRequestDto;
import com.mentor.first_spring_app.Day_5.dto.StudentResponseDto;
import com.mentor.first_spring_app.Day_5.model.Student;
import com.mentor.first_spring_app.Day_5.repository.StudentRepository;
import com.mentor.first_spring_app.Day_6_Exception.ResourceNotFoundException;
import jakarta.validation.constraints.Max;
import org.apache.logging.log4j.util.PropertySource;
import org.springframework.stereotype.Service;

import java.util.*;

import static java.util.stream.Collectors.toList;

@Service
public class StudentService {

    private final StudentRepository studentRepository;


    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


//    public PageResponse<StudentResponseDto> getStudents(String course, String sortBy, String direction, int page, int size ){
//
//        Comparator<Student> comparator = switch(sortBy.toLowerCase()){
//
//
//            case "id" -> Comparator.comparing(Student::getId);
//            case "name" -> Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER);
//            case "age" -> Comparator.comparingInt(Student::getAge);
//            case "course" -> Comparator.comparing(Student::getCourse , String.CASE_INSENSITIVE_ORDER)
//            default -> throw new IllegalArgumentException("Cannot sort By :" + sortBy);
//
//        };
//
//        if(direction.equalsIgnoreCase("desc")){
//            comparator = comparator.reversed();
//
//        }
//
//        List<Student> filtered = StudentRepository.findAll().stream()
//                .filter(s->course==null || s.getCourse().equalsIgnoreCase(course))
//                .sorted(comparator)
//                .toList();
//
//        page = Math.max(page, 0);
//        size = Math.min(Math.max(size, 1), 50);
//
//        long totalElements = filtered.size();
//        int totalPages =(int) Math.ceil((double) totalElements/size);
//
//
//        List<StudentResponseDto> content = filtered.stream()
//                .skip((long) page*size )
//                .limit(size)
//                .map(this::toResponseDto)
//                .toList();
//
//        boolean last = page >= totalPages - 1;
//
//        return new PageResponse<>(content, page, size, totalElements, totalPages, last);
//
//    }


    public List<StudentResponseDto> getStudents (String sortBy, String direction, int page, int size){

           if(page < 0 || size < 1){
               throw new IllegalArgumentException("Page must be 0 or more, Size must be 1 or more");
           }

         List<Student> all =   new ArrayList<>(studentRepository.findAll());

           if(sortBy.equals("name")){
               all.sort((a,b)-> a.getName().compareToIgnoreCase(b.getName())) ;

           }else if(sortBy.equals("age")){
               all.sort((a,b)-> Integer.compare(a.getAge(), b.getAge()));
           }else if(sortBy.equals("id")){
               all.sort((a,b)->Long.compare(a.getId(), b.getId()));
           }else {
               throw new IllegalArgumentException("Cannot sort by:"+ sortBy);
           }

           if(direction.equalsIgnoreCase("desc")){
               Collections.reverse(all);
           }

           int start = page * size;
           int end = Math.min(start + size, all.size());

           if(start >= all.size()){
               return new ArrayList<>();
           }

           List<StudentResponseDto> result = new ArrayList<>();
           for(Student s : all.subList(start, end)){
               result.add(toResponseDto(s));
           }
           return result;

    }



    public List<StudentResponseDto> getStudentsPage(int page, int size){

        if(page< 0 || size < 1){
             throw new IllegalArgumentException("page must be 0 or more, size must be 1 or more");
        }


       List<Student> all =  studentRepository.findAll();

        int start = page * size;
        int end = Math.min(start + size, all.size());

        if(start >= all.size()){
            return new ArrayList<>();
        }

        List<Student> pageOfStudents = all.subList(start, end);

        List<StudentResponseDto> result = new ArrayList<>();

        for(Student s : pageOfStudents){
            result.add(toResponseDto(s));
        }
        return null;

    }




    public List<StudentResponseDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

//    public Optional<StudentResponseDto> getStudentById(Long id) {
//        return studentRepository.findById(id).map(this::toResponseDto);
//
//        Student student = StudentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Student not found with id: "+ id));
//        return toResponseDto(student);

//    }

    public StudentResponseDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return toResponseDto(student);
    }



    public StudentResponseDto createStudent(StudentRequestDto request) {

        if (request.getAge() < 16) {
            throw new IllegalArgumentException("Student must be at least 16 years old");
        }

        Student student = new Student();
        student.setName(request.getName());
        student.setAge(request.getAge());
        student.setCourse(request.getCourse());
        student.setNic(request.getNic());

        Student saved = studentRepository.save(student);
        return toResponseDto(saved);
    }

//    public boolean deleteStudent(Long id) {
//        return studentRepository.deleteById(id);
//    }

    public void deleteStudent(Long id) {
//        boolean deleted = studentRepository.deleteById(id);
//        if (!deleted) {
//            throw new ResourceNotFoundException("Student not found with id: " + id);
//        }

        if(!studentRepository.existsById(id)){
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }

        studentRepository.deleteById(id);

    }


    private StudentResponseDto toResponseDto(Student student) {
        return new StudentResponseDto(
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getCourse()
        );
    }


}
