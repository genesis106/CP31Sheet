import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class GrasshopperOnALine {
    public static void main(String[] args) throws IOException{
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        int t=Integer.parseInt(reader.readLine());
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<t;i++){
            StringTokenizer xk=new StringTokenizer(reader.readLine());
            int x=Integer.parseInt(xk.nextToken()),k=Integer.parseInt(xk.nextToken());
            
        }
        System.out.println(sb);
    }
}
