package com.pluralsight;
import java.util.Scanner;
public class HomeScreen {
    //Dialouge
    private boolean isRunning = true;
    private Scanner s = new Scanner(System.in);

    public void run() {

        while (isRunning) {Scanner s = new Scanner(System.in);
                int option = s.nextInt();
                System.out.println("Welcome to Pizzamazing!");
                System.out.println("Type 1 for a new order.");

                switch (option){
                    case 1: Order o = new Order();
            }

        }

    }
}