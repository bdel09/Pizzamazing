package com.pluralsight;
import java.util.ArrayList;
import java.util.List;
public class Pizza implements OrderItem {

    @Override
    public double getPrice() {

        double fPrice = 0;
        List<Topping> toppings = new ArrayList<Topping>();
        for (Topping t : toppings) {
            fPrice += t.getToppingPrice();
        }
        return fPrice;}


        //Trying to nest enums on the go. assuming code crashes just seperate the
        enum pizzaSize {PERSONAL, MEDIUM, LARGE}

        enum Category {MEAT, CHEESE, REGULAR}

        enum crustType {THIN, REGULAR, THICK, CAULIFLOWER}

        boolean isStuffedCrust;


    }

    //Calculate full price
    //Sums up the prices of all objects calculated using our individal getPrice() method


