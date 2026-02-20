package org.acme.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import org.acme.DTO.StudentDTO;
import org.acme.entity.Student;

import java.util.UUID;

@ApplicationScoped
public class StudentMapper {
    public StudentDTO toDTO(Student student){
        if(student == null){
        return  null;
        }
        return new StudentDTO(student.id,
                student.getName(),
                student.getEmail(),
                student.getAge());
    }



    public Student toEntity(StudentDTO dto){
        if(dto == null){
            return  null;
        }
        Student student = new Student();
        if(dto.getId() != null){
            student.id = dto.getId();
        }

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        return student;
    }

}
