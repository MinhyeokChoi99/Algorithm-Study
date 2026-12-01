import java.util.*;

class Main{
    
    static int[] dr = new int[] {-1,1,0,0};
    static int[] dc = new int[] {0,0,-1,1}; //사방탐색용 배열
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int M = sc.nextInt();
        int r = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int[][] board = new int[N][M];
        for(int i = 0; i < N; i ++) {
            for(int j = 0; j < M; j++) {
                board[i][j] = sc.nextInt();
            }
        }
        // 입력값 받기 0은 청소안된 칸 1은 벽 -1은 청소한 칸이라 하자 
        
        Deque<int[]> q = new ArrayDeque<>();
        int directionR = new int[] {1,0,-1,0}; // 남서북동
        int directionC = new int[] {0,-1,0,1}; // 남서북동        
        
        board[r][j] = -1;
        q.add(new int[] {r,c,d,0});
        
        while(!q.isEmpty()) {
            int[] cur = q.pop();
            r = cur[0];
            c = cur[1];
            d = cur[2];
            int count = cur[3];
            
            if(board[r][c] == 0) {
                board[r][c] = -1;
                count++;
            }
            
            if(check(r,c)) {
                if(board[r + directionR[(d + 2) % 4]][c + directionC[(d + 2) % 4]] != 1) {
                    r = r + directionR[(d + 2) % 4];
                    c = c + directionC[(d + 2) % 4];
                    q.add(new int[] {r,c,d,count});
                } else {
                    System.out.println(count);
                    break;
                }                
            } else {
                //반시계 회전
                d = (d + 3) % 4;
                if(board[r + directionR[d]][c + directionC[d]] == 0) {
                    r = r + directionR[d];
                    c = c + directionC[d];
                    q.add(new int[] {r,c,d,count})
                }
                //앞쪽칸이 청소되지않은 경우 한칸전진
            }
        }        
    }
    
    public static boolean check(int r, int c) {
        
        boolean check = true;
        
        for(int i = 0; i < 4; i++) {
            if(board[r + dr[i]][c + dc[i]] == 1) {
                check = false;
            }
        }
        
        return check; // check true -> 주변이 깨끗함 check -> false 주변에 청소안된 부분이 있음
    }
}
