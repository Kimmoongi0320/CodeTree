import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;
        int answer = 0;
        // Please write your code here.
        for(int i = 0; i < n; i++){
            if(i == 0 || arr[i-1] == arr[i]){
                count++;
            }

            else if(arr[i-1] != arr[i]){
                count = 1;
            }

            answer = Math.max(answer,count);
        }

        System.out.print(answer);
    }
}