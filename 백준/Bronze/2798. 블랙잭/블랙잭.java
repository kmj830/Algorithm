import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        int[] cards=new int[n];
        st=new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            cards[i]=Integer.parseInt(st.nextToken());
        }
        int result=0;
        int now;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i==j) continue;
                for (int k = 0; k < n; k++) {
                    if (i==k || j==k) continue;
                    now = cards[i]+cards[j]+cards[k];
                    if (now<=m && now>result) result=now;
                }
            }
        }
        System.out.println(result);
    }
}