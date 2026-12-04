package com.pluralsight;

public interface OrderItem {

        double getPrice();

        enum Size {SMALL, MEDIUM, LARGE}

        enum pizzaSize {PERSONAL, MEDIUM, LARGE}

        enum Category {MEAT, CHEESE, REGULAR}
    }

