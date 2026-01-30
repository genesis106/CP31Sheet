import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DontTrytoCount {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer nm = new StringTokenizer(reader.readLine());
            int n = Integer.parseInt(nm.nextToken()), m = Integer.parseInt(nm.nextToken());
            String x = reader.readLine();
            String s = reader.readLine();
            if (n >= m) {
                if (x.contains(s)) {
                    sb.append(0 + "\n");
                    continue;
                }
                if ((x + x).contains(s)) {
                    sb.append(1 + "\n");
                } else {
                    sb.append(-1 + "\n");
                }
                continue;
            }
            StringBuilder temp = new StringBuilder(x);
            int added = 0;
            while (n < m) {
                temp.append(temp);
                n *= 2;
                ++added;
            }
            x = temp.toString();
            if (x.contains(s)) {
                sb.append(added + "\n");
            } else if ((x + x).contains(s)) {
                sb.append(++added + "\n");
            } else {
                sb.append(-1 + "\n");
            }
        }
        System.out.println(sb);
    }
}
