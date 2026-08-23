package Domain;

public class Course {

    private int courseId;
    private String courseCode;
    private String title;
    private int credit;
    private String instructor;
    private int capacity;

    public Course(int courseId, String courseCode, String title, int credit, String instructor, int capacity) {
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.title = title;
        this.credit = credit;
        this.instructor = instructor;
        this.capacity = capacity;
    }


    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", courseCode='" + courseCode + '\'' +
                ", title='" + title + '\'' +
                ", credit=" + credit +
                ", instructor='" + instructor + '\'' +
                ", capacity=" + capacity +
                '}';
    }
}
