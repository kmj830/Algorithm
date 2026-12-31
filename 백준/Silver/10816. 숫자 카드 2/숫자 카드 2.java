import java.util.*;
import java.io.*;

public class Main{
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    StringTokenizer st = new StringTokenizer(br.readLine());
    Map<Integer, Integer> cards = new HashMap<>();
    for(int i=0;i<n;i++){
      int num = Integer.parseInt(st.nextToken());
      cards.put(num, cards.getOrDefault(num,0)+1);
    }

    StringBuilder sb = new StringBuilder();
    int m = Integer.parseInt(br.readLine());
    st=new StringTokenizer(br.readLine());
    for(int i=0;i<m;i++){
      sb.append(cards.getOrDefault(Integer.parseInt(st.nextToken()),0)).append(' ');
    }
    System.out.print(sb);
  }
}