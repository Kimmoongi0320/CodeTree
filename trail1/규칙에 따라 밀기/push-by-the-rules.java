import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        String commands = br.readLine();

        for(int i = 0; i < commands.length(); i++){
            char cmd = commands.charAt(i);

            if(cmd == 'L'){
                str = str.substring(1) + str.substring(0,1);
            }else{
                str = str.substring(str.length()-1) + str.substring(0,str.length()-1);
            }
        }

        System.out.print(str);
    }
}