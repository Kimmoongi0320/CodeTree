import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] count = new int[2001];
        int cur = 1000;
        for (int i = 0; i < N; i++) {
            int x = sc.nextInt();
            char dir = sc.next().charAt(0);
            // Please write your code here.

            if(dir == 'L'){
                for(int j = cur-1; j >= cur-x; j--){
                    count[j]++;
                }
                cur -=x;
            }else{
                for(int j = cur; j < cur+x; j++){
                    count[j]++;
                }
                cur += x;
            }
        }

        int answer = 0;
        for(int i = 0; i < 2001; i++){
            if(count[i] >= 2) answer++;
        }

        System.out.print(answer);
    }
}