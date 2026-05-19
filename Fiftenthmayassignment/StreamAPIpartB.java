package weeklyassignment.Fiftenthmayassignment;

import java.util.*;

class Product {
	int id;
    String productName;
    double price;
	Product(int id, String productName, double price) {
		super();
		this.id = id;
		this.productName = productName;
		this.price = price;
	}
	
	
	@Override
	public String toString() {
		return "Product [id=" + id + ", productName=" + productName + ", price=" + price + "]";
	
}
}
public class StreamAPIpartB {

	public static void main(String[] args) {
	
     List<String>listname=  Arrays.asList("Aman", "Riya", "Ankit", "Tushar");
	 System.out.println("Names Ending with A");
	 listname.stream().filter(n->n.toLowerCase().endsWith("a"))
	 .forEach(n->System.out.println(n));
	 //Filter Strings with Length Greater Than 5
	 List<String> words = Arrays.asList("Java", "Automation", "API", "Playwright");
     System.out.println("\nStrings length > 5:");
     words.stream()
          .filter(w -> w.length() > 5)
          .forEach(w -> System.out.println(w));
     
     // Print List Using Lambda forEach
     List<String> letters = Arrays.asList("A", "B", "C");
     System.out.println("\nPrint list using lambda forEach:");
     letters.forEach(letter -> System.out.println(letter));
     
     
     // Sort and Print Using Lambda forEach
     List<Integer> nums = Arrays.asList(40, 10, 30, 20);
     Collections.sort(nums); //list of sort
     System.out.println("\nSorted numbers:");
     nums.forEach(num -> System.out.println(num));
     
     //Store Expensive Products (price > 1000)
     List<Product> products = Arrays.asList(
         new Product(1, "Laptop", 50000),
         new Product(2, "Mouse", 500),
         new Product(3, "Phone", 15000),
         new Product(4, "Studytable", 300)
         
     );
     List<Product> expensive = products.stream().filter(p -> p.price > 1000).toList();
                          
     System.out.println("\nExpensive Products:");
     expensive.forEach(p -> System.out.println(p.productName + " " + p.price));
 }
}
     

