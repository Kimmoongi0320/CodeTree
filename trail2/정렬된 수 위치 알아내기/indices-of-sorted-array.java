import java.util.*;

public class Main {
    static class Number{
        int num;
        int idx;

        public Number(int num, int idx){
            this.num = num;
            this.idx = idx;
        }


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        Number[] indexes = new Number[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            indexes[i] = new Number(arr[i],i+1);
        }
        // Please write your code here.
        Arrays.sort(indexes,(a,b)->{
            if(a.num != b.num){
                return a.num-b.num;
            }else{
                return a.idx- b.idx;
            }
        });

        int[] answer= new int[n];
        StringBuilder sb= new StringBuilder();
        for(int i = 0; i < n; i++){
            Number num = indexes[i];
            answer[num.idx-1] = i+1;
        }

        for(int i = 0; i < n; i++){
            sb.append(answer[i]).append(" ");
        }

        System.out.print(sb.toString());
        
    }
}