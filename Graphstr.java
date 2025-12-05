import java.util.*;
class Graph01 {
    private Map<String, List<String>> adjacentList;
    public Graph01() {
        adjacentList = new HashMap<>();
    }
    // add nodes to the graph
    public void addNode(String v) {
        adjacentList.putIfAbsent(v, new ArrayList<>());
    }
    // add edges
    public void addEdge(String u, String v) {
        adjacentList.putIfAbsent(u, new ArrayList<>());
        adjacentList.putIfAbsent(v, new ArrayList<>());
        if (!adjacentList.get(u).contains(v))
            adjacentList.get(u).add(v);
        if (!adjacentList.get(v).contains(u))
            adjacentList.get(v).add(u);
    }
    //printing the graph
    public void printGraph() {
        for (String node : adjacentList.keySet()) {
            System.out.println(node + " -> " + adjacentList.get(node));
        }
    }
}
public class Graphstr {
    public static void main(String[] args) {
        Graph01 g = new Graph01();
        g.addNode("alluarjun");
        g.addNode("nani");
        g.addNode("prabhas");
        g.addNode("vdk");
        g.addNode("yash");
        g.addNode("mb");
        g.addEdge("nani", "alluarjun");
        g.addEdge("alluarjun", "prabhas");
        g.addEdge("nani", "prabhas");
        g.addEdge("nani","prabhas");
        g.addEdge("vdk", "mb");
        g.addEdge("nani", "yash");
        System.out.println("Graph:");
        g.printGraph();
    }
}
