package com.student.service;

import com.student.dto.StudentDTO;
import com.student.entity.Student1;
import com.student.mapper.StudentMapper;
import com.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository){

        this.repository = repository;
    }
    @Override
    public StudentDTO createStudent(StudentDTO dto) {
        Student1 student1 = StudentMapper.mapToEntity(dto);
        Student1 savedStudent1 = repository.save(student1);
        return StudentMapper.mapToDTO(savedStudent1);
    }
    @Override
    public StudentDTO getStudentById(Long id){
        Student1 student1 = repository.findById(id).orElseThrow();
        return StudentMapper.mapToDTO(student1);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student1> students = repository.findAll();
        return students.stream().map(StudentMapper::mapToDTO).collect(Collectors.toList());
    }


}
