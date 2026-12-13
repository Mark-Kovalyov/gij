package mkovalev;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public class DemoMicrometer {

    private static final Logger logger = Logger.getLogger("demo-micrometer");

    public static void main(String[] args) {

        logger.info("DemoMicrometer started");

        SimpleMeterRegistry registry = new SimpleMeterRegistry();

        Counter processedCounter = Counter
                .builder("domains.processed")
                .description("Number of processed domains")
                .register(registry);

        Timer sslCallTimer = Timer
                .builder("ssl.processing.duration")
                .description("SSL processing duration")
                .register(registry);

        processedCounter.increment();

        long t1 = System.nanoTime();

        long t2 = System.nanoTime();

        sslCallTimer.record(t2 - t1, TimeUnit.NANOSECONDS);

    }
}
