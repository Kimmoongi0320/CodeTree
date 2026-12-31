import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        // Please write your code here.

        int answer = 0;
        while(a != c || b != d){
            answer++;

            b++;
            if(b == 60){
                b = 0;
                a++;
            }
        }

        System.out.print(answer);
    }
}