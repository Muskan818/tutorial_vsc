package vcs_tutorial;

public class Student {
	String name;
	String id;
	String course;
	String phone;
	
	Student(String name, String id, String course, String phone){
		this.name = name;
		this.id= id;
		this.course= course;
		this.phone= phone;
	}
	
	void getDetails() {
		System.out.println("name: " + name + ",id: " + " ,course: " + course + " ,phone: " +phone);
	}


}
