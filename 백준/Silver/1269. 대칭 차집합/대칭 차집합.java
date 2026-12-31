import java.util.*;
import java.io.*;

public class Main{
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());
    Set<Integer> nSet = new HashSet<>();
    Set<Integer> mSet = new HashSet<>();
    st=new StringTokenizer(br.readLine());
    for(int i=0;i<n;i++){
      nSet.add(Integer.parseInt(st.nextToken()));
    }
    st=new StringTokenizer(br.readLine());
    for(int i=0;i<m;i++){
      mSet.add(Integer.parseInt(st.nextToken()));
    }
    Set<Integer> tmpSet = new HashSet<>(nSet);
    tmpSet.addAll(mSet);
    nSet.retainAll(mSet);
    tmpSet.removeAll(nSet);
    System.out.print(tmpSet.size());
  }
}