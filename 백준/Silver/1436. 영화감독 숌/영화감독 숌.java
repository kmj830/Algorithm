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
        // if((num+"").contains("666")){
        //   tmp+=1;
        // }
        int numTemp=num;
        int count=0;
        while(numTemp>10){
          if(numTemp%10==6){count+=1;}else if (count>=3){break;} 
          else{
            count=0;
          }
          numTemp/=10;
        }
        if(numTemp==6){count+=1;}
        if(count>=3){tmp+=1;
        }
    }
    System.out.println(num);
	}
}
