import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class HowMuchDoesDaytonaCost {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(reader.readLine());
            boolean flag=false;
            while (st.hasMoreTokens()) {
                if (k == Integer.parseInt(st.nextToken())) {
                    sb.append("Yes\n");
                    flag=true;
                    break;
                }
            }
            if(!flag){
            sb.append("No\n");
            }
        }
        System.out.println(sb);
    }
}
