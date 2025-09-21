import Searching.BinarySearch;
import Searching.LinearSearch;
import Sorting.BubbleSort;
import Sorting.MergeSort;
import Sorting.SelectionSort;

import java.util.Arrays;
import java.util.Scanner;

public class Test {

    public static int[] array;
    public static int value, index;

    // Set the array to be unsorted one
    public static void setArray(){
        array = new int[]{5, 9, 3, 2, 10, 13, 1, 6, 4, 8, 14, 11, 7, 12};
        System.out.println(Arrays.toString(array));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Selection Sort
        System.out.println("\n<---Selection Sort--->");
        System.out.print("Before sorting: ");
        setArray();
        SelectionSort.sort(array);
        System.out.println("After sorting: " + Arrays.toString(array));

        // Bubble Sort
        System.out.println("\n<---Bubble Sort--->");
        System.out.print("Before sorting: ");
        setArray();
        BubbleSort.sort(array);
        System.out.println("After sorting: " + Arrays.toString(array));

        // Merge Sort
        System.out.println("\n<---Merge Sort--->");
        System.out.print("Before sorting: ");
        setArray();
        MergeSort.sort(array);
        System.out.println("After sorting: " + Arrays.toString(array));

        // Linear Search
        System.out.println("\n<---Linear Search--->");
        setArray();
        System.out.print("Choose one number from the array to find its index: ");
        value = scanner.nextInt();
        index = LinearSearch.search(value, array);
        if (index == -1){
            System.out.println("Invalid input");
        } else {
            System.out.printf("The index of %d: %d\n", value, index);
        }

        // Binary Search
        System.out.println("\n<---Binary Search--->");
        System.out.println("In order to perform binary search, we have to sort the array in\n" +
                "ascending order first.");
        System.out.print("Before sorting: ");
        setArray();
        BubbleSort.sort(array);
        System.out.println("After sorting: " + Arrays.toString(array));
        System.out.print("Choose one number from the array to find its index: ");
        value = scanner.nextInt();
        index = BinarySearch.search(value, array);
        if (index == -1){
            System.out.println("Invalid input");
        } else {
            System.out.printf("The index of %d: %d\n", value, index);
        }
    }

}
