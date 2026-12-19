import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        Map<String,Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());

            String fruit = st.nextToken();
            int count = Integer.parseInt(st.nextToken());

            map.put(fruit,map.getOrDefault(fruit,0) + count);
        }

        boolean hasFive = map.containsValue(5);

        bw.write(hasFive ? "YES" : "NO");

        br.close();
        bw.flush();
        bw.close();
    }
}