import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class UnitArray {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int neg1 = 0;
            while (st.hasMoreTokens()) {
                if (Integer.parseInt(st.nextToken()) == -1) {
                    ++neg1;
                }
            }
            int pos1 = n - neg1;
            int diff = neg1 - pos1;
            int sum = diff <= 0 ? 0 : (diff + 1) / 2;
            int prod = (neg1 - sum) % 2;
            sb.append(prod + sum).append("\n");
        }
        System.out.println(sb);
    }
}
