
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());
        StringTokenizer  st = new StringTokenizer(br.readLine());

        int[] arr = new int[n];

        for(int i=0; i<n; i++){
           
            int num= Integer.parseInt(st.nextToken());
            arr[i] = num; 
        }
        
        int count  = 0;
        
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                for(int k=j+1; k<n; k++){
                    if(arr[i]<=arr[j]&& arr[j]<= arr[k]) {
                        count++;
                    }
                }
            }
        }





        System.out.println(count);



    }

}
