import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        // Please write your code here.
        int answer = 0;
        int count = 0;

        for(int i = 0; i < n; i++){
            int num = arr[i];

            if(i == 0 || arr[i] * arr[i-1] > 0){
                count++;
            }else if(arr[i] * arr[i-1] < 0){
                count = 1;
            }

            answer = Math.max(answer,count);
        }

        System.out.print(answer);
    }
}