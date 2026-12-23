import java.io.*;
import java.util.StringTokenizer;

public class Main {

    private static final int PAPER_SIZE = 100;
    private static final int COLOR_PAPER_SIZE = 10;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int count = 0;
        int n = Integer.parseInt(br.readLine());

        boolean[][] paper = new boolean[PAPER_SIZE][PAPER_SIZE];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            for(int j = x; j < x + COLOR_PAPER_SIZE; j++){
                for(int k = y; k < y + COLOR_PAPER_SIZE; k++){
                    if(!paper[j][k]){
                        paper[j][k] = true;
                        count++;
                    }
                }
            }
        }
        
        bw.write(count + "\n");

        br.close();
        bw.flush();
        bw.close();
    }
}