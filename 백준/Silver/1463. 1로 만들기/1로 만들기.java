import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        // 정수 X 입력
        int x = Integer.parseInt(br.readLine());

        // dp[i]: 정수 i를 1로 만드는 최소 연산 횟수
        int[] dp = new int[x + 1];

        // 작은 수부터 최소 연산 횟수를 순차적으로 계산 (Bottom-up)
        for (int i = 2; i <= x; i++) {

            // 1을 빼는 연산은 항상 가능하므로 기본값으로 설정
            dp[i] = dp[i - 1] + 1;

            // 2로 나누어 떨어지면 기존 연산 횟수와 비교
            if (i % 2 == 0) {
                dp[i] = Math.min(dp[i], dp[i / 2] + 1);
            }

            // 3으로 나누어 떨어지면 기존 연산 횟수와 비교
            if (i % 3 == 0) {
                dp[i] = Math.min(dp[i], dp[i / 3] + 1);
            }
        }

        // X를 1로 만드는 최소 연산 횟수 출력
        bw.write(String.valueOf(dp[x]));

        br.close();
        bw.flush();
        bw.close();
    }
}