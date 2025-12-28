package vcs_tutorial;

public class Admin {
	String name;
	String id;
	
	
	Admin(String name, String id){
		this.name = name;
		this.id= id;
	}
	
	
	void getDetails() {
		System.out.println("name: " + name + ",id: " + id);
	}

}
