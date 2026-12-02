void main() {
    try (var input = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("day2.txt")))) {
        solve(input);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}

String pattern = "roygbv";

void solve(BufferedReader input) throws IOException {
    String line;
    while ((line = input.readLine()) != null) {
        int part1 = 0;
        int pos1 = 0;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            do {
                pos1++;
                if (pos1 == pattern.length())
                    pos1 = 0;
                part1++;
            } while (c != pattern.charAt(pos1));
        }
        IO.println(part1);

        int part2 = 0;
        var pos2 = 0;
        var cnt = new int[26];
        for (int i = 0; i < line.length(); i++)
            cnt[line.charAt(i) - 'a']++;

        for (int i = 0; i < line.length(); i++) {
            var steps = 0;
            while (cnt[pattern.charAt(pos2) - 'a'] == 0) {
                steps++;
                pos2--;
                if (pos2 == -1)
                    pos2 = pattern.length() - 1;
            }
            cnt[pattern.charAt(pos2) - 'a']--;
            part2 += pattern.length() - steps;
        }

        IO.println(part2);
    }
}