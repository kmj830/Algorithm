import java.io.*;
import java.util.*;
public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    Set<String> set = new HashSet<>();
    for(int i=0;i<n;i++){
      set.add(br.readLine());
    }
    String[] list = set.toArray(new String[0]);
    Arrays.sort(list, (a,b) -> {
      if(a.length() == b.length()){
        return a.compareTo(b);
      }
      return Integer.compare(a.length(), b.length());
    });
    for(String s : list){
      System.out.println(s);
    }
	}
}
