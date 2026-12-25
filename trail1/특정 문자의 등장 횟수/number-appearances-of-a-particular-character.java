import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int ee = 0;
        int eb = 0;

        String str = br.readLine();

        for(int i= 0; i < str.length()-1; i++){
            if(str.substring(i,i+2).equals("ee"))ee++;
            if(str.substring(i,i+2).equals("eb"))eb++;
        }

        System.out.printf("%d %d",ee,eb);
    }
}