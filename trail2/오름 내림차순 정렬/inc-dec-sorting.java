import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Please write your code here.
        Arrays.sort(arr);
        StringBuilder sb = new StringBuilder();
        for(int num: arr){
            sb.append(num).append(" ");
        }
        sb.append("\n");

        Integer[] arr2 = Arrays.stream(arr).boxed().toArray(Integer[]:: new);
        Arrays.sort(arr2,Collections.reverseOrder());

        for(int num: arr2){
            sb.append(num).append(" ");
        }

        System.out.print(sb.toString());
    }
}