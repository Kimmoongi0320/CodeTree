import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int answer = 1;

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i= 0; i < n; i++){
            int num = Integer.parseInt(st.nextToken());
            int g = gcd(answer,num);

            answer = answer*num/g;
        }

        System.out.print(answer);
    }

    static int gcd(int a, int b){
        while(b > 0){
            int last = a%b;
            a = b;
            b = last;
        }

        return a;
    }
}