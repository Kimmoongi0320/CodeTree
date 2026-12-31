import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int N = Integer.parseInt(sc.next());
        // Please write your code here.
        int pow = 1;
        int num = 0;
        if(N == 0){
            System.out.print(0);
            return;
        }
        while(N > 0){
            num += (N%10) * pow;
            N /= 10;
            pow *= A;
        }

        StringBuilder sb = new StringBuilder();

        while(num > 0){
            sb.append(num % B);
            num /= B;
        }

        System.out.print(sb.reverse().toString());
    }
}