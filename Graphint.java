import java.util.*;

class Graph01 {
    private Map<Integer, List<Integer>> adjacentList;

    public Graph01() {
        adjacentList = new HashMap<>();
    }

    // adding the nodes to the graph
    public void addNode(int v) {
        adjacentList.putIfAbsent(v, new ArrayList<>());
        for (int node : adjacentList.keySet()) {
            if (node != v) {
                addEdge(v, node);
            }
        }
    }

    // adding the edges to the graph
    public void addEdge(int u, int v) {
        adjacentList.putIfAbsent(u, new ArrayList<>());
        adjacentList.putIfAbsent(v, new ArrayList<>());

        if (!adjacentList.get(u).contains(v))
            adjacentList.get(u).add(v);

        if (!adjacentList.get(v).contains(u))
            adjacentList.get(v).add(u);
    }

    // printing the graph
    public void printGraph() {
        for (int node : adjacentList.keySet()) {
            System.out.println(node + " -> " + adjacentList.get(node));
        }
    }

    // connecting the edges
    public boolean isConnected(int v, int u) {
        return adjacentList.containsKey(v) && adjacentList.get(v).contains(u);
    }

    public void removeedge(int v, int u) {
        if (adjacentList.containsKey(v)) {
            adjacentList.get(v).remove(Integer.valueOf(u));
        }
        if (adjacentList.containsKey(u)) {
            adjacentList.get(u).remove(Integer.valueOf(v));
        }
    }

    // count of edges in an undirected graph
    public int countofedges() {
        int count = 0;
        for (int node : adjacentList.keySet()) {
            count += adjacentList.get(node).size();
        }
        return count / 2;  // divide by 2 because edges are counted twice
    }
    public void countofnode()
    {
        int count=0;
        for(int v:adjacentList.keySet())
        {
            count=adjacentList.get(v).size();
            System.out.println(v+":"+count);
        }
        return;
    }
}
public class Graphint{
    public static void main(String[] args) {
        Graph01 a = new Graph01();
        a.addNode(1);
        a.addNode(2);
        a.addNode(3);
        a.addNode(4);
        a.addEdge(2, 3);
        a.printGraph();
        System.out.println(a.isConnected(2, 3)); // true
        System.out.println(a.isConnected(1, 4)); // true (complete graph)
        System.out.println("Total number of edges: " + a.countofedges());
        a.countofnode();
    }
}
