
public class Course {

	private String title;
    private int durationInHours;
    private final int maxStudents;
    
    public Course(String title, int durationInHours, int maxStudents) {
        this.title = title;
        this.durationInHours = durationInHours;
        this.maxStudents = maxStudents;
    }
    
 // Constructor 2 (overloaded)
    public Course(String title) {
        this.title = title;
        this.durationInHours = 0;
        this.maxStudents = 50; // default value using final
    }
    
    public void showCourseDetails() {
        System.out.println("\nCourse Title: " + title);
        System.out.println("Duration: " + durationInHours + " hours");
        System.out.println("Max Students: " + maxStudents);
    }

	}


