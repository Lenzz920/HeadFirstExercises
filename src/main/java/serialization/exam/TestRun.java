package serialization.exam;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TestRun implements Serializable {

    String suiteName;
    List<TestResult> results = new ArrayList<>();
    transient String machine;
    static int runsCreated;

    TestRun(String suiteName, String machine) {
        this.suiteName = suiteName;
        this.machine = machine;
        runsCreated++;
    }

    public static void main(String[] args) {
        save();
        load();
    }

    public static void save() {
        try {
            ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("runs.ser"));

            TestRun statisticsTestsRun = new TestRun("StatisticsTest", "laptop");
            statisticsTestsRun.results.addAll(List.of(
                    new TestResult("dayStatistics", true, 120),
                    new TestResult("weekStatistics", false, 80),
                    new TestResult("monthStatistics", true, 95)));

            TestRun sessionsTestsRun = new TestRun("SessionsTest", "ci-server");
            sessionsTestsRun.results.addAll(List.of(
                    new TestResult("createSession", true, 60),
                    new TestResult("deleteSession", true, 40)
            ));

            outputStream.writeObject(statisticsTestsRun);
            outputStream.writeObject(sessionsTestsRun);
            outputStream.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void load() {
        try{
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("runs.ser"));

            TestRun statisticsRun = (TestRun) inputStream.readObject();
            TestRun sessionsRun = (TestRun) inputStream.readObject();
            inputStream.close();
            printSummary(statisticsRun);
            printSummary(sessionsRun
            );
        } catch (IOException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }

    public static void printSummary(TestRun run) {
        System.out.println("Suite name: " +run.suiteName + " that has this many runs " + run.results.size()
                + " of which " + run.results.stream().filter(x -> !x.passed).count() + " failed,"
                + " has run on machine: " + run.machine + " and total runs that were created are " + runsCreated);
    }
}
