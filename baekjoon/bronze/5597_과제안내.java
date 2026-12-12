import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[31];
        for(int i = 0; i < 28; i ++) {
            int num = sc.nextInt();     
            arr[num] = num;
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= 30; i++) {
            if(arr[i] == 0) sb.append(i).append("\n");
        }
        
        System.out.print(sb);
    }
}
