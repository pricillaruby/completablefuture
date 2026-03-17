package completablefuture.async.service;

import completablefuture.async.dto.CourseDTO;
import completablefuture.async.entity.CourseEntity;
import completablefuture.async.repository.CourseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseEntity getCourse(int id) {
        System.out.println("Course Service Thread: "+ Thread.currentThread().getName());
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
        return courseRepository.findById(id)
                .orElseThrow(()->new RuntimeException("id not found"));
    }

    public String addCourse(CourseDTO courseDTO) {
        CourseEntity courseEntity = CourseEntity.builder()
                .courseName(courseDTO.getCourseName())
                .build();

        courseRepository.save(courseEntity);
        return "Course added successfully";

    }
}
