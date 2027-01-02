import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        int[] A = new int[2000001];
        int[] B = new int[2000001];

        int time = 1;
        int cur = 0;
        
        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            char d = sc.next().charAt(0);
            // Please write your code here.
            if(d == 'L'){
                for(int j = 1; j < t+1; j++){
                    A[time++] = cur-j;
                }

                cur -= t;
            }else{
                for(int j = 1; j < t+1; j++){
                    A[time++] = cur+j;
                }

                cur += t;
            }
        }
        int aTime = time-1;
        
        time = 1;
        cur = 0;
        for (int i = 0; i < m; i++) {
            int t = sc.nextInt();
            char d = sc.next().charAt(0);
            // Please write your code here.
            if(d == 'L'){
                for(int j = 1; j < t+1; j++){
                    B[time++] = cur-j;
                }

                cur -= t;
            }else{
                for(int j = 1; j < t+1; j++){
                    B[time++] = cur+j;
                }

                cur += t;
            }
        }
        int bTime = time-1;
        
        // Please write your code here.
        int answer = 0;
        int lastTime = Math.max(aTime,bTime);
        for(int i = aTime+1; i <=lastTime; i++){
            A[i] = A[i-1];
        }

        for(int i = bTime+1; i <= lastTime; i++){
            B[i] = B[i-1];
        }

        for(int i = 1; i <= lastTime; i++){
            if(A[i] == B[i] && A[i-1] != B[i-1]) answer++;
        }

        System.out.print(answer);



    }
}