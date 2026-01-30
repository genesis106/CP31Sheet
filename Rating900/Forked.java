package CP31.Rating900;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Forked {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            long a = Long.parseLong(st.nextToken()), b = Long.parseLong(st.nextToken());
            st = new StringTokenizer(reader.readLine());
            long xk = Long.parseLong(st.nextToken()), yk = Long.parseLong(st.nextToken());
            st = new StringTokenizer(reader.readLine());
            long xq = Long.parseLong(st.nextToken()), yq = Long.parseLong(st.nextToken());
            long[][] directions = { { -a, +b }, { -a, -b }, { a, b }, { a, -b }, { -b, +a }, { -b, -a }, { b, a },
                    { b, -a } };
            HashSet<String> attackerKing = new HashSet<>();
            int result = 0;
            for (long[] d : directions) {
                long mxk = d[0] + xk, myk = d[1] + yk;
                attackerKing.add(Long.toString(mxk) + ',' + Long.toString(myk));
            }
            for (long[] d : directions) {
                long mxq = d[0] + xq, myq = d[1] + yq;
                String toSearch = Long.toString(mxq) + ',' + Long.toString(myq);
                if (attackerKing.contains(toSearch)) {
                    ++result;
                    attackerKing.remove(toSearch);
                }
            }
            sb.append(result + "\n");
        }
        System.out.println(sb);
    }
}
