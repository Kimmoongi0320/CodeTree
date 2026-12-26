import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();

        char a = line.charAt(0);
        char b = line.charAt(2);

        int sum = (int) a + (int) b;
        int minus = Math.abs((int) a - (int) b);
        System.out.printf("%d %d",sum,minus);
    }
}