package com.pluralsight;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Order {
    List<Order> o = new ArrayList<Order>();



}
//    boolean isStuffedCrust;
//    //intitalize objects
//    private ArrayList<Drink> drinks = new ArrayList<>();
//    private ArrayList<GarlicKnots> garlicKnots = new ArrayList<GarlicKnots>();
//    private ArrayList<Pizza> pizza = new ArrayList<Pizza>();
//    private List<Topping> toppings = new ArrayList<Topping>();
//    //Decsion-stuff
//    //Display stuff most recently added. Implying that we want an ArrayList<Order>, where Order is the
//    //a "function" of all other abjects. This calls for a constructor
//    public Order(ArrayList<Drink> drinks, ArrayList<Pizza> pizza, ArrayList<GarlicKnots> garlicKnots){
//        this.drinks = drinks;
//        this.pizza = pizza;
//        this.garlicKnots = garlicKnots;
//    }
//    //retsucturing order constructor. Maybe try a unified order list:
//    //List<Order> o = new ArrayList<Order>();
//    //or
//
//    //So now reviealing history should be a matter of prining out the most recently appended data member
//    //Try simple getters ig
//
//    public ArrayList<Pizza> getPizza() {
//        return pizza;
//    }
//
//    public ArrayList<GarlicKnots> getGarlicKnots() {
//        return garlicKnots;
//    }
//
//    public ArrayList<Drink> getDrinks() {
//        return drinks;
//    }
//    private List<Order> entries = new ArrayList<Order>();
//
//
//    //Add and delete order object method
//    public void addEntry(boolean hasPizza, boolean hasDrink, boolean hasgarlicKnot){
//        //We use a list because in this interface, order is automatically mainatianed;
//        // also because I didn't want to cycle through key-value pairings
//        this.entries.addAll();
//    }
//
//    public void Cancel(){
//        for(Order o: entries){this.entries.remove(o);}
//    }
//
//    public void Checkout(){
//        System.out.println("Checkout?");
//        System.out.println("Y/N");
//        Scanner s = new Scanner(System.in);
//         String input = s.nextLine();
//         String result;
//         switch(input){case "Y" -> result = "Here's your reciept!";
//         case "N"-> result = null;
//         default -> throw new IllegalArgumentException("Please enter 'Y' or 'N'.");}
//        System.out.println(result);
//    }
//
//}
