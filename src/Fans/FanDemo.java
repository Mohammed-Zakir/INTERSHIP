package Fans;
import java.util.ArrayList;
import java.util.Scanner;
public class FanDemo {
    public static void main(String[] args) {

        ArrayList<Fan> fanArrayList = new ArrayList<>();
        int i = 1;
        while (i <= 180) {
            Fan f = new Fan();
            //adding the fan to warehouse(fan arraylist)
            fanArrayList.add(f);
            System.out.println("Fan " + i + " has been added to the list");
            i++;
        }

    }
}




//        Fan f1 = new Fan();
//        Scanner sc = new Scanner(System.in);
//
//        boolean running = true;
//        while (running == true) {
//            System.out.println("--Fan controls--");
//            System.out.println("1. Switch on the fan");
//            System.out.println("2. Switch off the fan");
//            System.out.println("3. Increase the fan speed");
//            System.out.println("4. Decrease the fan speed");
//            System.out.println("5.Shut down the application");
//            int choice = sc.nextInt();
//            //1,2,3,4,5
//            switch (choice) {
//                case 1 -> {
//                    if(f1.isSwitchON() == false) {
//                        System.out.println("Starting the Fan");
//                        f1.switchOnTheFan();
//                    } else {
//                        System.out.println("Fan is already Running");
//                    }
//                }
//                case 2 -> {
//                    f1.switchOfTheFan();
//                    System.out.println("Fan is Switched OFF");
//
//                }
//                case 3 -> {
//                    f1.increase();
//                    System.out.println("Fan Speed is: " + f1.getSpeed());
//                }
//                case 4 -> {
//                    f1.decrease();
//                    System.out.println("Fan  Speed is: " + f1.getSpeed());
//                }
//                case 5 -> {
//                    System.out.println("SHUT DOWN THE APPLICATION");
//                    running = false;
//                }
//            }
//        }
//        if(f1.isSwitchON() == false) {
//            f1.switchOnTheFan();
//        }
//        System.out.println("Speed of the fan when switched on is : " + f1.getSpeed());
//        f1.increase();
//        System.out.println("Speed of the fan on first increment : " + f1.getSpeed());
//        f1.increase();
//        System.out.println("Speed of the fan on second increment : " + f1.getSpeed());
//        f1.decrease();
//        System.out.println("Speed of the fan on first decrement : " + f1.getSpeed());
//    }
//}

