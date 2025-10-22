//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    final var log = new Log() {
        @Override
        public void append(String line) {
            throw new UnsupportedOperationException("Not yet implemented.");
        }

        @Override
        public String getLog() {
            throw new UnsupportedOperationException("Not yet implemented.");
        }
    };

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
