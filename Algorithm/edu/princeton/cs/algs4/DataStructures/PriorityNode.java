package DataStructures;

public record PriorityNode<T>(T obj, int priority) implements Comparable<PriorityNode<T>> {

    public int compareTo(PriorityNode other) {
        return Integer.compare(this.priority, other.priority);
    }
}
