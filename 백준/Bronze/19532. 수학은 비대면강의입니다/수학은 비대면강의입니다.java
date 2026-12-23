import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[st.countTokens()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int[] newArr = arr.clone();
        int a = arr[0];
        int d = arr[3];

        for (int i = 0; i < 3; i++) {
            arr[i] *= d;
        }
        for (int i = 3; i < 6; i++) {
            arr[i] *= a;
        }
        int v1 = arr[1] - arr[4];
        int v2 = arr[2] - arr[5];
        int y = v2 / v1;
        int x;
        try {
            x = (newArr[2] - newArr[1] * y) / newArr[0];
        } catch (ArithmeticException e) {
            x = (newArr[5] - newArr[4] * y) / newArr[3];
        }

        System.out.printf("%d %d", x, y);
    }
}