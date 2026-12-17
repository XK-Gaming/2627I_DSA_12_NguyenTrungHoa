package UsedAlgorithm;

import DataStructures.*;

import java.util.ArrayList;
import java.util.Arrays;

public class DijkstraAlg {
    public static void solution (int n, ArrayList<Node> nodes, Node s, Node e){
        int[] dist = new int[n+1];
        int[] prev = new int[n+1];
        ArrayList<Node> visited = new ArrayList<>();
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s.getLabel()] = 0;
        MinHeap<PriorityNode<Node>> queue = new MinHeap<PriorityNode<Node>>(new ArrayList<PriorityNode<Node>>());
        queue.add(new PriorityNode<>(s, 0));
        while (!queue.isEmpty()) {
            PriorityNode<Node> curr = queue.pop();
            Node currNode = curr.obj();

            if (visited.contains(currNode)){
                continue;
            }

            visited.add(currNode);

            ArrayList<Node> currCon = currNode.getConnections();

            for (Node i : currCon){
                int alt = dist[currNode.getLabel()] + currNode.getDistance(i);
                int currLab = i.getLabel();
                if (alt < dist[currLab]){
                    dist[currLab] = alt;
                    prev[currLab] = currNode.getLabel();
                    queue.add(new PriorityNode<>(i, alt));
                }
            }
        }
        int a = e.getLabel();
        String res = Integer.toString(a);
        while (a != s.getLabel()){
            a = prev[a];
            res = a + " " + res;
        }
        System.out.println(res);
    }
}
