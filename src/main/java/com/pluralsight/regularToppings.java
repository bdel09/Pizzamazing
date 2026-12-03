package com.pluralsight;
import java.util.ArrayList;
import java.util.Scanner;
//may or may not use: import java.util.List;
public class regularToppings {

    public enum regular {ONIONS, MUSHROOMS, BELLPEPPERS, OLIVES, TOMATOES, SPINACH, BASIL, PINEAPPLE, ANCHOVIES}
    //In regularToppings, the prices of veggies & anchovies do not scale with size
    private ArrayList<regular> addregToppings() {
        ArrayList<regular> regularArrayList = new ArrayList<regular>();
        Scanner s = new Scanner(System.in);
        System.out.println("Please Enter your list of regular Toppings.");
        String input = s.nextLine();
        //Iterating through each regularTopping
        //Split on  a comma
        String[] inputArr = input.split(",");
        if (inputArr.length == 1) {
            //Here's how we check enums. So, apparently enums are declared like so:
            try {
                regular formattedRCS = regular.valueOf(input.replaceAll("\\s+", "").toUpperCase());
                //Why does the .valueOf() fix this? Because it doesn't return a number but the correposnding enum value
                regularArrayList.add(formattedRCS);
            } catch (Exception e) {
                throw new IllegalArgumentException("Choose a valid regular topping.");
            }
        } else if (inputArr.length > 1) {
            for (String str : inputArr) {
                try {
                    regular formattedRCS = regular.valueOf(str.replaceAll("\\s+", "").toUpperCase());
                    regularArrayList.add(formattedRCS);
                    if (regularArrayList.contains(formattedRCS)) {
                        throw new IllegalArgumentException("Please do not add the same topping type.");}}
                catch (Exception e) {
                    throw new IllegalArgumentException("Choose a valid regular topping.");}}
            //case wherein the input.Arr == 0
        } else {
            System.out.println("No Veggies or Anchovies!");
        }
        return regularArrayList;
        }
    }
