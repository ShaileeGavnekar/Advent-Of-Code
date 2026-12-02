package template;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * Template for Advent of Code style puzzles. Start a new day with: sh newday.sh 3
 *
 * Reads <package>/input1.txt (for example day03/input1.txt), so run it from the AdventOfCode folder.
 * To use another file, pass its path as the first program argument.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : Main.class.getPackageName() + "/input1.txt");
        List<String> lines = readLines(file);


        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static long part1(List<String> lines) {
        long answer = 0;
        return answer;
    }

    static long part2(List<String> lines) {
        long answer = 0;
        return answer;
    }


    /**
     * Reads the file line by line.
     * Blank lines at the start and end are dropped; blank lines in the middle are kept.
     */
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

    private static final Pattern NUMBER = Pattern.compile("(?<!\\d)-?\\d+");

    /**
     * Every whole number in a string, in order: "x=-3, y=14" gives [-3, 14].
     * A minus sign right after a digit is read as a dash, so "2-4" gives [2, 4], not [2, -4].
     */
    static long[] nums(String s) {
        List<Long> found = new ArrayList<>();
        Matcher m = NUMBER.matcher(s);
        while (m.find()) {
            found.add(Long.parseLong(m.group()));
        }
        long[] out = new long[found.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = found.get(i);
        }
        return out;
    }

    /** The lines as a grid of characters: grid[row][col]. */
    static char[][] grid(List<String> lines) {
        char[][] g = new char[lines.size()][];
        for (int r = 0; r < g.length; r++) {
            g[r] = lines.get(r).toCharArray();
        }
        return g;
    }

    /** Splits the lines into blocks wherever there is a blank line. */
    static List<List<String>> sections(List<String> lines) {
        List<List<String>> blocks = new ArrayList<>();
        List<String> current = new ArrayList<>();
        for (String line : lines) {
            if (line.trim().isEmpty()) {
                if (!current.isEmpty()) {
                    blocks.add(current);
                    current = new ArrayList<>();
                }
            } else {
                current.add(line);
            }
        }
        if (!current.isEmpty()) {
            blocks.add(current);
        }
        return blocks;
    }
}
