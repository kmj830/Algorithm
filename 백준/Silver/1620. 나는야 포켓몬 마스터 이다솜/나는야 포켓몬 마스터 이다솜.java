import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      int n = Integer.parseInt(st.nextToken());
      int m = Integer.parseInt(st.nextToken());
      Map<String, String> keyToVal = new HashMap<>();
      Map<String, String> valToKey = new HashMap<>();
      for(int i=1;i<=n;i++){
        String name = br.readLine();
        String num = Integer.toString(i);
        keyToVal.put(num,name);
        valToKey.put(name,num);
      }
      StringBuilder sb = new StringBuilder();
      for(int i=0;i<m;i++){
        String q = br.readLine();
        if (keyToVal.containsKey(q)){
          sb.append(keyToVal.get(q));
        }else{
          sb.append(valToKey.get(q));
        }
        sb.append("\n");
      }
      System.out.print(sb);
    }
}