import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        String str = st.nextToken();
        String target = st.nextToken();

        String answer = "No";

        for(int i= 0; i < str.length(); i++){
            if(String.valueOf(str.charAt(i)).equals(target)){
                System.out.print(i);
                return;
            }
        }

        System.out.print(answer);
    }
}