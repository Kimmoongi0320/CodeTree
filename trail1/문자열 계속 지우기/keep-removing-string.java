import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        String target = br.readLine();

        while(str.contains(target)){
            for(int i = 0; i < str.length(); i++){
                boolean same = true;
                for(int j = 0; j < target.length(); j++){
                    if(str.charAt(i+j) != target.charAt(j)){
                        same = false;
                        break;
                    }
                }

                if(same){
                    str = str.substring(0,i) + str.substring(i+target.length());
                    break;
                }
            }
        }
        System.out.print(str);
    }
}