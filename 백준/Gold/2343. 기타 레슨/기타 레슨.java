import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] arr = new int[N];
        int low = 0;
        int high = 0;

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            low = Math.max(low, arr[i]);
            high += arr[i];
        }

        int answer = high;

        while (low <= high) {
            int mid = low  + (high - low) / 2;
            if (count(arr, mid) <= M) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println(answer);
    }

    static int count(int[] arr, int mid) {
        int s = 1;
        int sum = 0;

        for (int len : arr) {
            if (sum + len > mid) {
                s++;
                sum = 0;
            }
            sum += len;
        }

        return s;
    }
}