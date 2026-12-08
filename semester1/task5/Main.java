import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        HashMap<String, String> table = new HashMapImpl<>();
        BufferedReader input = new BufferedReader(
                new InputStreamReader(System.in, StandardCharsets.UTF_8));
        StringBuilder output = new StringBuilder();

        String line;
        while ((line = input.readLine()) != null) {
            StringTokenizer tokens = new StringTokenizer(line);
            if (!tokens.hasMoreTokens()) {
                continue;
            }

            String command = tokens.nextToken();
            String key = tokens.nextToken();
            switch (command) {
                case "put":
                    table.put(key, tokens.nextToken());
                    break;
                case "get":
                    output.append(table.getValue(key)).append('\n');
                    break;
                case "delete":
                    table.delete(key);
                    break;
                default:
                    throw new IllegalArgumentException(command);
            }
        }
        System.out.print(output);
    }
}
