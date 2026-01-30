import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CoverInWater {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        int hash = (int) '#';
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            String str = reader.readLine();
            int continuousGap = 0;
            int totalCount = 0;
            boolean gap3 = false;
            for (int j = 0; j < n; j++) {
                int ch = str.charAt(j);
                if (ch == hash) {
                    continuousGap = 0;
                } else {
                    ++totalCount;
                    ++continuousGap;
                }
                if (continuousGap == 3) {
                    break;
                }
            }
            if (continuousGap >= 3 || gap3) {
                sb.append(2).append('\n');
            } else {
                sb.append(totalCount).append('\n');
            }
        }
        System.out.println(sb);
    }
}
