import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int n = Integer.parseInt(br.readLine());
      Set<Integer> card = new HashSet<>();
      StringTokenizer st = new StringTokenizer(br.readLine());
      for(int i=0;i<n;i++){
        card.add(Integer.parseInt(st.nextToken()));
      }
      int m = Integer.parseInt(br.readLine());
      st = new StringTokenizer(br.readLine());
      StringBuilder sb = new StringBuilder();
      for(int i=0;i<m;i++){
        if(card.add(Integer.parseInt(st.nextToken()))){
          sb.append("0 ");
        }else{
          sb.append("1 ");
        }
      }
      System.out.print(sb);
    }
}