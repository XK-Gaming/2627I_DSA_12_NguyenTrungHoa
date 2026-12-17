package Week7;

import DataStructures.MinHeap;

import java.util.ArrayList;
import java.util.List;

public class jesseAndCookies {
    public static int solution (ArrayList<Integer> input, int k){
        MinHeap<Integer> sweetness = new MinHeap<Integer>(input);
        sweetness.makeHeap();
        int count = 0;

        while (sweetness.peek() < k){
            int lowest = sweetness.pop();
            if (sweetness.isEmpty()){
                return -1;
            }
            int secLowest = sweetness.pop();
            sweetness.add(lowest + secLowest * 2);
            count++;
        }
        return count;
    }
}
