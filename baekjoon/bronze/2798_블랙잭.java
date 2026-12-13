/*
import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] cards = new int[N];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i ++) {
            cards[i] = Integer.parseInt(st.nextToken());
        }
        // 입력값 받기

        int max = Integer.MIN_VALUE;
        
        for(int i = 0; i < (1 << N); i ++) {
            
            if(Integer.bitCount(i) != 3) continue;
            int total = 0;
            for(int j = 0; j < N; j++) {
                int bit = i & (1 << j);
                if(bit != 0) {
                    total += cards[j];
                }
            }
            if(total > M) continue;
            max = Math.max(max, total);
        }

        System.out.print(max);
    }
}
*/
