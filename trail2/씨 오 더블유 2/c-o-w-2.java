
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int n = Integer.parseInt(br.readLine());

        String s = br.readLine();

        char[] chars = s.toCharArray();

        int count = 0;

        for(int i = 0; i < n; i++){
           for(int j=i+1; j<n; j++){
               for(int k=j+1; k<n; k++){
                   if(chars[i] =='C' && chars[j]=='O' && chars[k]=='W'){
                       count++;
                   }
               }
           }
        }

        System.out.println(count);


    }

}
