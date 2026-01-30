import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Desorting {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            reader.readLine();
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int prev = Integer.parseInt(st.nextToken()), minDiff = Integer.MAX_VALUE;
            boolean unsorted = false;
            while (st.hasMoreTokens()) {
                int current = Integer.parseInt(st.nextToken());
                if (prev > current) {
                    unsorted = true;
                    break;
                }
                minDiff = Math.min(minDiff, current - prev);
                prev=current;
            }
            if (unsorted) {
                sb.append("0\n");
            }else{
                sb.append((minDiff/2)+1).append("\n");
            }
        }System.out.println(sb);
    }
}
