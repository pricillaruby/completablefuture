package completablefuture.async.controller;

import completablefuture.async.dto.StudentDTO;
import completablefuture.async.entity.StudentEntity;
import completablefuture.async.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/addstudent")
    public String addStudent(@RequestBody StudentDTO studentDTO){
        return studentService.addStudent(studentDTO);
    }

    @GetMapping("/getstudent/{id}")
    public StudentEntity getStudent(@PathVariable int id){
        return studentService.getStudent(id);
    }
}
