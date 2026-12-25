import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == 'e'){
                str = str.substring(0,i)+str.substring(i+1);
                break;
            }
        }

        System.out.print(str);
    }
}