import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] arr = new int[n + 1][n + 1];

        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < m; i++) {

            st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            // 현재 위치 색칠
            arr[x][y] = 1;

            int count = 0;

            // 상하좌우 탐색
            for (int j = 0; j < 4; j++) {

                int nx = x + dx[j];
                int ny = y + dy[j];

                // 격자 범위 검사
                if (nx < 1 || nx > n || ny < 1 || ny > n) {
                    continue;
                }

                // 색칠된 칸인지 확인
                if (arr[nx][ny] == 1) {
                    count++;
                }
            }

            if (count == 3) {
                sb.append(1).append("\n");
            } else {
                sb.append(0).append("\n");
            }
        }

        System.out.print(sb);
    }
}