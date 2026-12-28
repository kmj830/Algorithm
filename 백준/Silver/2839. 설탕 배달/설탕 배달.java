import java.io.*;
import java.util.*;

public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    int five, three;
    int result = -1;
    for(int i=n/5;i>=0;i--){
      if ((n-i*5)%3==0){
        result = i + (n-i*5)/3;
        break;
      }
    }
    System.out.println(result);
	}
}
