import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int t = Integer.parseInt(br.readLine());
        
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            Deque<int[]> queue = new ArrayDeque<>();
            st = new StringTokenizer(br.readLine());

            for(int i = 0; i < n; i++) {
                queue.offer(new int[]{i, Integer.parseInt(st.nextToken())});
            }

            int count = 0;

            while(!queue.isEmpty()) {
                int[] current = queue.poll();
                boolean hasHigher=  false;

                for(int[] document: queue) {
                    if(document[1] > current[1]) {
                        hasHigher = true;
                        break;
                    }
                }
                if(hasHigher) {
                    queue.offer(current);
                }else {
                    count++;
                    if(current[0] == m){
                        bw.write(count + "\n");
                        break;
                    }
                }
            }
        }

        br.close();
        bw.flush();
        bw.close();
    }
}