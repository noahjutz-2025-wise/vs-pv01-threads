import java.time.ZonedDateTime;
import java.util.Random;

public abstract class Sensor implements Runnable {
    private final String name;
    private final String measurement;
    private final Random random;
    private final Log log;

    public Sensor(Log log, Random random, String name, String measurement) {
        this.log = log;
        this.name = name;
        this.measurement = measurement;
        this.random = random;
    }

    @Override
    public void run() {
        for (int i = 0; true; i++) {
            var time = ZonedDateTime.now().toString();
            log.append("[" + time + "] " + name + ": Frame " + i + ": " + measurement + ": " + measure());
            try {
                Thread.sleep(random.nextLong(1000));
            } catch (InterruptedException e) {
            }
        }
    }

    private int measure() {
        return random.nextInt(1000);
    }
}

