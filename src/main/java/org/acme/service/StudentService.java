package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.acme.DTO.StudentDTO;
import org.acme.entity.Student;
import org.acme.mapper.StudentMapper;
import org.acme.repository.StudentRepository;

import java.util.List;

@ApplicationScoped
public class StudentService {

    @Inject
    StudentRepository repository;

    @Inject
    StudentMapper mapper;

    public List<StudentDTO> getStudents() {
        return repository.listAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public StudentDTO getStudent(Long id){
        return mapper.toDTO(repository.findById(id));

    }

    @Transactional
    public StudentDTO createStudent(@Valid StudentDTO dto){
        Student student = mapper.toEntity(dto);
        repository.persist(student);
        System.out.println(mapper.toDTO(student));
        return mapper.toDTO(student);

    }

    @Transactional
    public void deleteStudent(Long id){
        repository.deleteById(id);
    }

}
