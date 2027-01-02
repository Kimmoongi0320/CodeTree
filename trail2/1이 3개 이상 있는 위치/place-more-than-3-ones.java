import java.util.Scanner;
public class Main {
    static int n;
    static int[][] moves = {{-1,0},{1,0},{0,-1},{0,1}};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        // Please write your code here.
        int answer = 0;

        for(int i= 0 ; i < n; i++){
            for(int j = 0; j < n; j++){
                int count = 0;
                for(int[] move: moves){
                    int x = i + move[0];
                    int y = j + move[1];

                    if(inRange(x,y) && arr[x][y] == 1) count++;
                }

                if(count >= 3) answer++;
            }
        }

        System.out.print(answer);
    }
    static boolean inRange(int x, int y){
        if(x < 0 || y < 0 || x >= n || y>=n) return false;
        return true;
    }
}