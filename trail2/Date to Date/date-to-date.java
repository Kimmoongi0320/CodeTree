import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int d1 = sc.nextInt();
        int m2 = sc.nextInt();
        int d2 = sc.nextInt();
        // Please write your code here.
        int[] dayOfMonth = {0,31,28,31,30,31,30,31,31,30,31,30,31};

        int answer = 1;
        
        while(m1 != m2 || d1 != d2){
            answer++;
            d1++;

            if(d1 > dayOfMonth[m1]){
                d1 = 1;
                m1++;
            }
        }

        System.out.print(answer);
    }
}