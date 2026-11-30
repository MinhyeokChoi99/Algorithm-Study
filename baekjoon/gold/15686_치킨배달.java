import java.util.*;

class Main{
    public static void main(String[] args) {
        // 입력값 받기 -> 집, 치킨가게 입력값 받기 -> 집에서 치킨가게까지 거리 최솟값 구하기
        // 시간복잡도 N * M 예상
       Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        Map<int[],Integer> home = new HashMap<>();
        List<int[]> chicken = new ArrayList<>();
        for(int i = 0; i < N; i ++) {
            for(int j = 0; j < N; j++) {
                int cur = sc.nextInt();
                if(cur == 1) {
                    home.put(new int[] {i,j}, 0);
                } else if(cur == 2) {
                    chicken.add(new int[] {i,j});
                }
            }
        }
        
        for(Map.Entry<int[], Integer> entry : home.entrySet()) {
            int max = Integer.MIN_VALUE;
            for(int[] arr : chicken) {
                int dis = calDis(entry.getKey(), arr);
            }
        }
        
    }
    
    public static int calDis(int[] a, int[] b) {
        int r1 = a[0];
        int c1 = a[1];
        int r2 = b[0];
        int c2 = b[1];
        return Math.abs(r1 - r2) + Math.abs(c1 -c2);
    }
}
