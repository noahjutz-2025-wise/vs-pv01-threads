import java.util.Random;

public class SensorTof extends Sensor {
    public SensorTof(Log log, Random random) {
        super(log, random, "ToF", "Distance");
    }
}
