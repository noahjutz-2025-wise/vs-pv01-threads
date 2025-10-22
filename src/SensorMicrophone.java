import java.time.ZonedDateTime;
import java.util.Random;

public class SensorMicrophone extends Sensor {
    public SensorMicrophone(Log log, Random random) {
        super(log, random, "Microphone", "Volume");
    }
}
