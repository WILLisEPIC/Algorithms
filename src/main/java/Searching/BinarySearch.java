package Searching;

public class BinarySearch {

    public static int search(int value, int[] array){
        int length = array.length;
        int start_point = 0;
        int end_point = length - 1;
        while (start_point <= end_point){
            int mid_point = (start_point + end_point) / 2;
            if (value == array[mid_point]){
                return mid_point;
            }
            if (value < mid_point){
                end_point = mid_point - 1;
            } else {
                start_point = mid_point + 1;
            }
        }
        return -1;
    }
}
