void main() {
    try (var input = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("day1.txt")))) {
        String s;
        var cnt = new HashMap<Integer, Integer>();
        while ((s = input.readLine()) != null) {
            int x = Integer.parseInt(s);
            cnt.put(x, cnt.getOrDefault(x, 0) + 1);
        }


        record Item(int id, int cnt) implements Comparable<Item> {
            @Override
            public int compareTo(Item o) {
                int day1 = -1;
                int day2 = 1;
                return Integer.compare(cnt, o.cnt) * day2;
            }
        }

        var queue = new PriorityQueue<Item>();
        for (var entry : cnt.entrySet()) {
            queue.add(new Item(entry.getKey(), entry.getValue()));
        }
        var mult = 1;
        for (int i = 0; i < 3; i++) {
            int id = queue.poll().id;
            IO.println(id);
            mult *= id;
        }
        IO.println(mult);

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}