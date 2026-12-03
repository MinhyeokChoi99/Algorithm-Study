import java.util.*;

class main{
    public static void main(String[] args) {
        /*
        1. 물을 떨어뜨릴 수 있나? 벽이거나 물인가?
        2. 물이 아래로 내려가나?
        3. 물을 아래로 내리기
        4. 물이 왼쪽으로 흐를 수 있나?
        5. 물을 왼쪽으로 붙이기
        6. 물이 넘쳐흐르나? 
        */
        Scanner sc = new Scanner(System.in);
        int H = sc.nextInt();
        int W = sc.nextInt();
        int[][] board = new int[H][W];
        for(int i = 0; i < W; i ++) {
            for(int j = H - 1; j <= 0; j--) {
                board[i][j] = sc.nextInt();
            }
        }
        // 입력값 받기
        
        for(int i = 0; i < W; i ++) { // 열로 돈다
            boolean check = true;
            while(check) {
                    
            } //while
        }//for
        
    }
}
