import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                int sum = 0;

                // 구간 합 구하기
                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                }

                // 평균 구하기
                double avg = (double) sum / (j - i + 1);

                // 평균값이 구간 내부에 존재하는지 확인
                for (int k = i; k <= j; k++) {
                    if (arr[k] == avg) {
                        count++;
                        break;
                    }
                }
            }
        }

        System.out.println(count);
    }
}