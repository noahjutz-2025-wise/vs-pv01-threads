void main() {
    final var log = new ThreadSafeLog();
    final var random = new Random();

    for (final var sensor : List.of(new SensorCamera(log, random), new SensorMicrophone(log, random), new SensorTof(log, random))) {
        var t = new Thread(sensor);
        t.setDaemon(true);
        t.start();
    }

    try {
        Thread.sleep(5000);
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }

    IO.println(log.getLog());
}
