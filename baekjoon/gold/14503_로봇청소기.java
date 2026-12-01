import java.util.*;

class Main{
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
        
        while(!q.isEmpty()) {
            // 로직작성
            
        }
        
    }
}
