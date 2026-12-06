package day06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    private static final Pattern NUMBER = Pattern.compile("(?<!\\d)-?\\d+");

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : Main.class.getPackageName() + "/input1.txt");
        List<String> lines = readLines(file);

        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static long part1(List<String> lines) {
        Map<Long, Set<Long>> wires = new HashMap<>();
        for (String line : lines) {
            long[] ids = nums(line);
            for (int i = 1; i < ids.length; i++) {
                connect(wires, ids[0], ids[i]);
                connect(wires, ids[i], ids[0]);
            }
        }

        Set<Long> left = new HashSet<>(wires.keySet());

        while (left.size() > 1) {
            List<Long> ring = new ArrayList<>();
            for (long light : left) {
                int count = 0;
                for (long other : wires.get(light)) {
                    if (left.contains(other)) {
                        count++;
                    }
                }
                if (count < 4) {
                    ring.add(light);
                }
            }
            left.removeAll(ring);
        }

        return left.iterator().next();
    }

    static void connect(Map<Long, Set<Long>> wires, long a, long b) {
        wires.putIfAbsent(a, new HashSet<>());
        wires.get(a).add(b);
    }

    static String part2(List<String> lines) {
        int[][] targets = { {47, 30}, {29, 59}, {56, 35} };
        return place(lines, targets, 2026);
    }

    static String place(List<String> lines, int[][] targets, long want) {
        Map<Long, Set<Long>> wires = new HashMap<>();
        for (String line : lines) {
            long[] ids = nums(line);
            for (int i = 1; i < ids.length; i++) {
                connect(wires, ids[0], ids[i]);
                connect(wires, ids[i], ids[0]);
            }
        }

        int n = (int) Math.round(Math.sqrt(wires.size()));

        long[][] grid = new long[n][n];
        Set<Long> placed = new HashSet<>();

        for (long light : wires.keySet()) {
            if (wires.get(light).size() == 2) {
                grid[0][0] = light;
                break;
            }
        }
        placed.add(grid[0][0]);

        for (int c = 1; c < n; c++) {
            for (long other : wires.get(grid[0][c - 1])) {
                if (!placed.contains(other) && wires.get(other).size() < 4) {
                    grid[0][c] = other;
                    placed.add(other);
                    break;
                }
            }
        }

        for (int r = 1; r < n; r++) {
            for (int c = 0; c < n; c++) {
                for (long other : wires.get(grid[r - 1][c])) {
                    if (!placed.contains(other)) {
                        grid[r][c] = other;
                        placed.add(other);
                        break;
                    }
                }
            }
        }

        Map<Long, int[]> where = new HashMap<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                where.put(grid[r][c], new int[] {r, c});
            }
        }

        for (int way = 1; way <= 8; way++) {
            int[] p1 = turn(where.get(1L), way);
            int dx = targets[0][0] - p1[0];
            int dy = targets[0][1] - p1[1];

            int[] p2 = turn(where.get(2L), way);
            int[] p3 = turn(where.get(3L), way);
            boolean twoFits = p2[0] + dx == targets[1][0] && p2[1] + dy == targets[1][1];
            boolean threeFits = p3[0] + dx == targets[2][0] && p3[1] + dy == targets[2][1];

            if (twoFits && threeFits) {
                int[] p = turn(where.get(want), way);
                return (p[0] + dx) + "," + (p[1] + dy);
            }
        }
        return "no way fits";
    }

    static int[] turn(int[] rc, int way) {
        int r = rc[0];
        int c = rc[1];
        switch (way) {
            case 1: return new int[] {r, c};
            case 2: return new int[] {c, -r};
            case 3: return new int[] {-r, -c};
            case 4: return new int[] {-c, r};
            case 5: return new int[] {c, r};
            case 6: return new int[] {r, -c};
            case 7: return new int[] {-c, -r};
            default: return new int[] {-r, c};
        }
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
}
