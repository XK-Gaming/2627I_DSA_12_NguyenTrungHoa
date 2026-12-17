package DataStructures;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Node {
    private final int label;

    ArrayList<Node> connections = new ArrayList<>();

    private Map<Node, Integer> connectionDist = new HashMap<>();

    public Node (int label){
        this.label = label;
    }

    public int getLabel (){
        return label;
    }

    public void addEdge (Node node, int weight){
        connectionDist.put(node, weight);
        connections.add(node);
    }

    public ArrayList<Node> getConnections() {
        return connections;
    }

    public Integer getDistance (Node connection) {
        return connectionDist.get(connection);
    }
}
