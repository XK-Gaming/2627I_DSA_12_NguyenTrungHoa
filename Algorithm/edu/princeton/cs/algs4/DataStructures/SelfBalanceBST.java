package DataStructures;

public class SelfBalanceBST<T extends Comparable<T>> extends BST<T>{
    private SelfBalanceBSTNode<T> root;
    public SelfBalanceBST (SelfBalanceBSTNode<T> root){
        super(root);
        this.root = root;
    }

    public void insert (SelfBalanceBSTNode<T> node){
        SelfBalanceBSTNode<T> curr = root;
        SelfBalanceBSTNode<T> lowestUnbalanced = null;
        while (true){
            if (curr.compareTo(node) == 1){
                if (curr.getLeft() == null){
                    curr.setLeft(node);
                    break;
                }
                curr = curr.getLeft();
            }
            else if (curr.compareTo(node) == -1){
                if (curr.getRight() == null){
                    curr.setRight(node);
                    break;
                }
                curr = curr.getRight();
            }
            else {
                break;
            }
        }
    }
}
