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
        
        int[] dist = new int[V + 1];
        for(int i = 0; i < dist.length; i ++) {
            dist[i] = Integer.MAX_VALUE;
        }
        
        dist[K] = 0;
        PriorityQueue<int[]> q = new PriorityQueue<>(a,b -> a[1] - b[1]);
        q.add(new int[] {K,0});
        
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            if(cur[1] < dist[cur[0]]) continue;
            
            for(int[] arr : list.get(cur[0])) {
                if(cur[1] + arr[1] < dis[arr[0]]) {
                    q.add(new int[] {arr[0],cur[1] + arr[1]});
                    dist[arr[0]] = cur[1] + arr[1];
                }
            }
        }
        
        for(int i = 0; i < dist.legnth; i ++) {
            if(dist[1] == Integer.MAX_VALUE) {
                System.out.println("INF");
            } else {
                System.out.println(dist[i]);
            }
        }
	    
    }
}
