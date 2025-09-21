package Searching;

public class LinearSearch {

    public static int search(int value, int[] array){
        int length = array.length;
        for (int i = 0; i < length; i++){
            if (array[i] == value){
                return i;
            }
        }
        return -1;
    }

}
