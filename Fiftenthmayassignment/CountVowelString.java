package weeklyassignment.Fiftenthmayassignment;

@FunctionalInterface
interface StringFunction{
	int apply (String s);
}
public class CountVowelString {

	public static void main(String[] args) {
		StringFunction countVowel= str->(int) str.toLowerCase().chars().filter(ch->"aeiou".indexOf(ch)!=-1).count();
		System.out.println("Automation");	
		int output=countVowel.apply("Automation");
		System.out.println("Count of Vowels: "+output);

	}

}
