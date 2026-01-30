import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TargetPractice {
    private static int value(int v1, int v2) {
        if (v1 == 1 || v2 == 1 || v1 == 10 || v2 == 10) {
            return 1;
        }
        if (v1 == 2 || v2 == 2 || v1 == 9 || v2 == 9) {
            return 2;
        }
        if (v1 == 3 || v2 == 3 || v1 == 8 || v2 == 8) {
            return 3;
        }
        if (v1 == 4 || v2 == 4 || v1 == 7 || v2 == 7) {
            return 4;
        }
        return 5;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < t; i++) {
            int ans = 0;
            for (int row = 1; row < 11; row++) {
                String record = reader.readLine();
                for (int col = 1; col < 11; col++) {
                    if (record.charAt(col - 1) == 'X') {
                        ans += value(row, col);
                    }
                }
            }
            sb.append(ans).append("\n");
        }
        System.out.println(sb);
    }
}
