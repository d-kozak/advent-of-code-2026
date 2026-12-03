import io.dkozak.Utils;

void main() {
    Utils.loadTest(3, this::solve);
    Utils.loadTest(33, this::solve);
    Utils.loadTest(333, this::solve);
    Utils.loadTest(3333, this::solve);
    Utils.loadDay(3, this::solve);
}


void solve(BufferedReader reader) throws IOException {
    var grid = new ArrayList<String>();
    String line;
    while ((line = reader.readLine()) != null) {
        grid.add(line);
    }
    var task1 = 0;
    int task2 = 0;
    int R = grid.size();
    int C = grid.get(0).length();
    for (int r = 0; r < R; r++) {
        for (int c = 0; c < C; c++) {
            for (int len = 1; r + len < R && c + len < C; len++) {
                if (
                        grid.get(r).charAt(c) == '#' &&
                        grid.get(r + len).charAt(c) == '#' &&
                        grid.get(r).charAt(c + len) == '#' &&
                        grid.get(r + len).charAt(c + len) == '#'
                ) {
                    task1++;
                }
            }

            for (int dr = 1; dr < R; dr++) {
                for (int dc = 1; dc < C; dc++) {
                    var rr = r;
                    var cc = c;
                    if (grid.get(rr).charAt(cc) != '#') {
                        continue;
                    }
                    rr += dr;
                    cc += dc;
                    if (!(rr < R && cc < C && grid.get(rr).charAt(cc) == '#')) {
                        continue;
                    }
                    rr += dc;
                    cc -= dr;
                    if (!(rr < R && cc >= 0 && cc < C && grid.get(rr).charAt(cc) == '#')) {
                        continue;
                    }
                    rr -= dr;
                    cc -= dc;
                    if (!(rr >= 0 && rr < R && cc >= 0 && cc < C && grid.get(rr).charAt(cc) == '#')) {
                        continue;
                    }
                    task2++;

                }
            }
        }
    }
    IO.println("task1:" + task1);
    IO.println("task2:" + (task1 + task2));
}