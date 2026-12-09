import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int finish = sc.nextInt() * 60 + sc.nextInt() + sc.nextInt();
        int hour = finish / 60 >= 24 ? finish / 60 - 24 : finish / 60;
        int min = finish % 60;
        System.out.print(hour + " " + min);
        
        
    }
}
