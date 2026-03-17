package completablefuture.async.controller;

import completablefuture.async.dto.CourseDTO;
import completablefuture.async.dto.StudentDTO;
import completablefuture.async.entity.CourseEntity;
import completablefuture.async.entity.StudentEntity;
import completablefuture.async.service.CourseService;
import completablefuture.async.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping("/addcourse")
    public String addCourse(@RequestBody CourseDTO courseDTO){
        return courseService.addCourse(courseDTO);
    }

    @GetMapping("/getcourse/{id}")
    public CourseEntity getCourse(@PathVariable int id){
        return courseService.getCourse(id);
    }
}
