import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());

        String str = st.nextToken();
        int n = Integer.parseInt(st.nextToken());

        while(n-- > 0){
            int cmd = Integer.parseInt(br.readLine());
            if(cmd == 1){
                str = str.substring(1) + str.substring(0,1);
                System.out.println(str);
            }else if(cmd == 2){
                str = str.substring(str.length()-1) + str.substring(0,str.length()-1);
                System.out.println(str);
            }else{
                StringBuilder sb = new StringBuilder(str);
                str = sb.reverse().toString();
                System.out.println(str);
            }
        }
    }
}