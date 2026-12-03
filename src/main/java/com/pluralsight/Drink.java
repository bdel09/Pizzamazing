package com.pluralsight;

import java.util.ArrayList;

public class Drink {
     enum Size{SMALL, MEDIUM, LARGE}
     enum Type{COKEZERO, FANTA, CANADADRY, WATER}
     Size size;
     Type dType;
    private ArrayList<Drink> drinks = new ArrayList<>();
    public Drink(Size size, Type dType){this.size = size; this.dType = dType;}

    public Type getdType() {return dType;}

    public Size getSize() {return size;}

    public void addDrink(Drink drink){for (Drink d: drinks) {drinks.add(new Drink(getSize(), getdType()));}}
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
