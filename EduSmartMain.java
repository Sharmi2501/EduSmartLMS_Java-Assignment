
public class EduSmartMain {

	public static void main(String[] args) {
        // Create Students
        Student s1 = new Student("Tom", "abc@gmail.com", "S001");
        Student s2 = new Student("Jerry", "xyz@gmail.com", "S002");

        // Create Instructors
        Instructor i1 = new Instructor("Prof. Sri", "sri@gmail.com", "I001");
        Instructor i2 = new Instructor("Prof. Sam", "sam@gmail.com", "I002");

        // Create Admin
        Admin admin = new Admin("Test Admin", "admin@gmail.com", "A001");


        // Instructors create courses
        i1.createCourse("Java Basics");
        i1.createCourse("Advanced Java");

        i2.createCourse("Database Fundamentals");
        i2.createCourse("SQL Advanced");


        // Students enroll in courses
        s1.enrollCourse("Java Basics");
        s1.enrollCourse("SQL Advanced");

        s2.enrollCourse("Database Fundamentals");
        s2.enrollCourse("Advanced Java");


        // Display Profiles
        s1.viewProfile();
        s2.viewProfile();
        i1.viewProfile();
        i2.viewProfile();
        admin.viewProfile();

        // Progress tracking
        s1.trackProgress();
        s2.trackProgress();

        // Admin removes a user
        admin.removeUser(s1);


        // Create and show course details
        Course c1 = new Course("Java Basics", 40, 100);
        Course c2 = new Course("Python Fundamentals"); // overloaded constructor

        c1.showCourseDetails();
        c2.showCourseDetails();
    }
	}

