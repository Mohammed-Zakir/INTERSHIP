package Fan;

public class FanClass {
    int speed;
    String brand;
    String color;

    public FanClass(int speed, String brand, String color) {
    this.speed = speed;
    this.brand = brand;
    this.color = color;
}
    public FanClass(){
    }

    @Override
    public String toString() {
        return "FanClass{" +
                "speed=" + speed +
                ", brand='" + brand + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}