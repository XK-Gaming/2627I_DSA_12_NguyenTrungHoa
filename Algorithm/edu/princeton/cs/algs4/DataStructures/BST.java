package DataStructures;

public class BST<T extends Comparable<T>> {
    private final BSTNode<T> root;

    public BST (BSTNode<T> root){
        this.root = root;
    }

    public void insert (BSTNode<T> node){
        BSTNode<T> curr = root;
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
    public String toString (BSTNode<T> input){
        String res = "";
        res += input.getValue();
        if (input.getLeft() != null){
            res += " " + this.toString(input.getLeft());
        }
        if (input.getRight() != null){
            res += " " + this.toString(input.getRight());
        }
        return res;
    }
}
