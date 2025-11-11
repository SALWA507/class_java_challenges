public class Circle {
double radius;
    public Circle(double radius){
        this.radius = radius;

}
      double getArea(){
        double P = 3.14;
        double R = radius * radius;
        double Area = P * R;
return Area;
    }
double getCircumference(){

    double R1 = radius;
    double P = 3.14;
    double Circumference = 2 * (R1 * P);
    return  Circumference;
}
    public void  display(){
        System.out.println( "radius"+ radius);
        System.out.println("Area: " + getArea());
        System.out.println("Circumference: " + getCircumference());

    }
}








