import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st= new StringTokenizer(br.readLine());
        String a = st.nextToken();
        String b = st.nextToken();

        int answer = Integer.parseInt(a+b) + Integer.parseInt(b+a);

        System.out.print(answer);
    }
}