package Service;

import Domain.Course;
import Repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses(){
        return courseRepository.getCourses();
    }

    public String addCourse(Course course){
        return courseRepository.addCourse(course);
    }

    public List<Course> getByCredit(int credit){
        return courseRepository.getByCredit(credit);
    }
}
