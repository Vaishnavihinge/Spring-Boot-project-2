package com.student.mapper;

import com.student.dto.StudentDTO;
import com.student.entity.Student1;

public class StudentMapper {
    public static StudentDTO mapToDTO(Student1 student){
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setCity(student.getCity());
        return dto;
    }
    public static Student1 mapToEntity(StudentDTO dto){
        Student1 student = new Student1();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setCity(dto.getCity());
        return student;
    }
}
