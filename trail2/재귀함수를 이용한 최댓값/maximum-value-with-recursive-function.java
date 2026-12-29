import java.util.*;
import java.io.*;
public class Main {
    static int n;
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        System.out.print(maximum(arr,0,0));
    }

    static int maximum(int[] arr, int idx,int num){
        if(idx == n){
            return num;
        }

        if(arr[idx] > num){
            return maximum(arr,idx+1,arr[idx]);
        }else{
            return maximum(arr,idx+1,num);
        }
    }
}