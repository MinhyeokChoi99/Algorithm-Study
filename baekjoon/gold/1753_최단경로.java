import java.util.*;

public class Main {
	static int V,E,K; 
	static List<int[]>[] nodes;
	static boolean visited[];
	static int[] minEdgeValue;
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		
		V = sc.nextInt();
		E = sc.nextInt();
		K = sc.nextInt();
        
        List<List<int[]>> list = new ArrayList<>();
        
        for(int i = 0; i <= V; i ++) {
            list.add(new ArrayList<int[]>());
        }
		
		for(int i = 0; i < E; i ++) {
            int from = sc.nextInt();
            int to = sc.nextInt();
            int dis = sc.nextInt();
            List<int[]> inner = list.get(from);
            inner.add(new int[] {to,dis});
        }
        
        int[] dist = new int[V];
        for(int i = 0; i < dist.length; i ++) {
            dist[i] = Integer.MAX_VALUE;
        }
        
        dist[K] = 0;
        
        q.add(new int[]);
        PriorityQueue<int[]> q = new PriorityQueue<>();
        
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            
        }
	    
    }
}
