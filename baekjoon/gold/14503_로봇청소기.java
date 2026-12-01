import java.util.*;

class Main{
    
    static int[] dr = new int[] {-1,1,0,0};
    static int[] dc = new int[] {0,0,-1,1}; //사방탐색용 배열
    static int[][] board;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int M = sc.nextInt();
        int r = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        board = new int[N][M];
        for(int i = 0; i < N; i ++) {
            for(int j = 0; j < M; j++) {
                board[i][j] = sc.nextInt();
            }
        }
        // 입력값 받기 0은 청소안된 칸 1은 벽 -1은 청소한 칸이라 하자 
        
        Deque<int[]> q = new ArrayDeque<>();
        int[] directionR = new int[] {-1,0,1,0}; // 북동남서
        int[] directionC = new int[] {0,1,0,-1}; // 북동남서        
        
        q.add(new int[] {r,c,d,0});
        
        while(!q.isEmpty()) {
            int[] cur = q.pop();
            r = cur[0];
            c = cur[1];
            d = cur[2];
            int count = cur[3];
            
            if(board[r][c] == 0) { // 청소가 안됐으면 청소하고 count++
                board[r][c] = -1;
                count++;
            }
            
            if(check(r,c)) { // 주변에 청소안된 칸이 없는 경우
                if(board[r + directionR[(d + 2) % 4]][c + directionC[(d + 2) % 4]] != 1) { 
                    // 뒤로 후진가능할경우 후진
                    r = r + directionR[(d + 2) % 4];
                    c = c + directionC[(d + 2) % 4];
                    q.add(new int[] {r,c,d,count});
                } else { // 후진이 안되면 종료
                    System.out.println(count);
                    break;
                }                
            } else { // 청소가 안된 칸이 있는 경우
                //반시계 회전
                d = (d + 3) % 4;
                if(board[r + directionR[d]][c + directionC[d]] == 0) {
                    // 회전에서 앞으로 갈 수 있으면 전진
                    r = r + directionR[d];
                    c = c + directionC[d];
                }
                q.add(new int[] {r,c,d,count});
            }
        }        
    }
    
    public static boolean check(int r, int c) { //주변 네 방향을 탐색
        
        boolean check = true;
        
        for(int i = 0; i < 4; i++) {
            if(board[r + dr[i]][c + dc[i]] == 0) {
                check = false;
            }
        }
        
        return check; // check true -> 주변이 깨끗함 check -> false 주변에 청소안된 부분이 있음
    }
}
