import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < N; i ++) {
            int score = sc.nextInt();
            max = Math.max(max, score);
            arr[i] = score;
        }
        double[] arr2 = new double[N];
        for(int i = 0; i < N; i ++) {
            arr2[i] = (double) arr[i] / (double) max * 100;
        }
        
        double total = 0;
        for(int i = 0; i < N; i ++) {
            total += arr2[i];
        }
        
        double avg = total / (double) N;
        System.out.print(avg);
    }
}
