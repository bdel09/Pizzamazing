package com.pluralsight;
import java.util.ArrayList;
import java.util.List;
// maybe not so useful import java.util.Scanner;


public class Topping{
    //Pizza has a Topping or Topping is a part of a Pizza
    //Intitalizing meat, cheese, vegetable and sauce options
    private String cheese, meat, regToppings, sauce, category;

    public Topping(String cheese, String meat, String regToppings, String sauce, String category) {
        this.cheese = cheese;
        this.meat = meat;
        this.regToppings = regToppings;
        this.sauce = sauce;
        this.category = category;
    }

    public String getCheese() {
        return cheese;
    }

    public String getMeat() {
        return meat;
    }


    public String getSauce() {
        return sauce;
    }

    public String getRegToppings() {
        return regToppings;
    }

    public String getCategory() {
        if (category.compareToIgnoreCase("Premium") !=0 || (category.compareToIgnoreCase("Regular") != 0)) {
            throw new ArrayIndexOutOfBoundsException("Please choose premium or regular option");
        }
        return category;
    }

    //Can't think of a way to organize my regularToppings array seperately..
    public ArrayList<Topping> getToppings() {
        //if meat or cheese, category topping is a premium
        //else regular type
        //We want this method to admit the premuim topping amount
        //we can either a: use a scanner to read in an entire list of meat and cheese selections at once or
        //b)simply add all the selections into this method manually
         List<Topping> toppings = new ArrayList<>();
         //Simulation
        if (meat.isEmpty() || cheese.isEmpty()) {
            toppings.add(new Topping(cheese, meat, regToppings, sauce, category))
        }


        //Viable if we ccan count every instance of meat and cheese
        return toppings;
    }


    //flaws: appropritate getters have to be multi-paramter, or at least able to intake an array of options. I guess we have
    //scanner read in an integer size, use it to define the array dimensions, thenhave
//Option B: arrayList as a parameter
    //useful for
}
