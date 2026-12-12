import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int t = 0;
        for(int i = 1; i <= a; i ++) t+= i;
        
        System.out.print(t);
    }
}
