import java.time.ZonedDateTime;
import java.util.Random;

public class SensorCamera implements Runnable {
    private Random random = new Random();
    private Log log;

    public SensorCamera(Log log) {
        this.log = log;
    }

    @Override
    public void run() {
        for (int i = 0; true; i++) {
            var time = ZonedDateTime.now().toString();
            log.append("[" + time + "] SensorCamera: Frame " + i + ": Brightness: " + random.nextFloat());
            try {
                Thread.sleep(random.nextLong(1000));
            } catch (InterruptedException e) {
            }
        }
    }
}
