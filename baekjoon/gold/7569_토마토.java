import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int H = Integer.parseInt(st.nextToken());
        
        int[][][] tomato = new int[N][M][H];
        
        for(int h = 0; h < H; h ++) {
            for(int r = 0; r < N; r++) {
                st = new StringTokenizer(br.readLine());
                for(int c = 0; c < M; c++) {
                    tomato[r][c][h] = Integer.parseInt(st.nextToken());
                }
            }
        } // 입력값 받기
        
        Deque<int[]> q = new ArrayDeque<>(); // 하루 회차용 큐
        int cnt = 0; // q에 넣은 횟수
        int day = 0;

        int[] dr = new int[] {-1,1,0,0,0,0}; // 상 하 좌 우 위층 아래층
        int[] dc = new int[] {0,0,-1,1,0,0};
        int[] dh = new int[] {0,0,0,0,-1,1};
        
        for(int h = 0; h < H; h ++) {
            for(int r = 0; r < N; r++) {
                for(int c = 0; c < M; c++) {
                    if(tomato[r][c][h] == 1) {
                        q.add(new int[] {r, c, h});
                        cnt++;
                    }
                    
                }
            }
        }

        if(cnt == 0) {
            System.out.print(-1);
            return;
        }

        while(!q.isEmpty()) {
            int nextCnt = 0;
            
            for(int i = 0; i < cnt; i ++) {
                int[] cur = q.pop();

                for(int j = 0; j < 6; j++) {
                    int nr = cur[0] + dr[j];
                    int nc = cur[1] + dc[j];
                    int nh = cur[2] + dh[j];
                    if(nr >= 0 && nr < N && nc >= 0 && nc < M && nh >= 0 && nh < H) {
                        if(tomato[nr][nc][nh] == 0) {
                            q.add(new int[] {nr,nc,nh});
                            tomato[nr][nc][nh] = 1;
                            nextCnt++;    
                        }
                    }
                }
            }
            
            if(nextCnt == 0) { // 더 이상 익힐게 없다
                for(int h = 0; h < H; h++) {
                    for(int r = 0; r < N; r++) {
                        for(int c = 0; c < M; c++) {
                            if(tomato[r][c][h] == 0) {
                                System.out.print(-1);    
                                return;
                            }
                            
                        }
                    }
                }
                System.out.print(day);
                return;
            } else {
                // 더 익힐게 있다는 뜻
                cnt = nextCnt;
                day++;
                continue;
            }
        }//while  

        System.out.print(day);
    }
}
