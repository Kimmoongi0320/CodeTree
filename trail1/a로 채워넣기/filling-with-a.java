import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        char[] arr = str.toCharArray();
        arr[1] = 'a';
        arr[str.length()-2] = 'a';

        System.out.print(String.valueOf(arr));
    }
}