package UsedAlgorithm;

import java.util.ArrayList;

public class Helper{
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void reverse(int[] arr, int a, int b){
        for (int i = a, j = b - 1; i < j; i++, j--){
            swap(arr, i, j);
        }
    }
    public static int median(int[] arr, int a, int b){
        int mid = (b - a) / 2;
        if ((b - a) % 2 == 0) {
            return (arr[mid] + arr[mid - 1]) / 2;
        }
        else{
            return arr[mid];
        }
    }

    public static <T> void swap(ArrayList<T> arr, int i, int j){
        T temp = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, temp);
    }
}