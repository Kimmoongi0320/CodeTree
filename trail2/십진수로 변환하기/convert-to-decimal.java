import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String binary = sc.next();
        // Please write your code here.
        int answer = 0;

        int n = binary.length()-1;

        for(int i = 0; i < n+1; i++){
            answer += Integer.parseInt(String.valueOf(binary.charAt(n-i))) * (int)(1 << i);
        }

        System.out.print(answer);

    }
}