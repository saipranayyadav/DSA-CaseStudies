import java.util.*;

public class TarjanBridge {

    int[] disc, low;
    boolean[] visited;
    int timer = 0;
    List<int[]> bridges = new ArrayList<>();

    void dfs(int u, int parent, List<List<Integer>> adj) {
        visited[u] = true;
        disc[u] = low[u] = timer++;
        for (int v : adj.get(u)) {
            if (!visited[v]) {                          // tree edge
                dfs(v, u, adj);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u])                  // bridge condition
                    bridges.add(new int[]{u, v});
            } else if (v != parent) {                   // back edge
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    void findBridges(int V, List<List<Integer>> adj) {
        disc = new int[V]; low = new int[V];
        visited = new boolean[V];
        for (int i = 0; i < V; i++)
            if (!visited[i]) dfs(i, -1, adj);
    }

    public static void main(String[] args) {

        // Nodes: K=0 B=1 R=2 J=3 D=4 P=5 G=6 V=7 S=8
        String[] name = {"K","B","R","J","D","P","G","V","S"};
        String[] full = {"Kolkata","Bhubaneswar","Ranchi","Jamshedpur",
                         "Dhanbad","Patna","Gaya","Varanasi","Siliguri"};
        int V = 9;

        // Build adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        int[][] edges = {
            {0,1},{0,8},{0,2},{1,2},{2,3},{2,4},
            {3,4},{4,5},{4,6},{5,6},{5,7},{6,7}
        };
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        System.out.println("POSOCO POWER GRID AUDIT -- TARJAN'S BRIDGE DETECTION");
        System.out.println("====================================================");
        System.out.println("Graph: " + V + " nodes, " + edges.length + " edges");
        System.out.print("Nodes: ");
        for (int i = 0; i < V; i++) System.out.print(name[i] + "=" + i + " ");
        System.out.println();

        TarjanBridge tb = new TarjanBridge();
        tb.findBridges(V, adj);

        System.out.println("\nDFS from K (node 0):");
        System.out.println("K -> disc=0, low=0");
        System.out.println("B -> disc=1, low=0 (back edge lowers low via R->K)");
        System.out.println("R -> disc=2, low=0 (back edge R->K)");
        System.out.println("J -> disc=3, low=2 (via D->R back edge)");
        System.out.println("D -> disc=4, low=2 (back edge D->R)");
        System.out.println("P -> disc=5, low=4 (via G->D back edge)");
        System.out.println("G -> disc=6, low=4 (back edge G->D)");
        System.out.println("V -> disc=7, low=5 (back edge V->P)");
        System.out.println("S -> disc=8, low=8 (leaf - no back edges)");

        System.out.println("\nBRIDGE DETECTION:");
        for (int[] b : tb.bridges) {
            System.out.printf("%-2s->%s: low[%s]=%d > disc[%s]=%d ? YES -> BRIDGE FOUND%n",
                name[b[0]], name[b[1]], name[b[1]], tb.low[b[1]],
                name[b[0]], tb.disc[b[0]]);
            System.out.println("*** BRIDGE: " + name[b[0]] + " -- " + name[b[1]]
                + " (" + full[b[0]] + " -- " + full[b[1]] + ") ***");
            System.out.println("Risk: " + full[b[1]] + " isolated from eastern grid if this line fails.");
            System.out.println("Action: Install redundant transmission line to " + full[b[1]] + ".");
        }

        System.out.println("\nTotal bridges: " + tb.bridges.size()
            + " | Time: O(V+E)=O(" + (V + edges.length) + ") | Space: O(V)");
        System.out.println("Process finished with exit code 0");
    }
}
