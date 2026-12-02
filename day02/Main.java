package day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "day02/input1.txt");
        List<String> lines = readLines(file);
        String input=lines.get(0);
        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    static long part1(String input) {
        long answer = 0;
        int k1=0,k2=0;
        StringBuilder s=new StringBuilder("roygbv");
        for(int i=0;i<input.length();i++){
            char ch=input.charAt(i);
            while(true){
                if(k2 >= s.length()){
                    s.append("roygbv");
                }
                if(s.charAt(k2)==ch){
                    answer += k2-k1;
                    k1=k2;
                    k2++;
                    break;
                }
                k2++;
            }
        }
        return answer;
    }

    static long part2(String input) {
        String order = "roygbv";
        int[] freq = new int[order.length()];
        for (int i = 0; i < input.length(); i++) {
            freq[order.indexOf(input.charAt(i))]++;
        }

        long answer = 0;
        int cur = 0;
        for (int step = 0; step < input.length(); step++) {
            int best = -1, bestDist = -1;
            for (int c = 0; c < freq.length; c++) {
                if (freq[c] == 0) continue;
                int dist = (c - cur - 1 + 6) % 6 + 1;
                if (dist > bestDist) {
                    bestDist = dist;
                    best = c;
                }
            }
            answer += bestDist;
            freq[best]--;
            cur = best;
        }
        return answer;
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

    private static final Pattern NUMBER = Pattern.compile("(?<!\\d)-?\\d+");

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
