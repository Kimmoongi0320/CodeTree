import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String a = br.readLine();
        String b = br.readLine();

        if(!a.contains(b)){
            System.out.print(-1);
            return;
        }

        for(int i = 0; i+b.length() <= a.length(); i++){
            if(a.substring(i,i+b.length()).equals(b)){
                System.out.print(i);
                return;
            }
        }
    }
}