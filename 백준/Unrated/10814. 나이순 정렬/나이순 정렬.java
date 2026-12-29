import java.io.*;
import java.util.*;
public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    
    Node[] arr= new Node[n];
    for(int i=0;i<n;i++){
      StringTokenizer st = new StringTokenizer(br.readLine());
      arr[i]=new Node(i,Integer.parseInt(st.nextToken()), st.nextToken());
    }

    Arrays.sort(arr);
    StringBuilder sb = new StringBuilder();
    for( Node i : arr){
      sb.append(i);
    }
    System.out.print(sb);
	}
  static class Node implements Comparable<Node>{
    int id;
    int age;
    String name;
    Node(int id, int age, String name){
      this.id = id;
      this.age = age;
      this.name = name;
    }

    @Override
    public String toString(){
      return age + " " + name+"\n";
    }
    
    @Override
    public int compareTo(Node o){
      if (this.age != o.age) return Integer.compare(this.age, o.age);
      return Integer.compare(this.id, o.id);
    }
  }
}
