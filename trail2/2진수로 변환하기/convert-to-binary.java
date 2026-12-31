import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        StringBuilder sb = new StringBuilder();
        if(n == 0){
            System.out.print(0);
            return;
        }
        while(n > 0){
            sb.append(n%2);
            n /= 2;
        }

        System.out.print(sb.reverse().toString());
    }
}