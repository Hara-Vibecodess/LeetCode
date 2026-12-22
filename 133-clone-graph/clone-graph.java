class Solution {

    Map<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {

        // if graph is empty
        if (node == null)
            return null;

        // if node already cloned
        if (map.containsKey(node))
            return map.get(node);

        // create cloned node
        Node clone = new Node(node.val);

        // store original -> clone mapping
        map.put(node, clone);

        // clone all neighbors
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }

        return clone;
    }
}