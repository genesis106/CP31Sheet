// package CP31.Rating800;

import java.io.*;
import java.util.StringTokenizer;

public class HalloumiBoxes {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
            StringTokenizer array = new StringTokenizer(reader.readLine());

            if (k > 1 || n == 1) {
                sb.append("YES\n");
            } else {
                boolean sorted = true;
                int prev = Integer.parseInt(array.nextToken());
                while (array.hasMoreTokens()) {
                    int next = Integer.parseInt(array.nextToken());
                    if (prev > next) {
                        sorted = false;
                        break;
                    }
                    prev = next;
                }
                sb.append(sorted ? "YES\n" : "NO\n");

            }
        }
        System.out.println(sb);
    }
}
