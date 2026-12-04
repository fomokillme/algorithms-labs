import java.io.*;
import java.util.*;

public class Main {
    static int[] tree;
    static int size;

    static int min(int left, int right) {
        left += size;
        right += size;
        int result = Integer.MAX_VALUE;

        while (left < right) {
            if (left % 2 == 1) {
                result = Math.min(result, tree[left]);
                left++;
            }

            if (right % 2 == 1) {
                right--;
                result = Math.min(result, tree[right]);
            }

            left /= 2;
            right /= 2;
        }

        return result;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(
                new InputStreamReader(System.in));

        PrintWriter out = new PrintWriter(
                new BufferedWriter(new OutputStreamWriter(System.out)));

        int n = Integer.parseInt(in.readLine().trim());

        size = 1;
        while (size < n) size *= 2;

        tree = new int[2 * size];
        Arrays.fill(tree, Integer.MAX_VALUE);

        StringTokenizer st = new StringTokenizer(in.readLine());

        for (int i = 0; i < n; i++) {
            tree[size + i] = Integer.parseInt(st.nextToken());
        }

        for (int i = size - 1; i > 0; i--) {
            tree[i] = Math.min(tree[2 * i], tree[2 * i + 1]);
        }

        String line;

        while ((line = in.readLine()) != null) {
            st = new StringTokenizer(line);

            if (!st.hasMoreTokens()) continue;

            int left = Integer.parseInt(st.nextToken());
            int right = Integer.parseInt(st.nextToken());

            out.println(min(left, right));
        }

        out.flush();
    }
}
