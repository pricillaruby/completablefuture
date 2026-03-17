package completablefuture.async.entity;

import completablefuture.async.service.CourseService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DashboardEntity {
    private StudentEntity studentEntity;
    private CourseEntity courseEntity;
}
