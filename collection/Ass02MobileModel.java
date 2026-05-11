package weeklyassignment.collection;

import java.util.ArrayList;
class Mobile {
    String brand;
    String model;
    int price;

    Mobile(String brand, String model, int price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    @Override
    public String toString() {
        return brand + " " + model + " " + price;
    }
}



public class Ass02MobileModel {


	  public static void main(String[] args) {
	        ArrayList<Mobile> mobiles = new ArrayList<>();

	        // 1. Add 5 mobile objects
	        mobiles.add(new Mobile("Samsung", "S23", 70000));
	        mobiles.add(new Mobile("Apple", "iPhone15", 80000));
	        mobiles.add(new Mobile("OnePlus", "12", 60000));
	        mobiles.add(new Mobile("Vivo", "V30", 35000));
	        mobiles.add(new Mobile("Realme", "GT", 30000));
	        // 2. Display all mobiles
	        for (Mobile m : mobiles) {
	            System.out.println(m);
	        }

	
	        // 3. Sort mobiles based on price in descending order
	        mobiles.sort((m1, m2) -> m2.price - m1.price);
	        System.out.println("\nAfter Sorting Descending:");
	        display(mobiles);

	        // 4. Remove the most expensive mobile
	        mobiles.remove(0);
	        System.out.println("\nAfter Removing Most Expensive Mobile:");
	        display(mobiles);

	        // 5. Search mobile by brand
	        String searchBrand = "Vivo";
	        for (Mobile m : mobiles) {
	            if (m.brand.equalsIgnoreCase(searchBrand)) {
	                System.out.println("\nBrand Found: " + m.brand);
	                break;
	            }
	        }

	        // 6. Update price of one mobile (Samsung S23 → 68000)
	        for (Mobile m : mobiles) {
	            if (m.brand.equalsIgnoreCase("Samsung") && m.model.equalsIgnoreCase("S23")) {
	                m.price = 68000;
	            }
	        }
	        System.out.println("\nAfter Price Update:");
	        display(mobiles);
	    }

	    static void display(ArrayList<Mobile> mobiles) {
	        for (Mobile m : mobiles) {
	            System.out.println(m);
	        }
	    }
	}
