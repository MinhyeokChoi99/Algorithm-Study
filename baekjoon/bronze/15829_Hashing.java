import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        String s = br.readLine();

        long total = 0L;
        long pow = 1L;
        long module = 1234567891L;
        for(int i = 0; i < N; i ++) {
            int num = s.charAt(i) - 'a' + 1;
            total += num * pow % module;
            pow = (pow * 31) % module;
        }

        System.out.print(total % module);
        
    }
}
