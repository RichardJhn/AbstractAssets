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
            if( a instanceof Vehicle){
                Vehicle v = (Vehicle) a;
                System.out.println("----------------");
                System.out.println("Date Acquired: " + a.dateAcquired);
                System.out.println("Description: " + a.description);
                System.out.printf("Original Cost: $%.2f \n", a.originalCost);
                System.out.printf("Current Value: $%.2f \n", a.getValue());
                System.out.printf("Make/Model : %s \n", ((Vehicle) a).makeModel);
                System.out.printf("Year: %s \n", ((Vehicle) a).year);
                System.out.printf("Odometer: %s \n", ((Vehicle) a).odometer);



            }
            else if( a instanceof  House){
                House h = (House) a;
                System.out.println("----------------");
                System.out.println("Date Acquired: " + a.dateAcquired);
                System.out.println("Description: " + a.description);
                System.out.printf("Original Cost: $%.2f \n", a.originalCost);
                System.out.printf("Current Value: $%.2f \n", a.getValue());
                System.out.printf("Address : %s \n", ((House) a).address);
                System.out.printf("Condition : %s \n", ((House) a).condition);
                System.out.printf("Square-foot: %s \n", ((House) a).squareFoot);
                System.out.printf("Lot size: \n", ((House) a).lotSize);

            }
            else if (a instanceof Cash){
                Cash c = (Cash) a;
                System.out.println("----------------");
                System.out.println("Date Acquired: " + a.dateAcquired);
                System.out.println("Description: " + a.description);
                System.out.printf("Original Cost: $%.2f \n", a.originalCost);
                System.out.printf("Current Value: $%.2f \n", a.getValue());


            }


        }
    }
}
