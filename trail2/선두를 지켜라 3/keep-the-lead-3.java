import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] a = new int[n][2];
        int[][] b = new int[m][2];
        for (int i = 0; i < n; i++) {
            a[i][0] = sc.nextInt();
            a[i][1] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            b[i][0] = sc.nextInt();
            b[i][1] = sc.nextInt();
        }
        // Please write your code here.
        int[] A = new int[1000001];
        int[] B = new int[1000001];

        int time = 1;
        int pos = 0;
        for(int[] cur:a){
            int v = cur[0];
            int t = cur[1];

            for(int j = 0; j < t; j++){
                pos += v;
                A[time++] = pos;
            }
        }

        int endTime = time;

        time = 1;
        pos = 0;
        for(int[] cur:b){
            int v = cur[0];
            int t = cur[1];

            for(int j = 0; j < t; j++){
                pos += v;
                B[time++] = pos;
            }
        }

        int answer = 0;
        String prize = "";

        for(int i = 1; i < endTime; i++){
            int aPos = A[i];
            int bPos = B[i];

            String newPrize = "";

            if(aPos == bPos) newPrize="AB";
            else if(aPos > bPos) newPrize="A";
            else newPrize="B";

            if(!prize.equals(newPrize)){
                prize = newPrize;
                answer++;
            }
        }

        System.out.print(answer);
    }
}