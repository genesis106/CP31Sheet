import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class TwoPermutations {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int n = Integer.parseInt(st.nextToken()), a = Integer.parseInt(st.nextToken()),
                    b = Integer.parseInt(st.nextToken());
            boolean ans = false;
            if ((n == a && a==b)||(a + b < n&&n-a-b>1)) {
                ans = true;
            } 
            sb.append(ans ? "Yes" : "No").append("\n");
        }
        System.out.println(sb);
    }
}
