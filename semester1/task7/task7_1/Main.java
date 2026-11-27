
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("roguelike-input.csv"));

        int n = lines.size();
        int m = lines.get(0).split(";").length;

        long[][] dp = new long[n][m];

        for (int i = 0; i < n; i++) {
            String[] row = lines.get(i).split(";");

            for (int j = 0; j < m; j++) {
                int value = Integer.parseInt(row[j].trim());

                long best = 0;

                if (i > 0 && j > 0) {
                    best = Math.max(dp[i - 1][j], dp[i][j - 1]);
                } else if (i > 0) {
                    best = dp[i - 1][j];
                } else if (j > 0) {
                    best = dp[i][j - 1];
                }

                dp[i][j] = best + value;
            }
        }

        int i = n - 1;
        int j = m - 1;
        StringBuilder path = new StringBuilder();

        while (i > 0 || j > 0) {
            if (i > 0 && (j == 0 || dp[i - 1][j] >= dp[i][j - 1])) {
                path.append('D');
                i--;
            } else {
                path.append('R');
                j--;
            }
        }

        Files.writeString(
            Path.of("roguelike-output.txt"),
            dp[n - 1][m - 1] + "\n" + path.reverse() + "\n"
        );
    }
}
