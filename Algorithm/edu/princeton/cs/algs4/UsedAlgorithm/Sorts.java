package UsedAlgorithm;

import edu.princeton.cs.algs4.*;

import java.util.Arrays;

public class Sorts {
    public static void selectionSort (int[] arr){
        for (int i = 0; i < arr.length; i++){
            int currMin = -1;
            int currIndex = -1;
            for (int n = i; n < arr.length; n++){
                if (currIndex == -1 || currMin > arr[n]){
                    currIndex = n;
                    currMin = arr[n];
                }
            }
            int temp = arr[currIndex];
            arr[currIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void bubbleSort (int[] arr){
        for (int i = 0; i < arr.length - 1; i++){
            boolean swapped = false;
            for (int n = 0; n < arr.length - i - 1; n++){
                if (arr[n] > arr[n+1]){
                    int temp = arr[n+1];
                    arr[n+1] = arr[n];
                    arr[n] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    public static void insertionSort (int[] arr){
        for (int i = 1; i < arr.length; i++) {
            int temp = arr[i];
            int n = i - 1;
            while (n >= 0 && arr[n] > temp) {
                arr[n+1] = arr[n];
                n--;
            }
            arr[n+1] = temp;
        }
    }

    public static void mergeInplace (int[] arr, int low, int high, int mid){
        if (low >= mid || mid >= high) return;
        if ((mid - low) > (high - mid)){
            int pivot = (mid + low) / 2;
            int i = Searches.largestSmallerBinary(arr, mid, high, arr[pivot]);
            Helper.reverse(arr, pivot, mid);
            Helper.reverse(arr, mid, i + 1);
            Helper.reverse(arr, pivot, i + 1);
            int newp = pivot + i + 1 - mid;
            mergeInplace(arr, low, newp, pivot);
            mergeInplace(arr, newp + 1, high, i + 1);
        }
        else{
            int pivot = (high + mid) / 2;
            int i = Searches.smallestLargerBinary(arr, low, mid, arr[pivot]);
            Helper.reverse(arr, i, mid);
            Helper.reverse(arr, mid, pivot + 1);
            Helper.reverse(arr, i, pivot + 1);
            int newp = pivot + i - mid;
            mergeInplace(arr, low, newp, i);
            mergeInplace(arr, newp + 1, high, pivot + 1);
        }
    }

    public static void mergeSortInplace (int[] arr, int low, int high){
            if (high - low <= 1) {
                return;
            }

            int mid = (high + low) / 2;

            mergeSortInplace(arr, low, mid);
            mergeSortInplace(arr, mid, high);

            mergeInplace(arr, low, high, mid);

        }

        public static void mergeSortInplace(int[] arr){
            mergeSortInplace(arr, 0, arr.length);
        }

        public static void merge(int[] arr, int low, int high, int mid){
            int[] left = Arrays.copyOfRange(arr, low, mid);
            int[] right = Arrays.copyOfRange(arr, mid, high);

            int i = 0;
            int j = 0;

            while (i < left.length && j < right.length){
                if (left[i] <= right[j]){
                    arr[low+i+j] = left[i];
                    i++;
                }
                else{
                    arr[low+i+j] = right[j];
                    j++;
                }
            }
            while (i < left.length){
                arr[low+i+j] = left[i];
                i++;
            }
            while (j < right.length){
                arr[low+i+j] = right[j];
                j++;
            }
        }

        public static void mergeSort(int[] arr, int low, int high){
            if (high - low <= 1) {
                return;
            }

            int mid = (high + low) / 2;

            mergeSort(arr, low, mid);
            mergeSort(arr, mid, high);

            merge(arr, low, high, mid);
        }

        public static void mergeSort(int[] arr){
        mergeSort(arr, 0, arr.length);
    }

        public static void quickSort(int[] arr, int low, int high){
            if (high - low <= 1){
                return;
            }
            if (high - low == 2){
                if (arr[high - 1] < arr[low]){
                    Helper.swap(arr, low, high - 1);
                }
                return;
            }

            int first = arr[low];
            int last = arr[high - 1];
            int mid = arr[(low + high) / 2];
            int pivot;

            if (first > last){
                if (last > mid){
                    pivot = last;
                }
                else if (first > mid) {
                    pivot = mid;
                }
                else {
                    pivot = first;
                }
            }
            else {
                if (first > mid){
                    pivot = first;
                }
                else if (last > mid){
                    pivot = mid;
                }
                else {
                    pivot = last;
                }
            }

            int i = low;
            int j = high - 1;

            while (true){
                while (arr[i] < pivot){
                    i++;
                }
                while (arr[j] > pivot){
                    j--;
                }
                if (i >= j){
                    break;
                }
                Helper.swap(arr, i, j);
                i++;
                j--;
            }

            quickSort(arr, low, i);
            quickSort(arr, i, high);
        }

        public static void quickSort(int[] arr) { quickSort(arr, 0, arr.length); }

        public static boolean sorted(int[] arr){
            for (int i = 1; i < arr.length; i++){
                if (arr[i] < arr[i-1]){
                    return false;
                }
            }
            return true;
        }

        public static void main(){
            In in = new In("Algorithm/data/1Kints.txt");
            String[] text = in.readAllStrings();
            int[] input = Arrays.stream(text).mapToInt(Integer::parseInt).toArray();
            quickSort(input);
            System.out.println(sorted(input));
        }
    }