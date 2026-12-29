import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        String[] name = new String[n];
        int[] height = new int[n];
        int[] weight = new int[n];

        for (int i = 0; i < n; i++) {
            name[i] = sc.next();
            height[i] = sc.nextInt();
            weight[i] = sc.nextInt();
        }

        // Please write your code here.
        Integer[] idx = new Integer[n];
        for(int i = 0; i < n; i++){
            idx[i] = i;
        }

        Arrays.sort(idx,(a,b) -> height[a]-height[b]);

        for(int i : idx){
            System.out.println(name[i]+" "+height[i]+" "+weight[i]);
        }
    }
}