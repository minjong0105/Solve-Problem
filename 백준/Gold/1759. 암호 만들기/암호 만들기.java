import java.io.*;
import java.util.*;

public class Main {
    static int C, L;
    static char[] arr, used;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        L = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        arr = new char[C];
        used = new char[L];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < C; i++) {
            arr[i] = st.nextToken().charAt(0);
        }

        Arrays.sort(arr);
        dfs(0, 0);
        System.out.println(sb);
    }

    static void dfs(int idx, int depth) {
        if (depth == L) {
            if (isValid()) {
                sb.append(used).append('\n');
            }
            return;
        }

        for (int i = idx; i < C; i++) {
            used[depth] = arr[i];
            dfs(i + 1, depth + 1);
        }
    }

    static boolean isValid () {
        int aeiou = 0;
        int not = 0;
        for (char c : used) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                aeiou++;
            } else {
                not++;
            }
        }

        if (aeiou >= 1 && not >= 2) {
            return true;
        }
        return false;
    }
}