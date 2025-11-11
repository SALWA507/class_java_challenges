public class Rectangle {
   double length;
   double width;
   public Rectangle( double length,double width){
this.length=length;
this.width= width;
   }
public double calculateArea(){
 return length * width;
}
    public void display() {
       System.out.println("Rectangle Details:");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());

    }




}
