import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class OneAndTwo {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            Integer.parseInt(reader.readLine());
            StringTokenizer st = new StringTokenizer(reader.readLine());
            HashMap<Integer, Integer> map = new HashMap<>();
            int total = 0, iterator = 1;
            map.put(0, 1);
            while (st.hasMoreTokens()) {
                if (Integer.parseInt(st.nextToken()) == 2) {
                    ++total;
                    map.put(total, iterator);

                }++iterator;
            }
            if(total%2==1||total==0){
                sb.append(-1).append("\n");
            }else{
                sb.append(map.get(total/2)).append("\n");
            }
        }
        System.out.println(sb);
    }
}
