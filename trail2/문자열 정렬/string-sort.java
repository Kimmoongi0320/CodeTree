import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String str = br.readLine();
        char[] cha = str.toCharArray();

        Arrays.sort(cha);

        System.out.print(String.valueOf(cha));
    }
}