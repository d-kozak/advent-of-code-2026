import io.dkozak.Utils;

import static java.lang.Math.min;

void main() {
    Utils.loadTest(4, this::solve);
    Utils.loadTest(44, this::solve);
    Utils.loadDay(4, this::solve);
}

void solve(BufferedReader reader) throws IOException {
    int sum = 0;
    var builder = new StringBuilder();
    String line;
    while ((line = reader.readLine()) != null) {
        builder.append(line);
        int lineCost = solveLine(line.toCharArray());
//        IO.println("\t" + lineCost);
        sum += lineCost;
    }
    var concat = builder.toString().toCharArray();
//    IO.println(new String(concat));
    IO.println("Task1:" + sum);
    IO.println("Task2:" + solveLine(concat));
}

char[] COLORS = {'r', 'o', 'y', 'g', 'b', 'v'};

private int solveLine(char[] arr) {
//    return dfs(arr, 0);
    return nonBacktrack(arr);
}

int nonBacktrack(char[] arr) {
    int n = arr.length;
    var chars = new HashSet<Character>();
    for (int prefixLen = 1; prefixLen < n; prefixLen++) {
        var match = true;
        for (int i = 0; i < prefixLen; i++) {
            for (int j = i; j < n; j += prefixLen) {
                if (arr[j] != '?') chars.add(arr[j]);
                if (chars.size() > 1) break;
            }
            int charCnt = chars.size();
            chars.clear();
            if (charCnt > 1) {
                match = false;
                break;
            }
        }
        if (match) {
            return prefixLen;
        }
    }
    return n;
}


int dfs(char[] arr, int from) {
    if (from == arr.length || canRepeatPrefix(arr, from)) return 0;
    if (arr[from] != '?') return 1 + dfs(arr, from + 1);
    int res = Integer.MAX_VALUE;
    for (char color : COLORS) {
        arr[from] = color;
        res = min(res, 1 + dfs(arr, from + 1));
        arr[from] = '?';
    }
    return res;
}

boolean canRepeatPrefix(char[] arr, int from) {
    if (from == 0) return false;
    for (int i = from; i < arr.length; i++) {
        if (arr[i % from] != arr[i] && arr[i] != '?') return false;
    }
    return true;
}


