import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n  =Integer.parseInt(br.readLine());
        System.out.print(fact(n));
    }

    static int fact(int n){
        if(n ==1) return 1;

        return fact(n-1) * n;
    }
}