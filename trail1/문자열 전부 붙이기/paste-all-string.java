import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n  =Integer.parseInt(br.readLine());

        String answer = "";
        for(int i = 0; i < n; i++){
            answer += br.readLine();
        }       

        System.out.print(answer);
    }
}