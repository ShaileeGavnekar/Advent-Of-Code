package day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "day01/input1.txt");
        String input = Files.readString(file);
        solve(input);
    }

    static void solve(String input) {
        Scanner in = new Scanner(input);
        Map<Integer, Integer> count = new HashMap<>();
        while (in.hasNextInt()) {
            int id = in.nextInt();
            count.put(id, count.getOrDefault(id, 0) + 1);
        }

        List<Integer> ids = new ArrayList<>(count.keySet());
        if (ids.size() < 3) {
            System.out.println("No input found.");
            return;
        }
        ids.sort((a, b) -> count.get(b) - count.get(a));

        int n = ids.size();
        long part1 = (long) ids.get(0) * ids.get(1) * ids.get(2);
        long part2 = (long) ids.get(n - 1) * ids.get(n - 2) * ids.get(n - 3);

        System.out.println("Part 1: " + part1);
        System.out.println("Part 2: " + part2);
    }
}
