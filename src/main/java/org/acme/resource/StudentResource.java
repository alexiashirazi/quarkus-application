package org.acme.resource;


import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.DTO.StudentDTO;
import org.acme.service.StudentService;

import java.util.List;

@Path("/students")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StudentResource {

    @Inject
    StudentService studentService;

    @GET
    public List<StudentDTO> getAllStudents(){
        return studentService.getStudents();
    }

    @GET
    @Path("/{id}")
    public StudentDTO getStudentById(@PathParam("id") Long id){
        return studentService.getStudent(id);
    }

    @POST
    @Transactional
    public StudentDTO create(@Valid StudentDTO dto) {
        System.out.println("calling create");
        return studentService.createStudent(dto);
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        studentService.deleteStudent(id);
    }



}
