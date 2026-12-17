package Week12;

import DataStructures.Node;
import UsedAlgorithm.DijkstraAlg;

import java.util.ArrayList;

public class DjikstraTest {
    public static void main (){
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        ArrayList<Node> nodes = new ArrayList<>();
        nodes.add(a);
        nodes.add(b);
        nodes.add(c);
        nodes.add(d);

        a.addEdge(b, 24);
        b.addEdge(a, 24);
        a.addEdge(d, 20);
        d.addEdge(a, 20);
        a.addEdge(c, 3);
        c.addEdge(a, 3);
        c.addEdge(d, 12);
        d.addEdge(c, 12);

        DijkstraAlg.solution(4, nodes, a, d);
    }
}
