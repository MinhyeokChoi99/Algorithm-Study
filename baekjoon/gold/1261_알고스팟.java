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
        boolean[][] visited = new int[N][M];
        
        for(int i = 0; i < N; i ++) {
            String line = br.readLine();
            for(int j = 0; j < M; j++) {
                board[i][j] = line.charAt(j) - '0';
            }
        }
        
        Deque<int[]> q = new ArrayDeque<>();
        
        // 시작 위치[0,0] 목표 위치 [N-1,M-1] int[] -> [r,c,이동거리,부순벽]
        
        q.offer(new int[] {0,0,0,0});
        int minCrash = Integer.MAX_VALUE;
        
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int curR = cur[0];
            int curC = cur[1];
            int dis = cur[2]; // 최단거리를 구하는게 아니기 때문에 dis도 필요없을듯
            int crash = cur[3];
            
            if(visited[curR][curC]) continue; // 이미 방문한 곳이면 패스
            
            if(curR == M - 1 && curC == N - 1) { // 도착하면 최솟값 비교
                minCrash = Math.min(minCrash,crash);
            }
            
            for(int i = 0; i < 4; i ++) { // 사방탐색
                curR = curR + dr[i];
                curC = curC + dc[i];
                
                // 인덱스 범위 및 방문 조건
                if(curR >= 0 || curR < N || curC >= 0 || curC < M || !visited[curR][curC]) {
                    if(board[curR][curC] == 1) { // 벽일 경우 부순다
                        board[curR][curC] = 0; // 안필요하긴함 어차피 방문처리해서 갈 일이 없기 때문에
                        q.offer(new int[] {curR, curC, dis+1, crash+1});
                    } else { // 벽이 아닐경우 지나간다
                        q.offer(new int[] {curR, curC, dis+1, crash});
                    }
                }
            }
        }
        
        System.out.print(minCrash);
        
        
        
        
    }
}
