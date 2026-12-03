package com.pluralsight;
import java.util.ArrayList;
import java.util.List;
//Examplary code:
//import java.util.Arrays;
//import java.util.List;
//
//class Geeks{
//    public static void main(String[] args) {
//        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
//
//        nums.stream()
//            .filter(n -> n % 2 == 0)
//            .forEach(System.out::println);
//    }
//}

public class Pizza {
    //From this interface, we want Meat, Cheese (or premium = meat and cheese)
    //Trying to nest enums on the go. assuming code crashes just seperate the
    private enum pizzaSize {PERSONAL, MEDIUM, LARGE}
    private enum Category {MEAT, CHEESE, REGULAR}
    private enum crustType{THIN, REGULAR, THICK, CAULIFLOWER}
    private boolean isStuffedCrust;
    private List<Topping> toppings = new ArrayList<Topping>();
    //We want this list to filter through ibjects and take note of thhheiro
    //Simulate add method of an arrayList. More compact that way
    public void addTopping(Topping t) {
        toppings.add(t);
    }
    //Calculate full price
    //Sums up the prices of all objects calculated using our individal getPrice() method
    public double getfullPrice() {
        //for each topping object, we want to add it inti our toppings list, use a stream to filter by category and size, then
        //record total's price in a double variable fprice
        double fPrice = 0;
        for (Topping t : toppings) {
            addTopping(t);
            if (t.getSize().compareTo(Topping.pizzaSize.PERSONAL) == 0) {
                fPrice += t.getToppingPrice(t.getSize());
            } else if (t.getSize().compareTo(Topping.pizzaSize.MEDIUM) == 0) {
                fPrice += t.getToppingPrice(t.getSize());
            } else {
                fPrice += t.getToppingPrice(t.getSize());
            }
        }
        return fPrice;
    }
}

//Filtering collection with loop:
//List<Order> allOrders = new ArrayList<>();
/// / populate all orders
//List<Order> impulseOrders = new ArrayList<>();
//// loop through all orders
//// and add them to the list of impulse buys
//for(Order order: allOrders){
//if(order.getTotal().compareTo(new BigDecimal("25")) < 0){
//impulseOrders.add(order);
//}
//}