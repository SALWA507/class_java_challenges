public class Employee {
String name;
double salary;
    public Employee(String name,int  salary){
        this.name= name;
        this.salary = salary;
    }
double annualSalary(){
     double S = salary * 12;
     return S;
}
void  display(){
    System.out.println("Name: " + name);
    System.out.println("Monthly Salary: " + salary);
    System.out.println("Annual Salary: " + annualSalary());



    }

}
