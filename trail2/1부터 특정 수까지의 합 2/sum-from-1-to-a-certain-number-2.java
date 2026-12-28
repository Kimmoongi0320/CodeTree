import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        System.out.print(sumTotal(n,0));
    }

    static int sumTotal(int n, int sum){
        if(n == 0) return sum;

        return sumTotal(n-1,sum+n);
    }
}