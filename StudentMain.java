package classandobject;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student student1 = new Student();
		
		student1.name = "Rohan";
		student1.age = 23;
		
		System.out.println("Student name:- "+student1.name);
		System.out.println("Student Age:- "+student1.age);
		
		System.out.println();
		
		Student student2 = new Student();
		
		student2.acceptStudentData();
		student2.showStudentData();
	}

}
