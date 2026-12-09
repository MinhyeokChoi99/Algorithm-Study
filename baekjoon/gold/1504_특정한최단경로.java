import java.util.*;
import java.io.*;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());
        
        List<List<int[]>> graph = new ArrayList<>();
        for(int i = 0; i <= N; i ++) {
            graph.add(new ArrayList<int[]>());
        }
        for(int i = 0; i < E; i ++) {
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());
            graph.get(from).add(new int[] {to, weight});
            graph.get(to).add(new int[] {from, weight});
        }
        
        st = new StringTokenizer(br.readLine());
        int v1 = Integer.parseInt(st.nextToken());
        int v2 = Integer.parseInt(st.nextToken());
        // 입력값 받기 및 그래프 생성
        
        int[] distS = new int[N + 1];
        int[] distV1 = new int[N + 1];
        int[] distV2 = new int[N + 1];
        Arrays.fill(distS, Integer.MAX_VALUE);
        Arrays.fill(distV1, Integer.MAX_VALUE);
        Arrays.fill(distV2, Integer.MAX_VALUE);        
        
        PriorityQueue<int[]> pq = new PriorityQueue<>( (a, b) -> a[1] - b[1]);
        distS[1] = 0;
        pq.offer(new int[] {1,0});
            
        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            
            if(cur[1] > distS[cur[0]]) continue;
            
            for(int[] arr : graph.get(cur[0])) {
                int nd = cur[1] + arr[1];
                if(nd < distS[arr[0]]) {
                    distS[arr[0]] = nd;
                    pq.offer(new int[] {arr[0],nd});
                }
            }
        }
        
        distV1[v1] = 0;
        pq.offer(new int[] {v1,0});
            
        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            
            if(cur[1] > distV1[cur[0]]) continue;
            
            for(int[] arr : graph.get(cur[0])) {
                int nd = cur[1] + arr[1];
                if(nd < distV1[arr[0]]) {
                    distV1[arr[0]] = nd;
                    pq.offer(new int[] {arr[0],nd});
                }
            }
        }
        
        distV2[v2] = 0;
        pq.offer(new int[] {v2,0});
            
        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            
            if(cur[1] > distV2[cur[0]]) continue;
            
            for(int[] arr : graph.get(cur[0])) {
                int nd = cur[1] + arr[1];
                if(nd < distV2[arr[0]]) {
                    distV2[arr[0]] = nd;
                    pq.offer(new int[] {arr[0],nd});
                }
            }
        }
        
        long answer1 = (long)distS[v1] + (long)distV1[v2] + (long)distV2[N];
        long answer2 = (long)distS[v2] + (long)distV2[v1] + (long)distV1[N];
        
        if(answer1 > Integer.MAX_VALUE || answer2 > Integer.MAX_VALUE) {
            System.out.print(-1);    
        } else {
            System.out.print(Math.min(answer1,answer2));
        }
        
            
    }
}
