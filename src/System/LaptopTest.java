package System;

public class LaptopTest {
    public static void main(String[] args) {
        // Using default constructor
        Laptop gamingLaptop = new Laptop(85000, 2.2, "ASUS", "Intel i7", "RTX 3050", 16);

        System.out.println("Brand: " + gamingLaptop.brand);
        System.out.println("Price: " + gamingLaptop.price);
        System.out.println("Processor: " + gamingLaptop.processor);
        System.out.println("GPU: " + gamingLaptop.GPU);
        System.out.println("RAM: " + gamingLaptop.ram + " GB");
        System.out.println("Weight: " + gamingLaptop.weight + " kg");
    }
}
