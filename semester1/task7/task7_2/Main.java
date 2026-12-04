import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("lis-input.txt"));

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        sc.close();

        int[] tails = new int[n];
        int[] prev = new int[n];
        int len = 0;

        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = len - 1;

            while (left <= right) {
                int mid = (left + right) / 2;

                if (a[tails[mid]] < a[i]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            prev[i] = left > 0 ? tails[left - 1] : -1;
            tails[left] = i;

            if (left == len) {
                len++;
            }
        }

        int[] result = new int[len];
        int last = len > 0 ? tails[len - 1] : -1;

        for (int i = len - 1; i >= 0; i--) {
            result[i] = a[last];
            last = prev[last];
        }

        PrintWriter out = new PrintWriter("lis-output.txt");
        out.println(len);

        for (int i = 0; i < len; i++) {
            if (i > 0) out.print(" ");
            out.print(result[i]);
        }

        out.println();
        out.close();
    }
}
