/**
 * ReverseArray.java
 *
 * Your Name:        Sinan Mert Saranç
 * Your Student ID:  250446002
 * Your Date:        23.11.2026
 */
public class ReverseArray {

    public static void reverseArray(int[] arr, int left, int right) {
        // Step 1: Base case
        if (left >= right) {
            return;
        }

        // Step 2: Store the value at the left index in a temporary variable
        int temp = arr[left];

        // Step 3: Move the value at the right index to the left index
        arr[left] = arr[right];

        // Step 4: Put the temporary value at the right index
        arr[right] = temp;

        // Step 5: Recursive call
        reverseArray(arr, left + 1, right - 1);
    }

    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");
        displayArray(numbers);

        reverseArray(numbers, 0, numbers.length - 1);

        System.out.println("\nReversed array:");
        displayArray(numbers);
    }
}