package com.pluralsight;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args){

        ArrayList<Asset> assets = new ArrayList<>();
        House h1 = new House("2010", "Mansion",1000000.00,"12321 Mcdonalds rd", 1 ,21213,13000);
        House h2 = new House("2020","My house",234232.00,"1232 My road",2,31233,123434);
        Vehicle v1 = new Vehicle("2020", "Toyota", 10000.00,"Camry Sedan",2019,24342);
        Vehicle v2 = new Vehicle("2021","Toyota",58000.00,"Supra",2018,124321);
        Cash cash = new Cash("2025", "Saved Cash",10000.00);

        assets.add(h1);
        assets.add(v1);
        assets.add(h2);
        assets.add(v2);
        assets.add(cash);



        for(Asset a : assets){

            System.out.println("----------------");
            System.out.println("Date Acquired: " + a.getDateAcquired());
            System.out.println("Description: " + a.getDescription());
            System.out.printf("Original Cost: $%.2f \n", a.getOriginalCost());
            System.out.printf("Current Value: $%.2f \n", a.getValue());

            if( a instanceof Vehicle v){
                System.out.printf("Make/Model : %s \n", v.getMakeModel());
                System.out.printf("Year: %s \n", v.getYear());
                System.out.printf("Odometer: %s \n", v.getOdometer());
            }
            else if( a instanceof  House h){
                System.out.printf("Address : %s \n",h.getAddress());
                System.out.printf("Condition : %s \n", h.getCondition());
                System.out.printf("Square-foot: %s \n", h.getSquareFoot());
                System.out.printf("Lot size: %s \n", h.getLotSize());

            }



        }
    }
}
