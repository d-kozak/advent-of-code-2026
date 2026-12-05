import io.dkozak.Utils;

void main() {
    Utils.loadTest(5, reader -> solve(reader.readLine()));
    Utils.loadDay(5, reader -> solve(reader.readLine()));
}

sealed interface Op {
}

record Insert(BigInteger digit) implements Op {
}

record Mult(BigInteger num) implements Op {
}

record Div(BigInteger num) implements Op {

}

record ReplaceDigit(char form, char to) implements Op {
}

final class Oct implements Op {

}


void solve(String input) {
    List<Op> ops = Arrays.stream(input.split(" ")).map(this::parseOp).toList();
    record State(BigInteger num, int dist) {
        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            State state = (State) o;
            return Objects.equals(num, state.num);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(num);
        }
    }
    var queue = new ArrayDeque<State>();
    var seen = new HashSet<State>();
    var init = new State(BigInteger.ZERO, 0);
    queue.add(init);
    seen.add(init);
    var limit = BigInteger.valueOf(9999);
    while (!queue.isEmpty()) {
        var curr = queue.poll();
//        if (curr.dist == 3) continue;
        for (Op op : ops) {
            var nextNum = getNextNum(op, curr.num);
            if (nextNum.compareTo(limit) > 0) continue;
            var nextState = new State(nextNum, curr.dist + 1);
            if (seen.add(nextState))
                queue.add(nextState);
        }
    }
//    IO.println(seen.size() + ":");
//    List<BigInteger> nums = seen.stream().map(State::num).sorted().distinct().toList();
//    nums.forEach(IO::println);
//    IO.println("-".repeat(25));
//    BigInteger total = nums.stream().reduce(BigInteger.ZERO, BigInteger::add);
    IO.println("Task1:" +
               seen.stream().filter(state -> state.dist <= 3).map(State::num).distinct().reduce(BigInteger.ZERO, BigInteger::add)
    );
    IO.println("Task2: " +
               seen.stream().map(State::num).distinct().reduce(BigInteger.ZERO, BigInteger::add)
    );
}

private BigInteger getNextNum(Op op, BigInteger num) {
    var ten = BigInteger.TEN;
    return switch (op) {
        case Insert(var digit) -> num.multiply(ten).add(digit);
        case Div(var div) -> num.divide(div);
        case Mult(var mult) -> num.multiply(mult);
        case Oct _ -> new BigInteger(num.toString(8), 10);
        case ReplaceDigit(char from, char to) -> new BigInteger(num.toString().replace(from, to));
    };
}

private Op parseOp(String input) {
    return switch (input.charAt(1)) {
        case '*' -> new Mult(getNum(input, 2, input.length() - 1));
        case '/' -> new Div(getNum(input, 2, input.length() - 1));
        case 'o' -> new Oct();
        case 'b' -> new Div(BigInteger.TEN);
        default -> {
            String[] parts = input.split("->");
            if (parts.length == 1) {
                yield new Insert(getNum(input, 1, input.length() - 1));
            }
            int from = '0' + Integer.parseInt(parts[0], 1, parts[0].length(), 10);
            int to = '0' + Integer.parseInt(parts[1], 0, parts[1].length() - 1, 10);
            yield new ReplaceDigit((char) from, (char) to);
        }
    };
}

private BigInteger getNum(String input, int from, int to) {
    return BigInteger.valueOf(Integer.parseInt(input, from, to, 10));
}
