import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        int left = 0;
        int right = N - 1;
        int diff = Integer.MAX_VALUE;
        int l = 0;
        int r = 0;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (Math.abs(sum) < diff) {
                diff = Math.abs(sum);
                l = arr[left];
                r = arr[right];
            }

            if (sum == 0) {
                break;
            }
            else if (sum < 0) {
                left++;
            }
            else {
                right--;
            }
        }

        System.out.println(l + " " + r);
    }
}