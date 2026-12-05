package day03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : Main.class.getPackageName() + "/input1.txt");
        List<String> lines = readLines(file);

        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static long part1(List<String> lines) {
        char[][] g = grid(lines);
        long count = 0;
        for (int r = 0; r < g.length; r++) {
            for (int c = 0; c < g[r].length; c++) {
                if (!tree(g, r, c)) {
                    continue;
                }
                for (int s = 1; r + s < g.length && c + s < g[r].length; s++) {
                    if (tree(g, r, c + s) && tree(g, r + s, c) && tree(g, r + s, c + s)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    static boolean tree(char[][] g, int r, int c) {
        return r >= 0 && r < g.length && c >= 0 && c < g[r].length && g[r][c] == '#';
    }

    static long part2(List<String> lines) {
        char[][] g = grid(lines);
        List<int[]> trees = new ArrayList<>();
        for (int r = 0; r < g.length; r++) {
            for (int c = 0; c < g[r].length; c++) {
                if (tree(g, r, c)) {
                    trees.add(new int[] {r, c});
                }
            }
        }

        long count = 0;
        for (int[] a : trees) {
            for (int[] b : trees) {
                if (a == b) {
                    continue;
                }
                int dr = b[0] - a[0];
                int dc = b[1] - a[1];
                if (tree(g, b[0] + dc, b[1] - dr) && tree(g, a[0] + dc, a[1] - dr)) {
                    count++;
                }
            }
        }
        return count / 4;
    }

    static List<String> readLines(Path file) throws IOException {
        List<String> lines = new ArrayList<>(Files.readAllLines(file));
        while (!lines.isEmpty() && lines.get(0).trim().isEmpty()) {
            lines.remove(0);
        }
        while (!lines.isEmpty() && lines.get(lines.size() - 1).trim().isEmpty()) {
            lines.remove(lines.size() - 1);
        }
        return lines;
    }

    static char[][] grid(List<String> lines) {
        char[][] g = new char[lines.size()][];
        for (int r = 0; r < g.length; r++) {
            g[r] = lines.get(r).toCharArray();
        }
        return g;
    }
}
