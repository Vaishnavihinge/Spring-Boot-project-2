package com.student.service;

import com.student.dto.StudentDTO;
import com.student.entity.Student1;

import java.util.List;


public interface StudentService {
    StudentDTO createStudent(StudentDTO dto);

    StudentDTO getStudentById(Long id);

    List<StudentDTO> getAllStudents();
}
