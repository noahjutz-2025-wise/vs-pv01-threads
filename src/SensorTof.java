import java.time.ZonedDateTime;
import java.util.Random;

public class SensorTof implements Runnable {
    private Random random = new Random();
    private Log log;

    public SensorTof(Log log) {
        this.log = log;
    }

    @Override
    public void run() {
        for (int i = 0; true; i++) {
            var time = ZonedDateTime.now().toString();
            log.append("[" + time + "] SensorTof: Measurement " + i + ": Time of Flight: " + random.nextInt(2000) + "ms");
            try {
                Thread.sleep(random.nextLong(1000));
            } catch (InterruptedException e) {
            }
        }
    }
}
