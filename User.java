
public abstract class User { //abstract class user

	//private methods
	private String name; 
	private String email;
	private String userId;

	public User(String name, String email, String userId)
	{
		this.name = name;
		this.email = email;
		this.userId = userId;
	}

	//Getters
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public String getUserId() {
		return userId;
	}

	//Setters
	public void setName(String name)
	{ this.name = name;
	}
	public void setEmail(String email)
	{ this.email = email;
	}

	//Abstract method
	public abstract void viewProfile();

	//final method (canot be overridden)
	public final void displayWelcome() {
		System.out.println("Welcome" + name + " to EduSmart LMS!");
	}


}
