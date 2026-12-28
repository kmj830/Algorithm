import java.io.*;
import java.util.*;

public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    int tmp=0;
    int num=665;
    while(tmp<n){
        num+=1;
        int numTemp=num;
        while(numTemp>=666){
          if(numTemp%1000==666){tmp+=1;break;}
          numTemp/=10;
        }
    }
    System.out.println(num);
	}
}
