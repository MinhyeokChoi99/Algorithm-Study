import java.util.*;

class Main{
    public static void main(String[] args) {
        /*
        1. 물을 떨어뜨릴 수 있나? 벽이거나 물인가?
        2. 물을 아래로 내리기
        3. 물이 넘치지않는가?
        */
        Scanner sc = new Scanner(System.in);
        int H = sc.nextInt();
        int W = sc.nextInt();
        int[][] board = new int[H][W];
        for(int i = 0; i < W; i ++) {
            int block = sc.nextInt();
            int k = 0;
            for(int j = block; j > 0; j--) {
                board[H - 1 - k][i] = 1; // 입력받은 block만큼 1로 채우기 board가 1이면 블럭 0이면 빈칸
                k++;
            }
        }
        // 입력값 받기
        int total = 0;
        for(int i = 0; i < W; i ++) { //열 탐색
            int r = 0;
            while(H > r && board[r][i] == 0) {
                r++;
            }
            r--; // 어디까지 내려갈 수 있는지 확인

            while(r >= 0) { // 아래서부터 한칸씩 올라오면서 본다
                int left = i;
                int right = i;
                while(left - 1 >= 0 && board[r][left - 1] == 0) left--; // 왼쪽으로 보내기
                while(right + 1 <= W - 1 && board[r][right + 1] == 0) right++; //오른쪽으로 보내기
                if(left == 0 || right == W - 1) break; // 넘침
                total++; // 넘치지않았으면 추가
                r--; // 위에칸 볼 준비
            }
        }
        System.out.println(total);
    }
}
