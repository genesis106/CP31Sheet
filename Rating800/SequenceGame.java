import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SequenceGame {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int prev = Integer.parseInt(st.nextToken());
            StringBuilder element = new StringBuilder();
            element.append(prev + " ");
            int elements = 1;
            while (st.hasMoreTokens()) {
                int current = Integer.parseInt(st.nextToken());
                if (prev < current || prev == current) {
                    element.append(current + " ");
                    ++elements;
                } else {
                    int e = current - 1;
                    element.append((e != 0 ? e : 1) + " " + current + " ");
                    elements += 2;
                }
                prev = current;
            }
            sb.append(elements).append("\n").append(element).append("\n");
        }
        System.out.println(sb);
    }
}
