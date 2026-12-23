import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input = br.readLine();
        int num = Integer.parseInt(input);
        int len = input.length();
        int result = 0;
        int start = Math.max(1, num - (len * 9));
        for (int i = start; i < num; i++) {
            int a = i;
            int tmp = i;
            while (tmp > 0) {
                a += tmp % 10;
                tmp /= 10;
            }
            if (a == num) {
                result=i;
                break;
            }
        }
        System.out.println(result);
    }
}