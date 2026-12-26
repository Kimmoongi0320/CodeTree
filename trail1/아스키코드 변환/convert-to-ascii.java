import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        char a = line.charAt(0);

        int num = Integer.parseInt(line.substring(2));

        System.out.printf("%d %c",(int)a, (char)num);
    }
}