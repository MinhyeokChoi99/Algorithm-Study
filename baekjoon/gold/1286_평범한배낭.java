import java.util.*;
import java.io.*;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken()); // 물건개수
        int K = Integer.parseInt(st.nextToken()); // 용량한도
                
        int[][] dp = new int[N + 1][K + 1]; // 물건, 배낭무게
        
        for(int i = 1; i <= N; i ++) {
            st = new StringTokenizer(br.readLine()); 
            int weight = Integer.parseInt(st.nextToken());
            int value = Integer.parseInt(st.nextToken());
            
            for(int j = 0; j < K + 1; j++) {
                dp[i][j] = dp[i-1][j]; // 안넣는경우
                if(j >= weight) {
                    if(dp[i-1][j - weight] + value > dp[i][j]) dp[i][j] = dp[i-1][j - weight] + value; // 안넣는경우                    
                }
            }
        }
        System.out.print(dp[N][K]);
    }
}
