package com.pluralsight;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class premiumToppings {
    //Handling meatTypes:
    public enum pizzaSize {PERSONAL, MEDIUM, LARGE}

    private ArrayList<String> mTypes = new ArrayList<>(List.of("pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"));

    public ArrayList<String> getmeatTypes() {
        //For loops: initializing meat price at 0
        Scanner m = new Scanner(System.in);
        System.out.println("List your meat choices.");
        String input = m.nextLine();
        //The meatarry is strictly useful for the looping segment
        String[] meatArr = input.split(",");
        if (meatArr.length == 1) {
            if (!mTypes.contains(input)) {
                throw new IllegalArgumentException("Invalid meat selection!");
            }
        } else if (meatArr.length > 1) {
            for (String str : meatArr) {
                try {
                    mTypes.add(str);
                    if (mTypes.contains(str)) {
                        throw new IllegalArgumentException("Please do not repeat meat entries.");
                    }
                } catch (Exception e) {
                    throw new IllegalArgumentException("Please choose one of the valid meat options.");
                }
            }
        } else {
            System.out.println("No Meats selected.");
        }
        return mTypes;
    }

    private ArrayList<String> cTypes = new ArrayList<>(List.of("mozzerella", "parmesean", "ricotta", "goat cheese", "feta"));

    public ArrayList<String> getcheeseTypes() {
        //For loops: initializing meat price at 0
        Scanner c = new Scanner(System.in);
        System.out.println("List your cheese choices.");
        String input = c.nextLine();
        //The meatarry is strictly useful for the looping segment
        String[] cheeseArr = input.split(",");
        if (cheeseArr.length == 1) {
            cTypes.add(cheeseArr[0]);
            if (!cTypes.contains(input)) {
                throw new IllegalArgumentException("Invalid cheese selection!");
            }
        } else if (cheeseArr.length > 1) {
            for (String str : cheeseArr) {
                try {
                    cTypes.add(str);
                    if (cTypes.contains(str)) {
                        throw new IllegalArgumentException("Please do not repeat cheese entries.");
                    }
                } catch (Exception e) {
                    throw new IllegalArgumentException("Please choose one of the valid cheese options.");
                }
            }
        } else {
            System.out.println("No Cheese selected.");
        }
        return cTypes;
    }

    public double getmeatPrice(boolean isExtra) {
        double meatPrice = 0;
        Scanner m = new Scanner(System.in);
        System.out.println("How many different meat toppings do you want?");
        int meatAmount = m.nextInt();
        //either a scanner or we use this.MeatPrice
        String inputSize = m.nextLine();
        System.out.println("Please enter pizza size");
        pizzaSize Size = pizzaSize.valueOf(inputSize.replaceAll("\\s+", "").toUpperCase());
        if (!isExtra) {
            try {
                switch (Size) {
                    case PERSONAL -> meatPrice += 1.00;
                    case MEDIUM -> meatPrice += 2.00;
                    case LARGE -> meatPrice += 3.00;
                    default -> throw new IllegalStateException("Inwvalid Size selection.");
                }
            } catch (IllegalStateException e) {
                throw new RuntimeException(e);
            }
        } else {
            try {
                switch (Size) {
                    case PERSONAL -> meatPrice += 1.50;
                    case MEDIUM -> meatPrice += 3.00;
                    case LARGE -> meatPrice += 4.50;
                    default -> throw new IllegalStateException("Invalid Size selection.");
                }
            } catch (IllegalStateException e) {
                throw new RuntimeException(e);
            }

        }
        return meatPrice * meatAmount;
    }

    public double getcheesePrice(boolean isExtra) {
        //Accounting for multiple meats:
        double cheesePrice = 0;
        Scanner c = new Scanner(System.in);
        System.out.println("How many different cheese do you want?");
        int cheeseAmount = c.nextInt();
        //either a scanner or we use this.MeatPrice
        String inputSize = c.nextLine();
        System.out.println("Please enter pizza size");
        pizzaSize Size = pizzaSize.valueOf(inputSize.replaceAll("\\s+", "").toUpperCase());
        if (!isExtra) {
            try {
                switch (Size) {
                    case PERSONAL -> cheesePrice += 0.75;
                    case MEDIUM -> cheesePrice += 1.50;
                    case LARGE -> cheesePrice += 2.25;
                    default -> throw new IllegalStateException("Invalid Size selection.");
                }
            } catch (IllegalStateException e) {
                throw new RuntimeException(e);
            }
        } else {
            try {
                switch (Size) {
                    case PERSONAL -> cheesePrice += 1.05;
                    case MEDIUM -> cheesePrice += 2.10;
                    case LARGE -> cheesePrice += 3.15;
                    default -> throw new IllegalStateException("Invalid Size selection.");
                }
            } catch (IllegalStateException e) {
                throw new RuntimeException(e);
            }

        }
        return cheesePrice * cheeseAmount;
    }
}


