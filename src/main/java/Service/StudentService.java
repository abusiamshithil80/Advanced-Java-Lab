package Service;

import Domain.Student;
import Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getStudents(){
        return studentRepository.getStudents();
    }

    public String addStudent(Student student){
        return studentRepository.addStudent(student);
    }

    public List<Student> getByDepartment(String department){
        return studentRepository.getByDepartment(department);
    }

    public Optional<Student> getByStudentId (int id){
        return studentRepository.getByStudentId(id);
    }

    public String updateStudentInfo (Student student, int id){
        return studentRepository.updateStudentInfo(student, id);
    }

    public String deleteStudent(int id){
        return studentRepository.deleteStudent(id);
    }
}
