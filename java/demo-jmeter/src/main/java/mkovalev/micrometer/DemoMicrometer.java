package mkovalev.micrometer;

import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import io.micrometer.influx.InfluxConfig;
import io.micrometer.influx.InfluxMeterRegistry;

import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.logging.Logger;

public class DemoMicrometer {

    private static final Logger logger = Logger.getLogger("demo-micrometer");

    static InfluxConfig influxConfig(Function<String, String> environment) {
        return key -> switch (key) {
            case "influx.uri" -> environment.apply("INFLUX_URI");
            case "influx.db" -> environment.apply("INFLUX_DB");
            case "influx.userName" -> environment.apply("INFLUX_USER_NAME");
            case "influx.password" -> environment.apply("INFLUX_PASSWORD");
            case "influx.autoCreateDb" -> environment.apply("INFLUX_AUTO_CREATE_DB");
            case "influx.apiVersion" -> environment.apply("INFLUX_API_VERSION");
            case "influx.org" -> environment.apply("INFLUX_ORG");
            case "influx.bucket" -> environment.apply("INFLUX_BUCKET");
            case "influx.token" -> environment.apply("INFLUX_TOKEN");
            default -> null;
        };
    }

    static void main(String[] args) {

        logger.info("DemoMicrometer started");

        InfluxConfig config = influxConfig(System::getenv);

        InfluxMeterRegistry registry = new InfluxMeterRegistry(config, Clock.SYSTEM);

        try {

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

        } finally {
            registry.close();
        }
    }



}
