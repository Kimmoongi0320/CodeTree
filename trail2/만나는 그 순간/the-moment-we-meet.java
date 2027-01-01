import java.util.Scanner;

public class Main {
    public static char[] d = new char[1000];
    public static int[] t = new int[1000];
    public static char[] d2 = new char[1000];
    public static int[] t2 = new int[1000];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            d[i] = sc.next().charAt(0);
            t[i] = sc.nextInt();
        }

        for (int i = 0; i < m; i++) {
            d2[i] = sc.next().charAt(0);
            t2[i] = sc.nextInt();
        }

        // Please write your code here.
        int[] A = new int[1000001];
int[] B = new int[1000001];

int cur = 0;
int time = 1;
for(int i = 0; i < n; i++){
    for(int j = 0; j < t[i]; j++){
        if(d[i] == 'L') cur--;
        else cur++;
        A[time] = cur;
        time++;
    }
}

cur = 0;
int time2 = 1;
for(int i = 0; i < m; i++){
    for(int j = 0; j < t2[i]; j++){
        if(d2[i] == 'L') cur--;
        else cur++;
        B[time2] = cur;
        time2++;
    }
}

int answer = -1;
for(int i = 1; i < time; i++){
    if(A[i] == B[i]){
        answer = i;
        break;
    }
}

System.out.print(answer);
    }
}