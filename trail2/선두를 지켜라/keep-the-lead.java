import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] A = new int[n][2];
        for (int i = 0; i < n; i++) {
            A[i][0] = sc.nextInt();
            A[i][1] = sc.nextInt();
        }
        int[][] B = new int[m][2];
        for (int i = 0; i < m; i++) {
            B[i][0] = sc.nextInt();
            B[i][1] = sc.nextInt();
        }
        // Please write your code here.
        int[] Apos = new int[1000001];
        int time = 1;
        int cur = 0;
        for(int i = 0; i < n; i++){
            int v = A[i][0];
            int t = A[i][1];

            for(int j = 0; j < t; j++){
                cur += v;
                Apos[time++] = cur;
            }
        }

        int[] Bpos = new int[1000001];
        time = 1;
        cur = 0;
        for(int i = 0; i < m; i++){
            int v = B[i][0];
            int t = B[i][1];

            for(int j = 0; j < t; j++){
                cur += v;
                Bpos[time++] = cur;
            }
        }

        int answer = 0;
        char winner = ' ';


        for(int i = 1; i < 1000001; i++){
            if(Apos[i] > Bpos[i]){
                if(winner != 'a'){
                    answer++;
                    winner = 'a';
                }
            }else if(Apos[i] < Bpos[i]){
                if(winner != 'b'){
                    answer++;
                    winner = 'b';
                }
            }
        }

        System.out.print(answer-1);
        
    }
}