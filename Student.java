public class Student extends User implements ProgressTrackable {

    private String enrolledCourse1;
    private String enrolledCourse2;

    public Student(String name, String email, String userId) {
        super(name, email, userId);
    }

    public void enrollCourse(String courseName) {
        if (this.enrolledCourse1 == null) {
            this.enrolledCourse1 = courseName;
        } else if (this.enrolledCourse2 == null) {
            this.enrolledCourse2 = courseName;
        } else {
            System.out.println(getName() + " cannot enroll more than 2 courses.");
        }
    }

    @Override
    public void viewProfile() {
        System.out.println("\n--- Student Profile ---");
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("User ID: " + getUserId());
        System.out.println("Enrolled Courses: " +
            (enrolledCourse1 != null ? enrolledCourse1 : "None") + ", " +
            (enrolledCourse2 != null ? enrolledCourse2 : "None"));
    }

    @Override
    public void trackProgress() {
        System.out.println(getName() + " is tracking progress.");
    }
}
