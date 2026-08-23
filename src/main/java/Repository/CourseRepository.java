package Repository;

import Domain.Course;
import Domain.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    static List<Course> courses = new ArrayList<>();

    static {
        courses.add(new Course(11, "cs011", "OOP1", 3, "xxx", 40));
        courses.add(new Course(22, "mat101", "MATH1", 2, "yyy", 40));
        courses.add(new Course(33, "cs201", "OOP2", 4, "zzz", 30));
        courses.add(new Course(44, "eee102", "DLC", 1, "www", 40));

    }

    public List<Course> getCourses(){
        return courses;
    }

    public String addCourse(Course course) {
        boolean codeExists = courses.stream()
                .anyMatch(c -> c.getCourseCode()
                        .equalsIgnoreCase(course.getCourseCode()));

        if (codeExists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Course code already exists: " + course.getCourseCode()
            );
        }

        courses.add(course);
        return "Course added successfully";
    }

    public List<Course> getByCredit(int credit) {
        return courses.stream()
                      .filter(course -> course.getCredit() >= credit)
                      .toList();
    }
}
