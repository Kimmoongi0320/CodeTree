import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n  =Integer.parseInt(br.readLine());
        System.out.print(fibo(n));
    }

    static int fibo(int n){
        if(n == 1 || n == 2) return 1;

        return fibo(n-1) + fibo(n-2);
    }
}