import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class EverybodyLikesGoodArrays {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            int prev = Integer.parseInt(st.nextToken());
            int multiplier = 0;
            while (st.hasMoreTokens()) {
                int next=Integer.parseInt(st.nextToken());
                if((prev % 2) == (next % 2)){
                    ++multiplier;
                }else{
                    prev=next;
                }
            }
            sb.append(multiplier).append("\n");
        }
        System.out.println(sb);
    }
}
