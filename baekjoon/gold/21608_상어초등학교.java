import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int[][] board = new int[N][N];

        int[] dr = new int[] {1,-1,0,0};
        int[] dc = new int[] {0,0,-1,1};
        Map<Integer, List<Integer>> likes = new HashMap<>();

        for(int i = 0; i < N * N; i ++) {
            st = new StringTokenizer(br.readLine());
            int student = Integer.parseInt(st.nextToken());
            List<Integer> list = new ArrayList<>();
            for (int k = 0; k < 4; k++) {
                list.add(Integer.parseInt(st.nextToken()));
            }
            likes.put(student, list);
            int bestR = 0; // 최적의 자리
            int bestC = 0;
            int maxFriend = -1; // 최대로 찾은 친구 수
            int maxEmpty = 0; // 최대로 찾은 빈칸 수
            for(int r = 0; r < N; r ++) { // board 배열을 돌면서 어디 앉아야할지 찾는다
                for(int c = 0; c < N; c++) {
                    if(board[r][c] != 0) continue; // 이미 누군가 자리를 점유한것이기 때문에 볼 필요가 없다

                    int friend = 0; // 보고 있는 칸에서 인접한 친구의 수
                    int empty = 0; // 보고 있는 칸에서 인접한 빈자리의 수
                    for(int j = 0; j < 4; j ++) { // 빈 자리일 경우 사방 탐색 시작
                        int nr = r + dr[j];
                        int nc = c + dc[j];

                        if(nr >= 0 && nr < N && nc >= 0 && nc < N) {
                            if(likes.get(student).contains(board[nr][nc])) friend++;
                            if(board[nr][nc] == 0) empty++;
                        }
                    }
                    if(friend > maxFriend || (friend == maxFriend && empty > maxEmpty)) { // 주변에 친구가 더 많거나 친구는 같은데 빈자리가 더 많으면 최적값이 갱신
                        maxFriend = friend;
                        maxEmpty = empty;
                        bestR = r;
                        bestC = c;
                    }
                }
            }
            board[bestR][bestC] = student;
        }
        // 모두 자리에 앉힘

        int[] score = new int[] {0,1,10,100,1000};
        int total = 0;

        for(int r = 0; r < N; r ++) {
            for(int c = 0; c < N; c++) {
                int student = board[r][c];
                int cnt = 0;

                for(int i = 0; i < 4; i ++) {
                    int nr = r + dr[i];
                    int nc = c + dc[i];
                    if(nr >= 0 && nr < N && nc >= 0 && nc < N) {
                        if(likes.get(student).contains(board[nr][nc])) cnt++;
                    }
                }
                total += score[cnt];
            }
        }
        System.out.print(total);      
    }
}
