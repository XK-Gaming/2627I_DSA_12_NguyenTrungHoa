package Week56;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static int solution (int[] arr, int key){
        int l = 0;
        int r = arr.length - 1;
        int mid;

        while (l <= r) {
            mid = (l + r) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            else if (arr[mid] < key){
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int key = Integer.parseInt(sc.nextLine());
        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];
        arr = Arrays.stream(sc.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        System.out.println(BinarySearch.solution(arr, 5));
    }
}