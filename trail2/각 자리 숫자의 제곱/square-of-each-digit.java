import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        System.out.print(sumPow(n));
    }

    static int sumPow(int n){
        if(n < 10) return n*n;

        return sumPow(n/10) + (n%10)*(n%10);
    }
}