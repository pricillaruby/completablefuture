package completablefuture.async.service;

import completablefuture.async.entity.CourseEntity;
import completablefuture.async.entity.DashboardEntity;
import completablefuture.async.entity.StudentEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@AllArgsConstructor
public class DashboardService {

    private final StudentService studentService;
    private final CourseService courseService;

    public DashboardEntity getInfo(int id) {
        long startTime = System.currentTimeMillis();
//        StudentEntity studentEntity = studentService.getStudent(id);
//        CourseEntity courseEntity = courseService.getCourse(id);

        CompletableFuture<StudentEntity> studentFuture = CompletableFuture.supplyAsync(() -> studentService.getStudent(id));
        CompletableFuture<CourseEntity> courseFuture = CompletableFuture.supplyAsync(() -> courseService.getCourse(id));

        DashboardEntity dashboardEntity = studentFuture.thenCombine(courseFuture , (student , course) ->
                new DashboardEntity(student,course)).join();

        System.out.println("Dashboard Service Thread: " +Thread.currentThread().getName());

        long endTime = System.currentTimeMillis();
        System.out.println("Time Taken: " + (endTime - startTime));

        //return new DashboardEntity(studentEntity,courseEntity);
        return dashboardEntity;
    }
}
