package day28;



import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GraphByAdjList {


    public static void main(String[] args) {



        // creating an graph object and printing all the adj list


        GraphDsL g1 = new GraphDsL(4);


        g1.addEdge(0,1);
        g1.addEdge(1,0);
        g1.addEdge(1,2);
        g1.addEdge(2,3);
        g1.addEdge(2,1);
        g1.addEdge(3,2);
        g1.addEdge(3,1);
        g1.addEdge(1,3);


        g1.dfs(0);


        g1.display();




    }

}
class GraphDsL {

    int vertices;

    ArrayList<ArrayList<Integer>> adj;  // this is list of list

    // constructor

    GraphDsL(int vertices) {

        adj = new ArrayList<ArrayList<Integer>>();
        this.vertices = vertices;
        // add the vertices number of ArrayList to the adj


        for (int i = 0; i < vertices; i++) {

            adj.add(new ArrayList<Integer>());
        }
        // adjacency list created


        System.out.println("Graph object created , adjacency list created");
    }


    // add edge


    public void addEdge(int list, int node) {

        //pass arg which list you want to update & with the adjacent value

        adj.get(list).add(node);

    }


    void display() {

        int num = 0;

        for (ArrayList<Integer> list : adj) {


            System.out.println(num++ + "--> " + list);
        }
    }

    void bfs(int source) {

// create a  boolean array
        boolean[] visited = new boolean[vertices];
        visited[source] = true;

        Queue<Integer> q = new LinkedList<Integer>();
        q.add(source);
// after  visiting a node add the adj nodes to the queue
        // for printing if that is not already printed


        while (!q.isEmpty()) {
            int element = q.poll();


            System.out.println(element + " ");

            for (int i = 0; i < adj.get(element).size(); i++) {

                int av = adj.get(element).get(i);


                if (visited[av] != true) {

                    q.add(av);
                    visited[av] = true;
                }
            }

        }

    }


    void dfs(int s) {

        boolean []visited = new boolean [vertices];


        dfs2(s,visited);


    }

    // its an helper method
    void dfs2(int s, boolean [] visited) {


        System.out.println(s);

        visited[s] = true;

        for (int an : adj.get(s)) {

            if (visited[an] == false) {

                dfs2(an, visited);
            }
        }
    }


}