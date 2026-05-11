package weeklyassignment.collection;
import java.util.*;

	class book  {
		int BookId;
		String BookName;
		int BookPrice;
		/**
		 * @param bookId
		 * @param bookName
		 * @param bookPrice
		 */
		public book(int bookId, String bookName, int bookPrice) {
			super();
			BookId = bookId;
			BookName = bookName;
			BookPrice = bookPrice;
		}
		@Override
	    public String toString() {
	        return BookId + " " + BookName + " " + BookPrice;
	    }
	}

	public class Ass01BookManagement {
	public static void main(String[] args) {
		ArrayList<book> books = new ArrayList<>();

        // Add 4 books
        books.add(new book(101,"Java",499));
        books.add(new book(102, "Python", 399));
        books.add(new book(103, "SQL", 299));
        books.add(new book(104, "C++", 599));
       
       
      //Display all Book details 
     for (book b:books)
    	 
    	 System.out.println(b.BookId+":"+b.BookName+":"+b.BookPrice);
   
	System.out.println("***************************************************");
	// Sorting based on pricing ascending 
	 books.sort(Comparator.comparingDouble(b -> b.BookPrice));
     System.out.println("\nAfter Sorting by Price:");
     books.forEach(System.out::println);
     System.out.println("***************************************************");	        
    	 //After Removing Book ID 102:  
     books.removeIf(b -> b.BookId == 102);
     System.out.println("\nAfter Removing Book ID 102:");
     books.forEach(System.out::println);
     System.out.println("***************************************************");
     
     // Update the price After Updating Price:After Updating Price: 103 SQL 349, 101 Java 499, 104 C++ 599
     for (book b : books) {
         if (b.BookId == 103) {
             b.BookPrice = 349;
         }
     }
     System.out.println("\nAfter Updating Price:");
     books.forEach(System.out::println);
     System.out.println("***************************************************");
     //Book Found: Java
     
     for (book b : books) {
         if (b.BookName.equalsIgnoreCase("Java")) {
             System.out.println("\nBook Found: " + b.BookName);
         }
     }
     System.out.println("***************************************************");
// final list Final List:103 SQL 349 101 Java 499 104 C++ 599
     System.out.println("\nFinal List:");
     for (book b : books) {
         System.out.println(b.BookId + " " + b.BookName + " " + b.BookPrice);
     

    	        
}}}
    	    
    	    
      
    
    	


