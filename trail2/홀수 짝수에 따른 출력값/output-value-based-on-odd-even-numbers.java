import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        System.out.print(total(n));
    }

    static int total(int n){
        if(n == 1 || n == 2) return n;

        return total(n-2) + n;
    }
}