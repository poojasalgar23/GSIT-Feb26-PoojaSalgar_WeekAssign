package weeklyassignment;

public class Student extends Inheritance_Person {

	int marks;
	
	Student(String Name,int age, int marks ){
		super(Name, age);   // calls Person constructor
        this.marks = marks; // initializes marks
	}
	void display() {
		System.out.println(" name "+this.Name);
		System.out.println(" age "+this.age);
		System.out.println(" marks "+this.marks);
	}
	public static void main(String[] args) {
		
		Student student= new Student("Pooja", 20,60);
		student.display();
				
	}

}
