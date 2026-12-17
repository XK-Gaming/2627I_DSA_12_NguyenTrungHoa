package DataStructures;

public class BSTNode<T extends Comparable<T>> {
    final T value;
    BSTNode<T> left;
    BSTNode<T> right;

    public BSTNode (T value){
        this.value = value;
    }

    public void setLeft (BSTNode<T> node){
        left = node;
    }
    public void setRight (BSTNode<T> node){
        right = node;
    }

    public BSTNode<T> getLeft (){
        return left;
    }
    public BSTNode<T> getRight (){
        return right;
    }
    public T getValue (){
        return value;
    }
    public int compareTo (BSTNode<T> other){
        return this.getValue().compareTo(other.getValue());
    }
}
