package System;

public class Laptop {
    int price;
    double weight;
    String brand;
    String processor;
    String GPU;
    int ram;

    public Laptop(int price, double weight, String brand, String processor, String GPU, int ram) {
        this.price = price;
        this.weight = weight;
        this.brand = brand;
        this.processor = processor;
        this.GPU = GPU;
        this.ram = ram;
    }
}