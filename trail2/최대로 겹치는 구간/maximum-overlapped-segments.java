import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] x2 = new int[n];
        int[] count = new int[201];
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            x2[i] = sc.nextInt();

            for(int j = x1[i]+100; j < x2[i]+100; j++){
                count[j]++;
            }
        }
        // Please write your code here.
        int answer =0 ;
        for(int i= 0; i < 201; i++){
            answer = Math.max(answer,count[i]);
        }

        System.out.print(answer);
    }
}