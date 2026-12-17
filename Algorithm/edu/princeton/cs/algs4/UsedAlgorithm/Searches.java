package UsedAlgorithm;

public class Searches{
    public static int linearSearch (int[] arr, int key){
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch (int[] arr, int key){
        int low = 0;
        int high = arr.length - 1;

        while (low <= high){
            int mid = (low + high) / 2;

            if (arr[mid] == key){
                return mid;
            }
            else if (arr[mid] > key){
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return -1;
    }

    public static int smallestLargerBinary (int[] arr, int key){
        return smallestLargerBinary(arr, 0, arr.length, key);
    }

    public static int smallestLargerBinary (int[] arr, int start, int end, int key){
        int low = start;
        int high = end;

        while (low < high){
            int mid = (low + high) / 2;

            if (arr[mid] <= key){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }
        return low;
    }

    public static int largestSmallerBinary (int[] arr, int key){
        return largestSmallerBinary(arr, 0, arr.length, key);
    }

    public static int largestSmallerBinary (int[] arr, int start, int end, int key){
        int low = start;
        int high = end;

        while (low < high){
            int mid = (low + high) / 2;

            if (arr[mid] < key){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }
        return low - 1;
    }
}