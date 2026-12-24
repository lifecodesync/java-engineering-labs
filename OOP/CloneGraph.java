import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class CloneGraph {
    static class Node {
        int val;
        List<Node> neighbors = new ArrayList<>();
        Node(int val) { this.val = val; }
    }

    static Node cloneGraph(Node node) {
        if (node == null) return null;
        return dfs(node, new HashMap<>());
    }

    static Node dfs(Node node, Map<Node, Node> map) {
        if (map.containsKey(node)) return map.get(node);
        Node copy = new Node(node.val);
        map.put(node, copy);
        for (Node nei : node.neighbors) {
            copy.neighbors.add(dfs(nei, map));
        }
        return copy;
    }

    public static void main(String[] args) {
        Node n1 = new Node(1), n2 = new Node(2);
        n1.neighbors.add(n2); n2.neighbors.add(n1);
        Node c = cloneGraph(n1);
        System.out.println(c.val + " -> " + c.neighbors.get(0).val);
    }
}
