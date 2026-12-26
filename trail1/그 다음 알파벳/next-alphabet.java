import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char cur = br.readLine().charAt(0);

        int num = cur-'a';
        num = (num+1) % 26;

        System.out.print((char)(num+'a'));
    }
}