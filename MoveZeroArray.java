package weeklyassignment;

public class MoveZeroArray {

	public static void main(String[] args) {
		// Move All Zeros to End
		
		int[] arr = {1, 0, 3, 0, 5};

        int index = 0; // position for non-zero elements

        // Move non-zero elements forward
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill remaining with zeros
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        // Print result
        System.out.print("Array after moving zeros: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

	}

