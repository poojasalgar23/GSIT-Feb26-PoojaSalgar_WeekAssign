package weeklyassignment.Fiftenthmayassignment;

@FunctionalInterface 
interface StringOperation{
	String apply(String str);
}


public class ConvertStringtoUppercase {

	public static void main(String[] args) {
		StringOperation toUpper = s -> s.toUpperCase();

        String input = "hello java";
        String output = toUpper.apply(input);

        System.out.println("Input: " + input);
        System.out.println("Output: " + output);
	}

}
