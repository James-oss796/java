package Java.Algorithms.Graphs;

public class adjecency_matrix {
    public static void main(String[] args){
        Graph graph = new Graph(5);

        graph.addNode(new Node('A'));//0
        graph.addNode(new Node('B'));//1
        graph.addNode(new Node('C'));//2
        graph.addNode(new Node('D'));//3
        graph.addNode(new Node('E'));//4

        graph.addEdge(0, 1);
        graph.addEdge(4, 0);
        graph.addEdge(1, 2);
        graph.addEdge(4, 2);
        graph.addEdge(2, 4);
        graph.addEdge(2, 3);
        graph.addEdge(1, 4);

        graph.print();

        System.out.println(graph.checkEdge(0, 4));


        System.out.println("Start at C: ");
        long startBreadth = System.nanoTime();
        System.out.println("BFS:");
        graph.breadthFirstSearch(2);
        long durationBreadth = (System.nanoTime() - startBreadth)/1000000;
        System.out.println("BFS took: " + durationBreadth + "ms");

        long startDepth = System.nanoTime();
        System.out.println("DFS:");
        graph.depthFirstSearch(2);
        long durationDepth = (System.nanoTime() - startDepth)/1000000;
        System.out.println("DFS took: " + durationDepth + "ms");
       


       
          


        
    }
}
