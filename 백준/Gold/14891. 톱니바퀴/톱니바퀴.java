import java.io.*;
import java.util.*;

public class Main {
    static char[][] arr = new char[4][];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        for (int i = 0; i < 4; i++) {
            arr[i] = br.readLine().toCharArray();
        }

        int K = Integer.parseInt(br.readLine());

        for (int k = 0; k < K; k++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int num = Integer.parseInt(st.nextToken()) - 1;
            int d = Integer.parseInt(st.nextToken());
            turn(num, d);
        }

        int score = 0;
        if (arr[0][0] == '1')
            score += 1;
        if (arr[1][0] == '1')
            score += 2;
        if (arr[2][0] == '1')
            score += 4;
        if (arr[3][0] == '1')
            score += 8;

        System.out.println(score);
    }

    static void turn(int num, int d) {
        int[] dir = new int[4];
        dir[num] = d;

        for (int i = num - 1; i >= 0; i--) {
            if (arr[i + 1][6] != arr[i][2])
                dir[i] = -dir[i + 1];
            else
                break;
        }

        for (int i = num + 1; i < 4; i++) {
            if (arr[i - 1][2] != arr[i][6])
                dir[i] = -dir[i - 1];
            else
                break;
        }

        for (int i = 0; i < 4; i++) {
            if (dir[i] == 1) {
                rotate(i);
            } else if (dir[i] == -1) {
                reverse(i);
            }
        }
    }

    static void rotate(int i) { // 오른쪽
        char c = arr[i][7];
        for (int j = 7; j > 0; j--)
            arr[i][j] = arr[i][j - 1];
        arr[i][0] = c;
    }

    static void reverse(int i) { // 왼쪽
        char c = arr[i][0];
        for (int j = 0; j < 7; j++)
            arr[i][j] = arr[i][j + 1];
        arr[i][7] = c;
    }
}
