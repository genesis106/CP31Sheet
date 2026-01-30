import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Buttons {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer abc = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(abc.nextToken()), b = Integer.parseInt(abc.nextToken()),
                    c = Integer.parseInt(abc.nextToken());
            int k = c / 2;
            a += k + c % 2;
            b += k;
            if (a > b) {
                sb.append("First\n");
            } else {
                sb.append("Second\n");
            }
        }
        System.out.println(sb);
    }
}
