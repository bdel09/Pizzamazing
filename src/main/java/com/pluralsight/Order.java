package com.pluralsight;
import java.util.ArrayList;
public class Order {
    public enum Size{SMALL, MEDIUM, LARGE}
    private ArrayList<Drink> drinks = new ArrayList<>();
    //Input the following Lists: pizza, Drink and Garlic Knot
    //methods: isValid(), getTotalCost()
    public void addDrink(Drink drink){
        for (Drink d: drinks) {
            drinks.add(d);
        }
    }
    public double getdrinkAmount(ArrayList<Drink> drinks){

        return drinks.size();
    }
    public double getPrice(Size size){

        double drinkPrice = 0;
        switch (size) {
            case SMALL -> drinkPrice += 2.00;
            case MEDIUM -> drinkPrice += 2.50;
            case LARGE -> drinkPrice += 3.00;
            default -> throw new IllegalStateException("Invalid Size selection.");
        }
        return drinkPrice * getdrinkAmount(drinks);

    }

}
