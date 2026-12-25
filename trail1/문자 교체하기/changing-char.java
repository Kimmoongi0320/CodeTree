import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception{
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        String first = st.nextToken();
        String second = st.nextToken();

        char[] arr1 = first.toCharArray();
        char[] arr2 = second.toCharArray();

        arr2[0] = arr1[0];
        arr2[1] = arr1[1];

        System.out.print(String.valueOf(arr2));
    }
}