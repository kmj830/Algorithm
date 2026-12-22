import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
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

        Arrays.sort(cards);
        int result=0;



        for (int i = 0; i < n; i++) {
            if (cards[i]>=m) break;
            for (int j = i+1; j < n; j++) {
                if (cards[i]+cards[j]>=m) break;
                for (int k = j+1; k < n; k++) {
                    if (cards[i]+cards[j]+cards[k]>m) break;
                    if (cards[i]+cards[j]+cards[k]==m){
                        result = m;
                        break;
                    }
                    if (cards[i]+cards[j]+cards[k]>result) result=cards[i]+cards[j]+cards[k];
                }
            }
        }
        System.out.println(result);
    }
}