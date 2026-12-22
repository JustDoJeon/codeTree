
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int n = Integer.parseInt(br.readLine());

        int[] x = new int[n];
        int[] y = new int[n];

        for(int i=0; i<n; i++){
            st = new StringTokenizer(br.readLine());
            x[i] = Integer.parseInt(st.nextToken());
            y[i] = Integer.parseInt(st.nextToken());
        }

        int minLength = Integer.MAX_VALUE;

       for(int skip = 1; skip <n-1; skip++){
           int distance =0;
           int prev = 0;

           //전체 순회
           for(int i=1; i<n ; i++ ){
               if(i == skip) {
                   continue;
               }

               int nx = Math.abs(x[i] - x[prev]);
               int ny = Math.abs(y[i] - y[prev]);
               distance += nx + ny;

               prev = i;
           }
           minLength = Math.min(minLength, distance);
       }

        System.out.println(minLength);



    }

}
