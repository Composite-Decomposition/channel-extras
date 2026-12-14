class Graph {
    // Inherited from problem 785.

    /**
     * Creates an instance of this class representing some concrete graph.
     *
     * @param n the number of nodes.
     * @param edges the array of pairs (i, j), where each pair represents an undirected edge between nodes i and j. 
     */
    public Graph(int n, int[][] edges) {
        this(n, edges, 0);
    }

    /**
     * Creates an instance of this class representing some concrete graph.
     *
     * @param n the number of nodes.
     * @param edges the array of pairs (i, j), where each pair represents an undirected edge between nodes i and j. 
     * @param offset the shift factor in numbering nodes. For example, if nodes are labeled from 1 to n, then this is set to 1.
     */
    public Graph(int n, int[][] edges, int offset) {
        var dynamicAdjacencyList = new ArrayList<ArrayList<Integer>>(n);
        for (int i = 0; i < n; i++)
            dynamicAdjacencyList.add(new ArrayList<>());
        for (var edge: edges) {
            dynamicAdjacencyList.get(edge[0] - offset).add(edge[1] - offset);
            dynamicAdjacencyList.get(edge[1] - offset).add(edge[0] - offset);
        }
        
        adjacencyList = new int[n][];
        for (int u = 0; u < n; u++) {
            var neighbors = dynamicAdjacencyList.get(u);
            adjacencyList[u] = new int[neighbors.size()];
            var j = 0;
            for (var v: neighbors)
                adjacencyList[u][j++] = v;    
        }
    }
    
    // Inherited from problem 785.
}


class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        return new Graph(n, dislikes, 1).bipartition() != null;    
    }
}