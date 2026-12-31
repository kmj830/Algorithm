import java.util.*;
import java.io.*;

public class Main{
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());
    Set<Integer> nSet = new HashSet<>();
    st=new StringTokenizer(br.readLine());
    for(int i=0;i<n;i++){
      nSet.add(Integer.parseInt(st.nextToken()));
    }
    int intersectionCount=0;
    st=new StringTokenizer(br.readLine());
    for(int i=0;i<m;i++){
      if (nSet.contains(Integer.parseInt(st.nextToken()))){
        intersectionCount++;
      }
    }
    System.out.print(n+m-2*intersectionCount);
  }
}