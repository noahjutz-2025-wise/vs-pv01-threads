public class ThreadSafeLog implements Log {
    private String log = "";

    @Override
    public synchronized void append(String line) {
        log += "\n" + line;
    }

    @Override
    public synchronized String getLog() {
        return log;
    }
}
