package com.pluralsight;

import java.util.ArrayList;

public class Drink {
    private enum Size{SMALL, MEDIUM, LARGE}
    private enum Type{COKEZERO, FANTA, CANADADRY, WATER}
    private Size size;
    private Type dType;
    private ArrayList<Drink> drinks = new ArrayList<>();
    public Drink(Size size, Type dType){
        this.size = size;
        this.dType = dType;

    }

    public Type getdType() {
        return dType;
    }

    public ArrayList<Drink> addDrink(Drink drink){
        for (Drink d: drinks) {
            drinks.add(d);
        }
        return drinks;

    }
    public double getdrinkAmount(ArrayList<Drink> drinks){

        return drinks.size();
    }
    public double getPrice(Order.Size size){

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
