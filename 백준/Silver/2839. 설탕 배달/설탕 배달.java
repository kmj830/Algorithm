import java.io.*;
import java.util.*;

public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    int five, three;
    int result = -1;
    five=n/5;
    for(int i=five;i>=0;i--){
      int r = n-i*5;
      if (r%3==0){
        three=r/3;
        result = i + three;
        break;
      }
    }
    System.out.println(result);
	}
}
