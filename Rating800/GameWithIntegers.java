import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GameWithIntegers {
    public static void main(String[] args) throws IOException{
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        int t=Integer.parseInt(reader.readLine());
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<t;i++){
            int num=Integer.parseInt(reader.readLine());
            sb.append(num%3==0?"Second":"First").append("\n");
        }
        System.out.println(sb);
    }
}
