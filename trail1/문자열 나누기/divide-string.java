import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String total = "";

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st= new StringTokenizer(br.readLine());

        for(int i = 0; i < n; i++){
            total += st.nextToken();
        }       

        int start = 0;
        int end = total.length();

        while(start+5 < end){
            System.out.println(total.substring(start,start+5));
            start+= 5;
        }

        System.out.print(total.substring(start,end));
    }
}