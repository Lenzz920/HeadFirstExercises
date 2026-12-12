package sourceEventListenersExam;

import java.util.ArrayList;
import java.util.List;

public class TestRunner {
    List<TestListener> listeners = new ArrayList<>();

    public void addTestListener(TestListener listener) {
        listeners.add(listener);
    }

    public void report(String testName, boolean passed) {
        for (TestListener listener : listeners) {
            listener.onResult(testName, passed);
        }
    }
}