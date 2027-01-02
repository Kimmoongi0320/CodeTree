import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int P = sc.nextInt();
        int T = sc.nextInt();
        int[][] shakes = new int[T][3];
        for (int i = 0; i < T; i++) {
            shakes[i][0] = sc.nextInt();
            shakes[i][1] = sc.nextInt();
            shakes[i][2] = sc.nextInt();
        }
        // Please write your code here.
        boolean[] checked = new boolean[N+1];
        int[] counts = new int[N+1];

        checked[P] = true;
        counts[P] = K;

        Arrays.sort(shakes,(a,b) -> a[0]-b[0]);

        for(int[] shake: shakes){
            int t = shake[0];
            int x = shake[1];
            int y = shake[2];

            boolean newVirus = false;
            if(checked[x] && counts[x] > 0){
                counts[x]--;
                if(!checked[y]){
                    checked[y] = true;
                    counts[y] = K;
                    newVirus = true;
                }
            }
            if(checked[y] && counts[y] > 0 && !newVirus){
                counts[y]--;
                if(!checked[x]){
                    checked[x] = true;
                    counts[x] = K;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i < N+1; i++){
            if(checked[i]){
                sb.append(1);
            }else sb.append(0);
        }

        System.out.print(sb.toString());
    }
}