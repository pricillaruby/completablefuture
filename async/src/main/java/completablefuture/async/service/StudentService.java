package completablefuture.async.service;

import completablefuture.async.dto.StudentDTO;
import completablefuture.async.entity.StudentEntity;
import completablefuture.async.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.aop.ThrowsAdvice;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class StudentService {

    private StudentRepository studentRepository;

    public StudentEntity getStudent(int id) {
        System.out.println("Student Service Thread : " +Thread.currentThread().getName());
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
        return studentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("id not found"));
    }

    public String addStudent(StudentDTO studentDTO) {
        StudentEntity studentEntity = StudentEntity.builder()
                .name(studentDTO.getName())
                .department(studentDTO.getDepartment()).build();

        studentRepository.save(studentEntity);
        return "Student created successfully";
    }
}
