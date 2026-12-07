import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        
        int[] dr = new int[] {1,-1,0,0};
        int[] dc = new int[] {0,0,-1,1};
        
        int[][] board = new int[N][M];
        int[][] node = new int[N][M];
        
        int[] dist = new int[N * M];
        Arrays.fill(dist, Integer.MAX_VALUE);
                
        
        for(int i = 0; i < N; i ++) {
            String line = br.readLine();
            for(int j = 0; j < M; j++) {
                board[i][j] = line.charAt(j) - '0';
            }
        } //board생성
        
        int count = 0;
        for(int i = 0; i < N; i ++) {
            for(int j = 0; j < M; j++) {
                node[i][j] = count;
                count++;
            }
        } // 정점생성
        
        
        List<List<int[]>> graph = new ArrayList<>();
        
        for(int i = 0; i < N * M; i ++) {
            graph.add(new ArrayList<int[]>());
        }
        
        for(int i = 0; i < N; i ++) {
            for(int j = 0; j < M; j++) {
                for(int k = 0; k < 4; k ++) {
                    int nr = i + dr[k];
                    int nc = j + dc[k];
                    if(nr >= 0 && nr < N && nc >= 0 && nc < M) {
                        graph.get(node[i][j]).add(new int[] {node[nr][nc], board[nr][nc]});
                    }                    
                }
            }
        } // 그래프 생성
        
        PriorityQueue<int[]> pq = new PriorityQueue<>( (a, b) -> a[1] - b[1]);
        pq.offer(new int[] {0,0});
        dist[0] = 0;
        
        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            
            if(cur[1] > dist[cur[0]]) continue; // 더 크면 패스
                     
            for(int[] arr : graph.get(cur[0])) {
                int nd = cur[1] + arr[1]; 
                if(nd < dist[arr[0]]) {
                    dist[arr[0]] = nd;
                    pq.offer(new int[] {arr[0], nd});
                }
            }
        }      
        System.out.print(dist[N * M - 1]);
    }
}
