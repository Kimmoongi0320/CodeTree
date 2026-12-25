import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] nums = new int[10];
        for(int i = 0; i < 10; i++){
            nums[i] = Integer.parseInt(st.nextToken());
        }

        int count  = 0;
        int total = 0;

        for(int num : nums){
            if(num >= 250) break;
            total += num;
            count++;
        }

        System.out.printf("%d %.1f",total,(double)total/count);
    }
}