import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        int result = 0;
        for (int i = 0; i < num; i++) {
            int a = 0;
            int tmp = i;
            while (tmp >= 10) {
                a += tmp % 10;
                tmp /= 10;
            }
            a += tmp;
            if (a + i == num) {
                result=i;
                break;
            }
        }
        System.out.println(result);
    }
}