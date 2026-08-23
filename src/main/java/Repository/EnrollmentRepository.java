package Repository;

import Domain.Course;
import Domain.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    static List<Enrollment> enrollments = new ArrayList<>();

    static {
        enrollments.add(new Enrollment(111, 1, 11, 9, 3.00));
        enrollments.add(new Enrollment(222, 2, 11, 7, 3.50));
        enrollments.add(new Enrollment(333, 3, 22, 3, 2.70));
        enrollments.add(new Enrollment(444, 4, 33, 9, 2.90));
        enrollments.add(new Enrollment(555, 5, 44, 4, 3.10));
        enrollments.add(new Enrollment(666, 1, 33, 5, 3.30));
        enrollments.add(new Enrollment(777, 2, 22, 8, 3.40));
        enrollments.add(new Enrollment(888, 5, 33, 6, 2.00));


    }
}
