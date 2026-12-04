import java.util.*;
import java.io.*;

public class Main {
	static int V,E,K; 
	static List<int[]>[] nodes;
	static boolean visited[];
	static int[] minEdgeValue;
	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
		
		V = Integer.parseInt(st.nextToken());
		E = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(br.readLine());
        
        List<List<int[]>> list = new ArrayList<>();
        
        for(int i = 0; i <= V; i ++) {
            list.add(new ArrayList<int[]>());
        }
		
		for(int i = 0; i < E; i ++) {
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int dis = Integer.parseInt(st.nextToken());
            List<int[]> inner = list.get(from);
            inner.add(new int[] {to,dis});
        }
        
        int[] dist = new int[V + 1];
        for(int i = 0; i < dist.length; i ++) {
            dist[i] = Integer.MAX_VALUE;
        }
        
        dist[K] = 0;
        PriorityQueue<int[]> q = new PriorityQueue<>( (a,b) -> a[1] - b[1]);
        q.add(new int[] {K,0});
        
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            if(cur[1] > dist[cur[0]]) continue;
            
            for(int[] arr : list.get(cur[0])) {
                if(cur[1] + arr[1] < dist[arr[0]]) {
                    q.add(new int[] {arr[0],cur[1] + arr[1]});
                    dist[arr[0]] = cur[1] + arr[1];
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i < dist.length; i ++) {
            if(dist[i] == Integer.MAX_VALUE) {
                sb.append("INF\n");
            } else {
                sb.append(dist[i]).append("\n");
            }
        }
        System.out.print(sb);
	    
    }
}
