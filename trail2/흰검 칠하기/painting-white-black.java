import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        char[] dir = new char[n];

        char[] colors = new char[200001];
        int cur = 100000;
        int[] white = new int[200001];
        int[] black = new int[200001];

        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            dir[i] = sc.next().charAt(0);
            if(dir[i] == 'L'){
                for(int j = cur; j > cur-x[i]; j--){
                    colors[j] = 'w';
                    white[j]++;
                }
                cur -=(x[i]-1);
            }else{
                for(int j = cur; j < cur+x[i]; j++){
                    colors[j] = 'b';
                    black[j]++;
                }
                cur+=(x[i]-1);
            }
        }

        int blackCount = 0;
        int whiteCount = 0;
        int grayCount = 0;

        for(int i= 0; i < 200001; i++){
            if(black[i] >= 2 && white[i] >= 2){
                grayCount++;
            }else if(colors[i] == 'b'){
                blackCount++;
            }else if(colors[i] == 'w'){
                whiteCount++;
            }
        }

        System.out.printf("%d %d %d",whiteCount,blackCount,grayCount);

        // Please write your code here.
    }
}