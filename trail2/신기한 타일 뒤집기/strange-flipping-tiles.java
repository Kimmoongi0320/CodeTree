import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] reverse = new int[200001]; // 0: G, 1 : W ,2: B
        int cur = 100000;
        for (int j = 0; j < n; j++) {
            int x = sc.nextInt();
            char d = sc.next().charAt(0);

            if(d == 'L'){
                for(int i = cur; i > cur-x; i--){
                    reverse[i] = 1;
                }

                cur = cur-x+1;
            }else{
                for(int i = cur; i < cur+x; i++){
                    reverse[i] = 2;
                }

                cur = cur+x-1;
            }
        }
        // Please write your code here.
        int white = 0;
        int black = 0;
        int gray = 0;

        for(int i= 0; i < 200001; i++){
            if(reverse[i] == 1) white++;
            else if(reverse[i] == 2) black++;
            else gray++;
        }

        System.out.printf("%d %d",white,black);
    }
}