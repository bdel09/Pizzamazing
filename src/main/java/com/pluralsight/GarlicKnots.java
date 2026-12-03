package com.pluralsight;

import java.util.ArrayList;

public class GarlicKnots {
    //we want to include price methods for garlic knots
    private ArrayList<GarlicKnots> garlicKnots = new ArrayList<GarlicKnots>();

    public ArrayList<GarlicKnots> getGarlicKnots() {return garlicKnots;}

    public GarlicKnots(ArrayList<GarlicKnots> garlicKnots) {this.garlicKnots = garlicKnots;}
    private void addGarlicKnots() {garlicKnots.add(new GarlicKnots(getGarlicKnots()));}
    //Note to self: what I forgot about the above line was the format. When adding a new custom object,
    //at least, as I know it, what you want to do is delcare new class acting on a method. This should work fine!
//candidate for polymorphism: the getPrice method
    private  double getGarlicKnotsPrice(){
        double n = garlicKnots.size();
        return n * 1.50;}


}
