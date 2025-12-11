public class Instructor extends User {

    private String createdCourse1;
    private String createdCourse2;

    public Instructor(String name, String email, String userId) {
        super(name, email, userId);
    }

    public void createCourse(String courseName) {
        if (this.createdCourse1 == null) {
            this.createdCourse1 = courseName;
        } else if (this.createdCourse2 == null) {
            this.createdCourse2 = courseName;
        } else {
            System.out.println(getName() + " cannot create more than 2 courses.");
        }
    }

    @Override
    public void viewProfile() {
        System.out.println("\n--- Instructor Profile ---");
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("User ID: " + getUserId());
        System.out.println("Created Courses: " +
            (createdCourse1 != null ? createdCourse1 : "None") + ", " +
            (createdCourse2 != null ? createdCourse2 : "None"));
    }
}
