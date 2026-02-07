Class Car{
  String model;
private int speed;
  void accelerate(int delta){
    speed+=delta;
}
int getSpeed(){
  return speed;
}
}
public class Main{
  public static void main(String[] args){
    Car car=new Car();
    car.model="honda city";
    car.accelerate(60);
    System.out.println(car.getSpeed());
  }
}
  
