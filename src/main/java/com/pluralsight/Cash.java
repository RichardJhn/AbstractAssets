package com.pluralsight;

public class Cash extends Asset {
    //private double cash
    private double cash;

    //constructor
    public Cash(String dateAcquired, String description, double cash) {
        super(dateAcquired, description, cash);
        this.cash = cash;
    }
    public double getCash() {
        return cash;
    }

    public void setCash(double cash) {
        this.cash = cash;
    }


//getters and setter

    public double getValue(){


        return cash;
    }

}
