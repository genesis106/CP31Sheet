import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PrependAndAppend {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(reader.readLine());
            String str = reader.readLine();
            int left = 0, right = n - 1;
            while (n > 0) {
                if ((str.charAt(left) == '0' && str.charAt(right) == '1')
                        || (str.charAt(left) == '1' && str.charAt(right) == '0')) {
                    ++left;
                    --right;
                    n -= 2;
                }else{
                    break;
                }
            }
            sb.append(n).append("\n");
        }System.out.println(sb);
    }
}
