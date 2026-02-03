import java.util.Scanner;
class Employee{
    String name;
    double salary;
    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
}
class Manager extends Employee{
    double bonus;
    Manager(String name,double salary,double bonus){
        super(name,salary);
        this.bonus=bonus;
    }
    void displayTotalSalary(){
        System.out.println("Employee Name: "+name);
        System.out.println("Total Salary: "+(salary+bonus));
    }
}
public class EmployeeTest{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
      System.out.print("Enter Manager Name: ");
        String name=sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary=sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus=sc.nextDouble();

        Manager m=new Manager(name,salary,bonus);
        m.displayTotalSalary();
    }
}
