import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        if(a == b && b == c) System.out.print(10000 + a * 1000);
        if(a == b && a != c) System.out.print(a * 100 + 1000);
        if(b == c && b != a) System.out.print(b * 100 + 1000);
        if(a == c && b != a) System.out.print(a * 100 + 1000);        
        if(a != b && b != c && a != c) System.out.print(Math.max(Math.max(a,b),c)*100);
    }
}
