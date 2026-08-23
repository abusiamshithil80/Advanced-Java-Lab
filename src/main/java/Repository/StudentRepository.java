package Repository;

import Domain.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(1, "AAA", "aaa@gmail.com", "CSE", 2023));
        students.add(new Student(2, "BBB", "bbb@gmail.com", "BBA", 2024));
        students.add(new Student(3, "CCC", "ccc@gmail.com", "EEE", 2026));
        students.add(new Student(4, "DDD", "ddd@gmail.com", "CSE", 2025));
        students.add(new Student(5, "EEE", "eee@gmail.com", "COE", 2023));

    }

    public List<Student> getStudents(){
        return students;
    }

    public String addStudent(Student student) {
        for (Student s : students) {
            if (s.getStudentEmail()
                    .equalsIgnoreCase(student.getStudentEmail())) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "A student already exists with this email"
                );
            }
        }

        students.add(student);
        return "Student added successfully";
    }

    public List<Student> getByDepartment(String department) {
        return students.stream()
                       .filter(student -> student.getDepartment().equals(department))
                       .toList();
    }

    public Optional<Student> getByStudentId (int id){
        return students.stream()
                       .filter(student -> student.getStudentId() == id )
                       .findFirst();
    }

    public String updateStudentInfo (Student student, int id){
        for (Student s : students){
            if (s.getStudentId() == id){
                s.setStudentName(student.getStudentName());
                s.setStudentEmail(student.getStudentEmail());
                s.setDepartment(student.getDepartment());
                s.setAdmissionYear(student.getAdmissionYear());
            }
        }
        return "Update Student info successfully" ;
    }

    public String deleteStudent(int id){
        Student student = null;
        for (Student s : students){
            if(s.getStudentId() == id){
                 student = s;
            }
        }
        students.remove(student);
        return "Student info deleted" ;
    }

}
