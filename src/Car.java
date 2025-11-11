public class Car {
  String brand="Mercides";
  String  model="m20";
  int year = 2023;
  public Car(String brand,String model,int year){
      this.brand = brand;
      this.model = model;
      this.year = year;
  }

  Car(){

  }
  public void  displayCar(){
     System.out.println("brand" + brand);
      System.out.println("model" + model);
      System.out.println("year" + year);


  }



}
