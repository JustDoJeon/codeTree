
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String command = br.readLine();

        int count = 0;

        for(int i = 0; i < command.length(); i++) {
            char c = command.charAt(i);
            for(int j = i+1; j < command.length(); j++) {
                if(c == '(' && command.charAt(j) == ')') {
                    count++;
                }
            }

        }

        System.out.println(count);



    }

}
