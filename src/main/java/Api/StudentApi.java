package Api;

import Domain.Student;
import Service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentApi {

    private StudentService studentService;

    public StudentApi(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getStudents(){
        return studentService.getStudents();
    }

    @PostMapping
    public String addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @GetMapping("?department={department}")
    public List<Student> getByDepartment(@PathVariable String department){
        return studentService.getByDepartment(department);
    }

    @GetMapping("/{id}")
    public Optional<Student> getByStudentId (@PathVariable int id){
        return studentService.getByStudentId(id);
    }

    @PutMapping("/{id}")
    public String updateStudentInfo (@RequestBody Student student, @PathVariable int id){
        return studentService.updateStudentInfo(student, id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(int id){
        return studentService.deleteStudent(id);
    }
}
