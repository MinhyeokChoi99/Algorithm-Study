import java.util.*;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt() / 4;
        StringBuilder sb = new StringBuilder();
       
        for(int i = 0; i < n; i ++) {
            sb.append("long ");    
        }
        
        sb.append("int");
        
        System.out.print(sb);
        
    }
}
