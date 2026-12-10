import java.util.*;
class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();        
        
        if(a > 0 && b > 0) System.out.print(1);
        if(a > 0 && b < 0) System.out.print(4);
        if(a < 0 && b > 0) System.out.print(2);
        if(a < 0 && b < 0) System.out.print(3);   
            
    }
}
