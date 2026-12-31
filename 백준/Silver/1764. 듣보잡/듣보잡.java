import java.util.*;
import java.io.*;

public class Main{
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());    
    int m = Integer.parseInt(st.nextToken());    
    Set<String> set = new HashSet<>();

  for(int i=0;i<n;i++){
    set.add(br.readLine());
  }
  int count=0;
  List<String> list = new ArrayList<>();
  for(int i=0;i<m;i++){
    String name = br.readLine();
    if (set.contains(name)){
      count++;
      list.add(name);
    }
  }
  Collections.sort(list);
  StringBuilder sb = new StringBuilder();
  sb.append(count).append("\n");
  for(String i : list){
    sb.append(i).append("\n");
  }
  System.out.print(sb);
  }
}