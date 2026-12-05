package day04;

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
        long total = 0;
        for (String line : lines) {
            total += fewestInstructions(line.trim());
        }
        return total;
    }

    static int fewestInstructions(String code) {
        for (int p = 1; p < code.length(); p++) {
            if (works(code, p)) {
                return p;
            }
        }
        return code.length();
    }

    static boolean works(String code, int p) {
        char[] color = new char[p];
        for (int j = 0; j < code.length(); j++) {
            char c = code.charAt(j);
            if (c == '?') {
                continue;
            }
            int i = j % p;
            if (color[i] == 0) {
                color[i] = c;
            } else if (color[i] != c) {
                return false;
            }
        }
        return true;
    }

    static long part2(List<String> lines) {
        StringBuilder code = new StringBuilder();
        for (String line : lines) {
            code.append(line.trim());
        }
        return fewestInstructions(code.toString());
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
}
