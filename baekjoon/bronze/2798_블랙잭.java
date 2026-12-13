import java.util.*;
import java.io.*;

class Main {
    static int N, M;
    static int max = Integer.MIN_VALUE;
    static int[] cards;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        cards = new int[N];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i ++) {
            cards[i] = Integer.parseInt(st.nextToken());
        }
        // 입력값 받기
        
        dfs(0, 0, 0);

        System.out.print(max);
    }

    public static void dfs(int start, int count, int sum) {
        
        if(sum > M) return; 

        if(count == 3) {
            max = Math.max(sum, max);
            return;
        }

        for(int i = start; i < N; i ++) {
            dfs(i + 1, count + 1, sum + cards[i]);
        }
    }
}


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
