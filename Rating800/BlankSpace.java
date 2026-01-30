import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BlankSpace {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            reader.readLine();
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int length = 0, ans = 0;
            while (st.hasMoreTokens()) {
                if (Integer.parseInt(st.nextToken()) == 0) {
                    ++length;
                } else {
                    length = 0;
                }
                ans = Math.max(ans, length);
            }
            sb.append(ans+"\n");
        }
        System.out.println(sb);
    }
}
