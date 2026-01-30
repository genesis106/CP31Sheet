import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class LineTrip {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuffer sb = new StringBuffer();
        int t = Integer.parseInt(reader.readLine());
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int n = Integer.parseInt(st.nextToken()), x = Integer.parseInt(st.nextToken());
            StringTokenizer array = new StringTokenizer(reader.readLine());
            int prev = Integer.parseInt(array.nextToken());
                        int maxDist = prev;

            while (array.hasMoreTokens()) {
                int next = Integer.parseInt(array.nextToken());
                maxDist = Math.max(maxDist, next - prev);
                prev = next;
            }
            maxDist = Math.max(maxDist, 2 * (x - prev));

            sb.append(maxDist).append("\n");
        }
        System.out.println(sb);
    }

}
