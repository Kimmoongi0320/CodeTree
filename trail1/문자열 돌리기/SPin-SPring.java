import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int len = str.length();
        int n = str.length();

        while(len-- > 0){
            System.out.println(str);
            str = str.substring(n-1) + str.substring(0,n-1);
        }
        System.out.println(str);
    }
}