import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int[] nums = new int[n];
        for(int i = 0; i < n; i++){
            int num = Integer.parseInt(st.nextToken());
            nums[i] = num;
        }

        for(int i = n-1; i >= 0; i--){
            if(nums[i] % 2 ==0) sb.append(nums[i]).append(" ");
        }

        System.out.print(sb.toString());

       
    }
}