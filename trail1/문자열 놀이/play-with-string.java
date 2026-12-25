import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        String str = st.nextToken();
        int n = Integer.parseInt(st.nextToken());

        char[] arr = str.toCharArray();

        while(n-- > 0){
            st = new StringTokenizer(br.readLine());
            int command = Integer.parseInt(st.nextToken());

            if(command == 1){
                int a = Integer.parseInt(st.nextToken())-1;
                int b = Integer.parseInt(st.nextToken())-1;

                char temp = arr[a];
                arr[a] = arr[b];
                arr[b] = temp;
            }else{
                char x = st.nextToken().charAt(0);
                char y = st.nextToken().charAt(0);

                for(int i= 0; i < str.length(); i++){
                    if(arr[i] == x) arr[i] = y;
                }
            }
            System.out.println(String.valueOf(arr));
        }

        
    }
}