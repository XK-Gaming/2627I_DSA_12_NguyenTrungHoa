package DataStructures;

public class SelfBalanceBSTNode<T extends Comparable<T>> extends BSTNode<T> {
    private int leftHeight;
    private int rightHeight;
    private SelfBalanceBSTNode<T> left;
    private SelfBalanceBSTNode<T> right;

    public SelfBalanceBSTNode (T value){
        super(value);
    }

    public int getLeftHeight (){
        return leftHeight;
    }
    public int getRightHeight (){
        return rightHeight;
    }

    public void setLeft (SelfBalanceBSTNode<T> node){
        left = node;
        leftHeight = node.getLeftHeight() + 1;
    }
    public void setRight (SelfBalanceBSTNode<T> node){
        right = node;
        rightHeight = node.getRightHeight() + 1;
    }

    public SelfBalanceBSTNode<T> getLeft (){
        return left;
    }
    public SelfBalanceBSTNode<T> getRight (){
        return right;
    }
}
