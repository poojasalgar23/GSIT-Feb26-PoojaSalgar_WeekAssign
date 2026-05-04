package weeklyassignment;

public class StringMethodsDemo {

	public static void main(String[] args) {
		 String brand = "Hyundai";

	        // Reverse string
	        String reversed = new StringBuilder(brand).reverse().toString();

	        // Replace characters (replace vowels with '*')
	        String replaced = brand.replaceAll("[aeiouAEIOU]", "*");

	        // Check equality
	        boolean equals = brand.equals("Hyundai");

	        // Print results
	        System.out.println("Reversed: " + reversed);
	        System.out.println("Replaced: " + replaced);
	        System.out.println("Equals Hyundai: " + equals);

	}

}
