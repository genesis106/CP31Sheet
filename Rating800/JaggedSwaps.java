import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class JaggedSwaps {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int smallest = Integer.parseInt(st.nextToken()), first = smallest;
            while (st.hasMoreTokens()) {
                smallest = Math.min(smallest, Integer.parseInt(st.nextToken()));
            }
            sb.append(smallest == first ? "Yes" : "No").append("\n");
        }
        System.out.println(sb);
    }
}
