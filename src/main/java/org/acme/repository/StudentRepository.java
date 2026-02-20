package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.entity.Student;

import java.util.List;

@ApplicationScoped
public class StudentRepository implements PanacheRepository<Student> {

    public List<Student> findbyName(String name) {
        return find("name", name).list();

    }
//    public Student findStudentwithHighestGrade(){
//        return find("""
//                SELECT s from Student s
//                JOIN s.grades g
//                ORDER BY g DESC
//                """).firstResult();
//    }

}
