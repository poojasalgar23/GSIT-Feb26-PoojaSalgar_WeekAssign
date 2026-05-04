package weeklyassignment;

class Employee {
    int id;
    String name;
    double basicSalary;
    double totalsallary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void CalSallary() {
        double hra = 0.20 * this.basicSalary;
        double bonus = 0.10 * this.basicSalary;
        this.totalsallary = this.basicSalary + hra + bonus; 
    }

    void display() {
        System.out.println("Employee ID: " + this.id);
        System.out.println("Employee Name: " + this.name);
        System.out.println("Basic Salary: " + this.basicSalary);
        System.out.println("Total Salary: " + this.totalsallary);
    }
}

public class Assin2SallaryCalculation {
    public static void main(String[] args) {
        Employee obj = new Employee(101, "Pooja", 2000);
        obj.CalSallary();   
        obj.display();     

        Employee obj1 = new Employee(100, "Aadhya", 200);
        obj1.CalSallary();
        obj1.display();
    }
}
