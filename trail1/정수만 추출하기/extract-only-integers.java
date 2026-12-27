import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        String a = st.nextToken();
        String b = st.nextToken();

        int answer = 0;

        for(int i = 0; i < a.length(); i++){
            char cur = a.charAt(i);

            if(!Character.isDigit(cur)){
                answer += Integer.parseInt(a.substring(0,i));
                break;
            }else if(i == a.length()-1){
                answer += Integer.parseInt(a.substring(0));
            }
        }

        for(int i = 0; i < b.length(); i++){
            char cur = b.charAt(i);

            if(!Character.isDigit(cur)){
                answer += Integer.parseInt(b.substring(0,i));
                break;
            }else if(i == b.length()-1){
                answer += Integer.parseInt(b.substring(0));
            }
        }

        System.out.print(answer);
    }
}