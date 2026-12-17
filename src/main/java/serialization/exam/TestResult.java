package serialization.exam;

import java.io.Serializable;

public class TestResult implements Serializable {
    String testName;
    boolean passed;
    long durationMs;

    public TestResult(String testName, boolean passed, long durationMs) {
        this.testName = testName;
        this.passed = passed;
        this.durationMs = durationMs;
    }
}
