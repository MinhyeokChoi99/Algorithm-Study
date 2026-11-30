import java.util.*;

class Main{
    public static void main(String[] args) {
        // 입력값 받기 -> 집, 치킨가게 입력값 받기 -> 치킨가게 M개 고르기 -> 최소값 구하기
        // 시간복잡도 N * M 예상
       Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        
        List<int[]> homes = new ArrayList<>();        
        List<int[]> chickens = new ArrayList<>();
        
        for(int i = 0; i < N; i ++) {
            for(int j = 0; j < N; j++) {
                int cur = sc.nextInt();
                if(cur == 1) {
                    homes.add(new int[] {i,j});
                } else if(cur == 2) {
                    chickens.add(new int[] {i,j});
                }
            }
        }
        
        int minChickenDis = Integer.MAX_VALUE;
        
        for(int i = 0; i < (1 << chickens.size()); i ++) {
            List<int[]> list = new ArrayList<>();
            for(int j = 0; j < chickens.size(); j++) {
                if((i & (1 << j)) != 0) {
                    list.add(chickens.get(j));
                }
            } // 가게 M개 고르기
                
            if(list.size() == M) {
                int totalDis = 0;
                for(int[] home : homes) {
                    int minHome = Integer.MAX_VALUE;
                    for(int[] a : list) {
                        int dis = calDis(home, a);
                        if(dis < minHome) {
                            minHome = dis;
                        }
                    }
                    totalDis += minHome;
                }
                    minChickenDis = Math.min(minChickenDis, totalDis);
            }
            
        }
        System.out.println(minChickenDis);

    }
    
    public static int calDis(int[] a, int[] b) {
        int r1 = a[0];
        int c1 = a[1];
        int r2 = b[0];
        int c2 = b[1];
        return Math.abs(r1 - r2) + Math.abs(c1 -c2);
    }
}
