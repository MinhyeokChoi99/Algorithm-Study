import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        Map<String, Integer> map = new HashMap<>();
        map.put("BANANA", 0);
        map.put("STRAWBERRY", 0);
        map.put("LIME", 0);
        map.put("PLUM", 0);
        for(int i = 0; i < N; i ++) {
            String s = sc.next();
            int a = sc.nextInt();
            map.put(s, map.get(s) + a);
        }

        if(map.containsValue(5)) {
            System.out.print("YES");
        } else {
            System.out.print("NO");
        }
        
    }
}
