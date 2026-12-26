import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char c = br.readLine().charAt(0);

        int num = c - 'a';

        num = (num+25) % 26;

        System.out.print((char)(num + 'a'));
    }
}