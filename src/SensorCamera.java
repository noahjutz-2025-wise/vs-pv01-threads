import java.util.Random;

public class SensorCamera extends Sensor {
    public SensorCamera(Log log, Random random) {
        super(log, random, "Camera", "Brightness");
    }
}
