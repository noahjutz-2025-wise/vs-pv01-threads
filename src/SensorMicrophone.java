import java.time.ZonedDateTime;
import java.util.Random;

public class SensorMicrophone implements Runnable {
    private Random random = new Random();
    private Log log;

    public SensorMicrophone(Log log) {
        this.log = log;
    }

    @Override
    public void run() {
        for (int i = 0; true; i++) {
            var time = ZonedDateTime.now().toString();
            log.append("[" + time + "] SensorMicrophone: Frame " + i + ": Volume: " + random.nextFloat());
            try {
                Thread.sleep(random.nextLong(1000));
            } catch (InterruptedException e) {
            }
        }
    }
}
