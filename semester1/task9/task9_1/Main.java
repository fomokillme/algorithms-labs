import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BinarySearchTree tree = new BinarySearchTree();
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
            int key = Integer.parseInt(tokens.nextToken());
            apply(tree, command, key, output);
        }
        System.out.print(output);
    }

    private static void apply(BinarySearchTree tree, String command, int key, StringBuilder output) {
        switch (command) {
            case "insert":
                tree.insert(key);
                break;
            case "delete":
                tree.delete(key);
                break;
            case "has":
                output.append(tree.has(key) ? 't' : 'f').append('\n');
                break;
            case "next":
                appendNeighbor(output, tree.next(key));
                break;
            case "prev":
                appendNeighbor(output, tree.prev(key));
                break;
            default:
                throw new IllegalArgumentException(command);
        }
    }

    private static void appendNeighbor(StringBuilder output, Integer neighbor) {
        output.append(neighbor == null ? "none" : neighbor.toString()).append('\n');
    }
}
