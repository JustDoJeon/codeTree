import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        char[][] arr = new char[R][C];

        // 체크판 입력
        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < C; j++) {
                arr[i][j] = st.nextToken().charAt(0);
            }
        }

        int answer = 0;

        // 첫 번째 경유지 선택
        for (int i = 1; i < R - 1; i++) {
            for (int j = 1; j < C - 1; j++) {

                // 두 번째 경유지 선택
                for (int k = i + 1; k < R - 1; k++) {
                    for (int l = j + 1; l < C - 1; l++) {

                        if (arr[0][0] != arr[i][j]
                            && arr[i][j] != arr[k][l]
                            && arr[k][l] != arr[R - 1][C - 1]) {

                            answer++;
                        }
                    }
                }
            }
        }

        System.out.println(answer);
    }
}