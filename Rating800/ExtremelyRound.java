import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExtremelyRound {
    public static void main(String[] args) throws IOException{
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        int t=Integer.parseInt(reader.readLine());
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<t;i++){
            String n=reader.readLine();
            int len=n.length(),ans=((len-1)*9)+(n.charAt(0)-'0');
            sb.append(ans).append("\n");
        }
        System.out.println(sb);
    }
}
