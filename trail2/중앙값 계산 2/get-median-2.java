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
        List<Integer> nums = new ArrayList<>();

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            nums.add(arr[i]);

            if(i % 2 == 0){
                nums.sort(null);
                sb.append(nums.get(i/2)).append(" ");
            }
        }

        System.out.print(sb.toString());
    }
}