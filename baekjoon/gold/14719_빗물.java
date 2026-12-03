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
            int block = sc.nextInt();
            int k = 0;
            for(int j = block; j > 1; j--) {
                board[H - 1 - k][i] = 1; // 입력받은 block만큼 1로 채우기 board가 1이면 블럭 0이면 빈칸 2는 물
                k++;
            }
        }
        // 입력값 받기
        
        int answer = 0;
        
        for(int i = 0; i < W; i ++) { // 열로 돈다

            while(true) {
                
                // 물을 떨어뜨릴 수 있나?
                if(board[0][i] == 1 || board[0][i] == 2) {
                    break; // 물을 떨어뜨릴 수 없다    
                }
                
                // 물이 아래로 흐르나?
                int r;
                while(true) {
                    r = 1;
                    if(board[r][i] == 0) {
                        r++; // 아래로 한칸씩 흘리기
                    } else {
                        board[r][i] = 2;
                        answer++;
                        break;
                    }
                }//while
                
                // 물이 왼쪽으로 흐를 수 있나?
                int c = i;
                while(true) {
                    if(c - 1 >= 0 || board[r][c - 1] == 0) {
                        c--;
                    } else { // 더 이상 왼쪽으로 흐를 수 없으면 물을 내려놓고 종료
                        board[c][i] = 2;
                        answer++;
                        break;
                    }
                } 
            } //while
        }//for
        
        system.out.println(answer);
    }
}
