//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s2 = new Student("Ali", 20, "A");
        s2.displayInfo();

        //product
        Product c1 = new Product(101, "Laptop", 8500.0);
        c1.displayProduct();
        // rectangle
        Rectangle R1 = new Rectangle(5,3);
        R1.display();
        //banck
        Banck BC1 = new Banck(12345,500);
        BC1.displayBalance();
        // car
         Car CR1 = new Car();
         CR1. displayCar();
// circle
        Circle CS = new Circle(5);
        CS.display();

// movie
        Movie MV = new Movie("barbie", 10);
        MV.displayRating();
// Employee
        Employee EM = new Employee("samira",2500);
        EM.display();
// book
        Book BL = new Book("prince", "victor hugo", 15);
BL.display();
// temperature
        Temperature TR = new Temperature(25);
        TR.display();



    }

    }