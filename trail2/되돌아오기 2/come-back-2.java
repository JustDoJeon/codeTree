
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    // L : -1,0 왼ㅉㄱ으로 방향전환 R: 
        
        String s = br.readLine();
        
        int[] dx = {0,1,0,-1};
        int[] dy = {1,0,-1,0};
        
        int x = 0;
        int y = 0;
        int dir = 0;
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == 'L'){
                dir = (dir+3) % 4 ;
            }else if(c == 'R'){
                dir = (dir+1) % 4 ;
            }else if(c == 'F'){
                x+= dx[dir];
                y+= dy[dir];
            }
            
            if(x==0 && y==0){
                System.out.println(i+1);
                return;
            }
        }

        System.out.println(-1);
    }

}
