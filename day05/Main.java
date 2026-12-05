package day05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : Main.class.getPackageName() + "/input1.txt");
        List<String> lines = readLines(file);

        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static long part1(List<String> lines) {
        long sum = 0;
        for (long x : reachable(buttons(lines), 3)) {
            sum = Math.addExact(sum, x);
        }
        return sum;
    }

    static Set<Long> reachable(List<String> buttons, int presses) {
        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        for (int round = 1; round <= presses; round++) {
            for (long x : new ArrayList<>(seen)) {
                for (String button : buttons) {
                    seen.add(press(button, x));
                }
            }
        }
        return seen;
    }

    static long press(String button, long x) {
        String screen = String.valueOf(x);
        if (button.equals("oct")) {
            return Long.parseLong(Long.toOctalString(x));
        }
        if (button.equals("bksp")) {
            return number(screen.substring(0, screen.length() - 1));
        }
        if (button.startsWith("*")) {
            return Math.multiplyExact(x, Long.parseLong(button.substring(1)));
        }
        if (button.startsWith("/")) {
            return x / Long.parseLong(button.substring(1));
        }
        if (button.contains("->")) {
            String[] ab = button.split("->");
            return number(screen.replace(ab[0], ab[1]));
        }
        if (x == 0) {
            return number(button);
        }
        return number(screen + button);
    }

    static long number(String digits) {
        return digits.isEmpty() ? 0 : Long.parseLong(digits);
    }

    private static final Pattern BUTTON = Pattern.compile("\\[(.*?)\\]");

    static List<String> buttons(List<String> lines) {
        List<String> found = new ArrayList<>();
        for (String line : lines) {
            Matcher m = BUTTON.matcher(line);
            while (m.find()) {
                found.add(m.group(1).trim());
            }
        }
        return found;
    }

    static long part2(List<String> lines) {
        List<String> buttons = buttons(lines);
        Set<Long> seen = new HashSet<>();
        Deque<Long> todo = new ArrayDeque<>();
        seen.add(0L);
        todo.add(0L);
        while (!todo.isEmpty()) {
            long x = todo.poll();
            for (String button : buttons) {
                long y = press(button, x);
                if (y > 9999) {
                    continue;
                }
                if (seen.add(y)) {
                    todo.add(y);
                }
            }
        }
        long sum = 0;
        for (long x : seen) {
            sum += x;
        }
        return sum;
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
