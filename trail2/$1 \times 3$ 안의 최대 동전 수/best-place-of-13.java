import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][n];

        // 격자 정보 입력
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int j = 0; j < n; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int max = 0;

        // 완전탐색
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 2; j++) {

                int sum = arr[i][j]
                        + arr[i][j + 1]
                        + arr[i][j + 2];

                max = Math.max(max, sum);
            }
        }

        System.out.println(max);
    }
}