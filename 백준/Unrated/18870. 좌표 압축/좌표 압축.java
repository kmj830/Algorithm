import java.util.*;
import java.io.*;

public class Main{
  public static void main(String[] args) throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();
    int n = Integer.parseInt(br.readLine());
    StringTokenizer st = new StringTokenizer(br.readLine());
    int[] arr = new int[n];
    for(int i=0;i<n;i++){
      arr[i]=Integer.parseInt(st.nextToken());
    }
    Set<Integer> set = new HashSet<>();
    for(int i=0;i<n;i++){
      set.add(arr[i]);
    }
    int[] uniqueArr = set.stream().mapToInt(Integer::intValue).toArray();
    Arrays.sort(uniqueArr);

    for(int i=0;i<n;i++){
      sb.append(Arrays.binarySearch(uniqueArr, arr[i])).append(" ");
    }
    System.out.print(sb);
  }
}