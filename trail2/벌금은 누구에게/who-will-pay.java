import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();
        int[] penalizedPerson = new int[m];
        for (int i = 0; i < m; i++) {
            penalizedPerson[i] = sc.nextInt();
        }
        // Please write your code here.
        int[] count = new int[n+1];

        int answer = -1;
        for(int i= 0; i < m; i++){
            int num = penalizedPerson[i];
            count[num]++;

            if(count[num] >= k) {
                answer = num;
                break;
            }
        }

        System.out.print(answer);
    }
}