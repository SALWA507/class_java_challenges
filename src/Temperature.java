public class Temperature {
double  celsius;
    public Temperature(double  celsius){
        this.celsius = celsius;
}
double toFahrenheit(){
    double f = (celsius * 9/5) + 32;
return f;
}
    public void  display(){
        System.out.println("celsius:" + celsius);



    }

}






