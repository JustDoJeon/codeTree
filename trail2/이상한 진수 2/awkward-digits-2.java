

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        int answer = calculateBinary(s);

        for(int i=0;  i<s.length(); i++){

            StringBuilder sb = new StringBuilder(s);

            if(s.charAt(i) == '1'){
                sb.setCharAt(i,'0');
            }else if(s.charAt(i) == '0'){
                sb.setCharAt(i,'1');
            }

            answer = Math.max(answer, calculateBinary(sb.toString()));

        }

        System.out.println(answer);

    }


    public static int calculateBinary(String numStr) {

        int answer = 0;

        int len = numStr.length();

        for (int i = 0; i < numStr.length(); i++) {
            int targetNumber = numStr.charAt(len - i - 1) - '0';
            int calculatedNumber = targetNumber * (int) Math.pow(2, i);
            answer += calculatedNumber;
        }

        return answer;
    }

}
