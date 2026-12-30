import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] names = new String[n];
        int[] korean = new int[n];
        int[] english = new int[n];
        int[] math = new int[n];
        for (int i = 0; i < n; i++) {
            names[i] = sc.next();
            korean[i] = sc.nextInt();
            english[i] = sc.nextInt();
            math[i] = sc.nextInt();
        }
        // Please write your code here.
        Integer[] idx = new Integer[n];
        for(int i = 0; i < n; i++){
            idx[i] = i;
        }

        Arrays.sort(idx,(a,b)->{
            if(korean[a] != korean[b]){
                return korean[b]-korean[a];
            }else if(korean[a] == korean[b] && english[a] != english[b]){
                return english[b] - english[a];
            }else{
                return math[b] - math[a];
            }
        });

        for(int id: idx){
            System.out.println(names[id]+" "+korean[id]+" "+english[id]+" "+math[id]);
        }
    }
}