import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DoremysPaint3 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int number = Integer.parseInt(st.nextToken()), num1 = number;
            int num2 = -1, freq1 = 1, freq2 = 0;
            boolean no = false;
            while (st.hasMoreTokens()) {
                number = Integer.parseInt(st.nextToken());
                if (number == num1) {
                    ++freq1;
                } else if ((number != num1 && num2 == -1) || number == num2) {
                    num2 = number;
                    ++freq2;
                } else {
                    no = true;
                    break;
                }
            }
            if (no) {
                sb.append("No").append("\n");
            } else if (num2 == -1) {
                sb.append("Yes").append("\n");
            } else {
                sb.append(freq1 == freq2 || Math.abs(freq1-freq2)==1 ? "Yes\n" : "No\n");
            }

        }
        System.out.println(sb);
    }
}


