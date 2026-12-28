import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        printHello(n);
    }

    static void printHello(int n){
        if(n == 0) return;

        System.out.println("HelloWorld");
        printHello(n-1);
        return;
    }
}