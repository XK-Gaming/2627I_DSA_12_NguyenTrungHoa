package DataStructures;

import UsedAlgorithm.Helper;

import java.util.ArrayList;

public abstract class Heap<T> {
    protected ArrayList<T> arr;

    public Heap (ArrayList<T> arr){
        this.arr = arr;
    }

    public void makeHeap (){
        int n = arr.size() / 2 - 1;

        for (int i = n; i > - 1; i--) {
            heapifyDown(i);
        }
    }

    public void add (T n) {
        arr.add(n);
        heapifyUp(arr.size() - 1);
    }

    public T peek () {
        return arr.getFirst();
    }

    public T pop () {
        T n = peek();

        Helper.swap(arr, 0, arr.size() - 1);
        arr.removeLast();

        heapifyDown(0);

        return n;
    }

    public boolean isEmpty (){
        return arr.isEmpty();
    }

    public abstract void heapifyDown (int index);
    public abstract void heapifyUp (int index);
}