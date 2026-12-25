import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String ee = "No";
        String ab = "No";

        String str = br.readLine();

        if(str.contains("ee")) ee  ="Yes";
        if(str.contains("ab")) ab  ="Yes";

        System.out.printf("%s %s",ee,ab);


    }
}