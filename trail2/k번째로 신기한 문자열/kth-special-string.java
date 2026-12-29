import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        String t = sc.next();
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = sc.next();
        }
        // Please write your code here.
        List<String> answers = new ArrayList<>();
        for(String word: words){
            boolean start = true;
            for(int j = 0; j < t.length(); j++){
                if(word.charAt(j) != t.charAt(j)){
                    start = false;
                    break;
                }
            }

            if(start){
                answers.add(word);
            }
        }

        answers.sort(null);

        System.out.print(answers.get(k-1));
    }
}