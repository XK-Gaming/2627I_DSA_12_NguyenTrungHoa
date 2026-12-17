package Week910;

import DataStructures.BST;
import DataStructures.BSTNode;

public class BSTInsert {
    public static void main(String[] args) {
        BSTNode<Integer> four = new BSTNode<>(4);
        BSTNode<Integer> two = new BSTNode<>(2);
        BSTNode<Integer> one = new BSTNode<>(1);
        BSTNode<Integer> three = new BSTNode<>(3);
        BSTNode<Integer> seven = new BSTNode<>(7);
        BSTNode<Integer> six = new BSTNode<>(6);
        four.setLeft(two);
        four.setRight(seven);
        two.setLeft(one);
        two.setRight(three);
        BST<Integer> tree = new BST<>(four);
        tree.insert(six);
        System.out.println(tree.toString(four));
    }
}
