package weeklyassignment.Fiftenthmayassignment;


@FunctionalInterface
interface StringF {
	String apply(String s);

}
	
public class StringFunction2 {
	public static void main(String[] args) {
		StringF reverse = str -> new StringBuilder(str).reverse().toString();
		String output=reverse.apply("Engineer");
		System.out.println("Engineer");
		System.out.println(output );
	}

}
