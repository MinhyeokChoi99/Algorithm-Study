import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int hund = b / 100;
        int ten = b % 100 / 10;
        int one = b % 100 % 10;
        
        System.out.println(a * one);
        System.out.println(a * ten);
        System.out.println(a * hund);
        System.out.println(a * b);        
    }
}
