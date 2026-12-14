import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < N; i ++) {
            String s = sc.nextLine();
            int[] answer = recursion(s, 0, s.length() - 1, 1);
            sb.append(answer[0]).append(" ").append(answer[1]).append("\n"); 
        }
        System.out.print(sb);
    }

    public static int[] recursion(String s, int start, int end, int cnt) {
        if(start >= end) return new int[] {1, cnt};
        if(s.charAt(start) != s.charAt(end)) {
            return new int[] {0, cnt};
        } else {
            return recursion(s, start + 1, end - 1, cnt + 1);    
        }
    }
}
