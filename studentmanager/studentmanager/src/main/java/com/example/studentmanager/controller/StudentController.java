package com.example.studentmanager.controller;

import com.example.studentmanager.entity.Student;
import com.example.studentmanager.repository.StudentRepo;
import com.example.studentmanager.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;


    @GetMapping(value = "/get")
    public List<Student> getStudents() {

        return studentService.getAllStudents();
    }

    @GetMapping(value = "/showAll")
    public List<Student> showAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping(value = "post")
    public void postStudent(@RequestBody Student student) {
         studentService.saveAllStudents(student);
    }

    @PostMapping("/delete")
    public void processStudents(@RequestBody Map<String, Object> payload) {
        String action = String.valueOf(payload.get("action"));
        List<?> ids = (List<?>) payload.get("ids");
        if (action.equals("delete")) {
            for (Object objId : ids) {
                Long id = Long.valueOf(String.valueOf(objId));
                studentService.DeleteID(id);
            }
        } else if (action.equals("update")) {
            Map<String, Object> data = (Map<String, Object>) payload.get("data");
            // burda update əməliyyatını özün yazırsan
        }
    }

}
