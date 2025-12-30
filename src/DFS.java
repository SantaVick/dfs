import java.util.LinkedList;

public class DFS {

    static class Graph{
        private int vertices;
        private LinkedList<Integer>[] adjList;

    Graph(int v){
        vertices = v;
        adjList = new LinkedList[v];
        for (int i =0; i < v; i++){
            adjList[i] = new LinkedList<>();
        }
    }
    void addEdge(int v, int w){
        adjList[v].add(w);
    }
    //Using Recursive DFS
    void dfsRecursive(int start){
        boolean[] visited = new boolean[vertices];
        System.out.println("DFS Recursive starting from "+ start + ":");
        dfsRecursiveUtil(start, visited);
        System.out.println();
    }

    private void dfsRecursiveUtil(int vertex, boolean[] visited){
        visited[vertex] = true;
        System.out.print(vertex + " ");

        for(Integer neighbor : adjList[vertex]){
            if (!visited[neighbor])
                dfsRecursiveUtil(neighbor, visited);
        }
    }
    }
    static void main(String[] args) {
        Graph g = new Graph(6);
        g.addEdge(0,1);
        g.addEdge(0,2);
        g.addEdge(1,3);
        g.addEdge(1,4);
        g.addEdge(2,4);
        g.addEdge(3,4);
        g.addEdge(3,5);
        g.addEdge(4,5);

        g.dfsRecursive(0);


    }
}
