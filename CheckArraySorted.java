package weeklyassignment;

public class CheckArraySorted {
	static boolean Sorted(int[] array) {
        // Loop until second last element
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) {
                return false; // Not sorted
            }
        }
        return true; // Sorted
    }

    public static void main(String[] args) {
        int array1[] = {1, 2, 3, 4, 5};
        int array2[] = {1, 2, 3, 2};

        System.out.println("Array1 Sorted:   " + Sorted(array1));
        System.out.println("Array2 Sorted :   " + Sorted(array2));
    }
}