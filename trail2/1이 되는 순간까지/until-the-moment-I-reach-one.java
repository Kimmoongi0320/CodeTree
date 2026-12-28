import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        System.out.print(getCount(n));
    }

    static int getCount(int n){
        if(n == 1) return 0;

        if(n %2 == 0){
            return getCount(n/2) + 1;
        }else{
            return getCount(n/3) + 1;
        }
    }
}