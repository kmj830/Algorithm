import java.util.*;
import java.io.*;

public class Main{
  public static void main(String[] args) throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();
    int n = Integer.parseInt(br.readLine());
    StringTokenizer st = new StringTokenizer(br.readLine());
    int[][] arr = new int[n][2];
    for(int i=0;i<n;i++){
      arr[i][0]=Integer.parseInt(st.nextToken());
      arr[i][1]=i;
    }
    Set<Integer> set = new LinkedHashSet<>();
    for(int i=0;i<n;i++){
      set.add(arr[i][0]);
    }
    int[] uniqueArr = set.stream().mapToInt(Integer::intValue).toArray();
    Arrays.sort(uniqueArr);

    for(int i=0;i<n;i++){
      arr[i][1] = Arrays.binarySearch(uniqueArr, arr[i][0]);
      sb.append(arr[i][1]).append(" ");
    }
    System.out.print(sb);
  }
}