package com.pluralsight;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Three sizes: Personal 8’m Medium 12’’, Large 16’’");
        System.out.println("Select crust type: thin, regular, thick, or cauliflower.");
        System.out.println("Choose your toppings:");
        System.out.println("Two types of toppings: premium (meat and cheeses) and regular (vegetables, anchovies, etc.)");
        Scanner input = new Scanner(System.in);
        System.out.println("Would you like extra toppings? (yes/no)");
        String extra = input.nextLine();
//        if (extra.compareToIgnoreCase(extra) == 0) {
//            New topping object instantiated on new toppings  something to the effect of:
//            Topping xTop = new Toppings(extra);
//            if (){}
//          }
//          else { break; //or return 0;
//        }
//
//    }

    }
}

