package DataStructures;

import UsedAlgorithm.Helper;

import java.util.ArrayList;

public class MaxHeap<T extends Comparable<T>> extends Heap<T>{
    public MaxHeap (ArrayList<T> arr){
        super(arr);
    }

    public void heapifyDown (int index){
        int l = index * 2 + 1;
        int r = index * 2 + 2;

        int max = index;

        if (l < arr.size() && arr.get(l).compareTo(arr.get(index)) > 0){
            max = l;
        }
        if (r < arr.size() && arr.get(r).compareTo(arr.get(max)) > 0){
            max = r;
        }

        if (max != index){
            Helper.swap(arr, index, max);
            heapifyDown(max);
        }
    }

    public void heapifyUp (int index){
        if (index == 0){
            return;
        }

        int r = (index - 1) / 2;

        if (arr.get(index).compareTo(arr.get(r)) > 0){
            Helper.swap(arr, index, r);
            heapifyUp(r);
        }
    }
}
