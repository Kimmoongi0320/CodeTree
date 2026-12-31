import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        // Please write your code here.

        int answer = 0;
        int min = 11;
        int hour = 11;
        int day = 11;

        if(A < 11 || (A == 11 && B < 11) || (A == 11 && B == 11 && C < 11)){
            System.out.print(-1);
            return;
        }

        while(day != A || hour != B || min != C){
            answer++;

            min++;

            if(min == 60){
                min = 0;
                hour++;
            }
            if(hour == 24){
                hour = 0;
                day++;
            }
        }

        System.out.print(answer);
    }
}