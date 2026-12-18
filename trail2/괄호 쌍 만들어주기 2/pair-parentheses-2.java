import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();

        int n = str.length();
        int answer = 0;

        for (int i = 0; i < n - 1; i++) {

            // 여는 괄호 두 개 찾기
            if (str.charAt(i) == '(' &&
                str.charAt(i + 1) == '(') {

                // 그 뒤에 있는 닫는 괄호 두 개 찾기
                for (int j = i + 2; j < n - 1; j++) {

                    if (str.charAt(j) == ')' &&
                        str.charAt(j + 1) == ')') {

                        answer++;
                    }
                }
            }
        }

        System.out.println(answer);
    }
}