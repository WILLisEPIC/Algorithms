package Sorting;

public class BubbleSort {

    public static void sort(int[] array){
        int length = array.length;
        int counter = -1;
        while (counter != 0){
            counter = 0;
            for (int i = 0; i < length - 1; i++){
                if (array[i] > array[i+1]){
                    int temp = array[i+1];
                    array[i+1] = array[i];
                    array[i] = temp;
                    counter++;
                }
            }
            length--;
        }
    }
}
