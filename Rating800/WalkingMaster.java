import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class WalkingMaster {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer abcd = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(abcd.nextToken()), b = Integer.parseInt(abcd.nextToken()),
                    c = Integer.parseInt(abcd.nextToken()), d = Integer.parseInt(abcd.nextToken());
            if (b > d) {
                sb.append(-1).append("\n");
            }else{
                int ysteps=d-b;
                int amodified=a+ysteps;
                if(amodified<c){
                    sb.append(-1).append("\n");
                }else{
                    sb.append(ysteps+amodified-c).append("\n");
                }
            }
        
        }
        System.out.println(sb);
    }
}
