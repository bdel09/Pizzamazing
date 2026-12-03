package com.pluralsight;
import java.util.ArrayList;
import java.util.List;
public class Pizza{

    //Trying to nest enums on the go. assuming code crashes just seperate the
     enum pizzaSize {PERSONAL, MEDIUM, LARGE}
     enum Category {MEAT, CHEESE, REGULAR}
     enum crustType{THIN, REGULAR, THICK, CAULIFLOWER}
    private boolean isStuffedCrust;
    //ArrayList implements List and mediates it's methods
    private List<Topping> toppings = new ArrayList<Topping>();
    //We want this list to filter through ibjects and take note of thhheiro
    //.add(),
    //Simulate add method of an arrayList. More compact that way
    public void addTopping(Topping t) {
        //Long way:
        //toppings.add(new Topping(t.getCategory(), t.getSize(), t.getToppingPrice(), t.isXtra(), t.getSauce()));
        //Short way;
        this.toppings.add(t);
    }


    //Calculate full price
    //Sums up the prices of all objects calculated using our individal getPrice() method
    public double getfullPrice() {
        //for each topping object, we want to add it inti our toppings list, use a stream to filter by category and size, then
        //record total's price in a double variable fprice
        double fPrice = 0;
        for (Topping t : toppings) {
            this.toppings.add(t);
            if (t.getSize().compareTo(Topping.pizzaSize.PERSONAL) == 0) {
                fPrice += t.getToppingPrice();
            } else if (t.getSize().compareTo(Topping.pizzaSize.MEDIUM) == 0) {
                fPrice += t.getToppingPrice();
            } else {
                fPrice += t.getToppingPrice();
            }
        }
        return fPrice;
    }
}

