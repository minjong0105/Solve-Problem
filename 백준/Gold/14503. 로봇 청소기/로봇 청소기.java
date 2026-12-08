import java.io.*;
import java.util.*;

public class Main {
    static int[] dx = {-1, 0, 1, 0};
    static int[] dy = {0, 1, 0, -1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] map = new int[N][M];

        st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int count = 0;
        while (true) {
            if (map[r][c] == 0) {
                map[r][c] = 2;
                count++;
            }

            boolean find = false;
            for (int k = 0; k < 4; k++) {
                if (map[r + dx[k]][c + dy[k]] == 0) {
                    find = true;
                    break;
                }
            }

            if (find) {
                d = (d + 3) % 4;
                int nr = r + dx[d];
                int nc = c + dy[d];

                if (map[nr][nc] == 0) {
                    r = nr;
                    c = nc;
                }
            } else {
                int back = (d + 2) % 4;
                int nr = r + dx[back];
                int nc = c + dy[back];

                if (map[nr][nc] == 1) {
                    break;
                }

                r = nr;
                c = nc;
            }
        }

        System.out.println(count);
    }
}