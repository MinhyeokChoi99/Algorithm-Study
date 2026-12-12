import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] arr = new int[N+1];
        for(int i = 1; i < N + 1; i ++) {
            arr[i] = i;
        }
        
        for(int i = 0; i < M; i ++) {
            int start = sc.nextInt();
            int end = sc.nextInt();
            for(int j = 0; j < (end - start + 1) / 2; j++) {
                int temp = arr[start + j];
                arr[start + j] = arr[end - j];
                arr[end - j] = temp;
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i < arr.length; i ++) {
            sb.append(arr[i]).append(" ");
        }
        
        System.out.print(sb);
        
    }
}
