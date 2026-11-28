
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());


        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};

        int x = 0;
        int y = 0;
        int dir = 0;

        int nx;
        int ny;


        int time = 0;


        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            char direction = st.nextToken().charAt(0);
            int num = Integer.parseInt(st.nextToken());

                if (direction == 'N') {
                    dir = 0;
                } else if (direction == 'E') {
                    dir = 1;
                } else if (direction == 'S') {
                    dir = 2;
                } else {
                    dir = 3;
                }

                for(int t=0; t<num; t++) {
                    x = x + dx[dir];
                    y = y + dy[dir];

                    time ++;
                    if(x ==0 && y == 0) {
                        System.out.println(time);
                        return;
                }

            }

        }

        System.out.println(-1);

    }
}
