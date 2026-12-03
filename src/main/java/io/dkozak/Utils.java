package io.dkozak;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Utils {

    public interface Solver {
        void solve(BufferedReader reader) throws Exception;
    }

    public static void loadTest(int dayCnt, Solver solver) {
        doLoad("test" + dayCnt + ".txt", solver);
    }

    public static void loadDay(int dayCnt, Solver solver) {
        doLoad("day" + dayCnt + ".txt", solver);
    }

    private static void doLoad(String fileName, Solver solver) {
        IO.println(fileName + ":");
        try (var read = new BufferedReader(new InputStreamReader(solver.getClass().getResourceAsStream(fileName)))) {
            solver.solve(read);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
