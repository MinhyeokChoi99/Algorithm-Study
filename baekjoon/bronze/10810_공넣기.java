import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();        
        int[] basket = new int[N+1];
        for(int i = 0; i < M; i ++) {
            int from = sc.nextInt();
            int to = sc.nextInt();
            int number = sc.nextInt();
            for(int j = from; j <= to; j ++) {
                basket[j] = number;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <  N + 1; i ++) {
            sb.append(basket[i]).append(" ");
        }
        
        System.out.print(sb);
    }
}
