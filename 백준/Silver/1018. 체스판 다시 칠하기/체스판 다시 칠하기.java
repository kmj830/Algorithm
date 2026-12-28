import java.io.*;
import java.util.*;

public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		
		char[][] board = new char[n][m];
		for(int i=0;i<n;i++){
		    String s = br.readLine();
		    for(int j=0;j<m;j++){
		        board[i][j]=s.charAt(j);
		    }
		}
    int result=64,tmp=0;

// 이 부분 <인지 <=인지 확인해야함
    for (int i=0;i<=n-8;i++){
      for(int j=0;j<=m-8;j++){
        char now = 'B';
        tmp=0;
        for(int x=i;x<i+8;x++){
          for(int y=j;y<j+8;y++){
            if (board[x][y]!=now){
              tmp+=1;
            }
            if(now=='B'){
              now='W';
            }else{
              now='B';
            }
          }
          if(now=='B'){
              now='W';
            }else{
              now='B';
            }
        }
        if (tmp<result){
          result=tmp;
        }
        now = 'W';
        tmp=0;
        for(int x=i;x<i+8;x++){
          for(int y=j;y<j+8;y++){
            if (board[x][y]!=now){
              tmp+=1;
            }
            if(now=='B'){
              now='W';
            }else{
              now='B';
            }
          }
          if(now=='B'){
              now='W';
            }else{
              now='B';
            }
        }
        if (tmp<result){
          result=tmp;
        }
      }
    }

    System.out.println(result);

    // for(int i=0;i<n;i++){for(int j=0;j<m;j++){
    //   System.out.print(board[i][j]);
    // }
    // System.out.println();}
	}
}
