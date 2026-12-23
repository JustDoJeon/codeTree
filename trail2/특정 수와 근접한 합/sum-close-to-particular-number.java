

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int min = Integer.MAX_VALUE;

        int sumArr = Arrays.stream(arr).sum();

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                //5 7 9 1 13 8
                int T = sumArr - (arr[i] + arr[j]);
                int ans = Math.abs(T - S) ;
                min = Math.min(ans, min);
            }
        }

        System.out.println(min);




    }

}
