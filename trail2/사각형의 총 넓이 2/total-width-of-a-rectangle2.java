import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean[][] checked = new boolean[201][201];
        int[] x1 = new int[n];
        int[] y1 = new int[n];
        int[] x2 = new int[n];
        int[] y2 = new int[n];
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            y1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
            y2[i] = sc.nextInt();

            for(int j = x1[i]; j < x2[i]; j++){
                for(int k = y1[i]; k < y2[i]; k++){
                    checked[j+100][k+100] = true;
                }
            }
        }
        // Please write your code here.

        int answer =0 ;

        for(int i = 0; i < 201; i++){
            for(int j = 0; j < 201; j++){
                if(checked[i][j]) answer++;
            }
        }

        System.out.print(answer);
    }
}