
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int n = Integer.parseInt(br.readLine());

        int count = 0;

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (!isCarry(arr[i], arr[j], arr[k])) {
                        maxSum = Math.max(maxSum, arr[i] + arr[j] + arr[k]);
                    }
                }
            }
        }


        System.out.println(maxSum);


    }

    public static boolean isCarry(int a, int b, int c) {

        while (a > 0 || b > 0 || c > 0) {

            int sum = (a % 10) + (b % 10) + (c % 10);

            if (sum >= 10) {
                return true;
            }

            a /= 10;
            b /= 10;
            c /= 10;
        }

        return false;
    }

}
