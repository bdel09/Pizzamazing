package com.pluralsight;
public class Topping {
    //Pizza has a Topping or Topping is a part of a Pizza
     enum Category{MEAT, CHEESE, REGULAR}
     enum pizzaSize {PERSONAL, MEDIUM, LARGE}
     enum Sauce{MARINARA, ALFREDO, PESTO, BBQ, BUFFALO, OLIVEOIL}
    //inspo: public enum regular {ONIONS, MUSHROOMS, BELLPEPPERS, OLIVES, TOMATOES, SPINACH, BASIL, PINEAPPLE, ANCHOVIES}
    private Category category;
    private pizzaSize size;
    private boolean isXtra;
    private double toppingPrice;
    private Sauce sauce;



    public Topping(Category category, pizzaSize size, double toppingPrice, boolean isXtra, Sauce sauce) {
        this.category = category;
        this.size = size;
        this.toppingPrice = toppingPrice;
        this.isXtra = isXtra;
        this.sauce = sauce;
    }

    public Category getCategory() {return category;}

    public pizzaSize getSize() {
        return size;
    }

    public boolean isXtra() {
        return isXtra;
    }

    public Sauce getSauce() {
        return sauce;
    }

    //private ArrayList<String> mTypes = new ArrayList<>(List.of("pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"));
//This method only work at one topping at a time..
    public double getToppingPrice() {
        if(category.compareTo(Category.MEAT) == 0) {
            switch (size) {
                case PERSONAL -> toppingPrice += 1.00;//getM
                case MEDIUM -> toppingPrice += 2.00;
                case LARGE -> toppingPrice += 3.00;
                default -> throw new IllegalStateException("Invalid Size selection.");}
            if (isXtra) {switch (size) {
                case PERSONAL -> toppingPrice += 1.50;
                case MEDIUM -> toppingPrice += 3.00;
                case LARGE -> toppingPrice += 4.50;
                default -> throw new IllegalStateException("Invalid Size selection.");}}}
        else if (category.compareTo(Category.CHEESE) == 0){
            switch(size) {
                case PERSONAL -> toppingPrice += 0.75;//getM
                case MEDIUM -> toppingPrice += 1.50;
                case LARGE -> toppingPrice += 2.25;
                default -> throw new IllegalStateException("Invalid Size selection.");
            } if (isXtra){
                switch(size) {
                    case PERSONAL -> toppingPrice += 1.05;//getM
                    case MEDIUM -> toppingPrice += 2.10;
                    case LARGE -> toppingPrice += 3.15;
                    default -> throw new IllegalStateException("Invalid Size selection.");}}
        else{toppingPrice = 0;}}
        return toppingPrice;
    }
    //From above example:
    //useful commands are .stream(), .filter() and .forEach()
    //Goes input -> operation -> terminal -> output



    //flaws: appropritate getters have to be multi-paramter, or at least able to intake an array of options. I guess we have
    //scanner read in an integer size, use it to define the array dimensions, thenhave
//Option B: arrayList as a parameter
    //useful for
}
