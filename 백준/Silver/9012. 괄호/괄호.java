import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        for(int i = 0; i < n; i++){
            Deque<Character> stack = new ArrayDeque<>();
            String input = br.readLine();

            boolean flag = false;

            for(char c : input.toCharArray()){
                if(c == '('){
                    stack.push(c);
                }else if(c == ')'){
                    if(stack.isEmpty()){
                        flag = true;
                        break;
                    }
                    stack.pop();
                }
            }
            bw.write(flag || !stack.isEmpty()? "NO\n" : "YES\n");
        }

        br.close();
        bw.flush();
        bw.close();
    }
}