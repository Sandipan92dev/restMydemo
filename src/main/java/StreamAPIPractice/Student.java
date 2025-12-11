package StreamAPIPractice;


//import jakarta.persistence.Entity;


public class Student {
	
	public String name;
	public String email;
	public int age;
	public int salary;
	
	public Student(String name, String email, int age, int salary) {
		super();
		this.name = name;
		this.email = email;
		this.age = age;
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", email=" + email + ", age=" + age + ", salary=" + salary + "]";
	}





}
