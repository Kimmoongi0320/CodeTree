import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        printStrict(n);
        System.out.println();
        printReverse(n);
    }

    public static void printStrict(int n){
        if(n == 0) return;
        printStrict(n-1);
        System.out.print(n+" ");
    }

    public static void printReverse(int n){
        if(n == 0) return;
        System.out.print(n+" ");
        printReverse(n-1);
    }
}