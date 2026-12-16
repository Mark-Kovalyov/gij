package mkovalev;

import org.influxdb.InfluxDB;
import org.influxdb.dto.Point;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class DemoInfluxPusher {

    static final Logger logger = LoggerFactory.getLogger("demo-influx-pusher");

    static void main(String[] args) {
        logger.info("Begin");

        String token = System.getenv().get("INFLUX_TOKEN");

        System.setProperty("INFLUX_TOKEN", token);

        String url = System.getenv().getOrDefault("INFLUX_URL", "http://localhost:8086");

        String database = System.getenv().getOrDefault("INFLUX_DATABASE", "observ");

        Random r = new Random();

        try (InfluxDB influxDB = InfluxConnection.connect(url)) {
            logger.info("InfluxDB version: " + influxDB.version()); // INFO: InfluxDB version: v2.7.12
            logger.info("Connected to InfluxDB at " + url);
            influxDB.setDatabase(database);

            for(int i = 0; i < 10; i++) {
                logger.info("write point " + i);
                influxDB.write(Point.measurement("temperature")
                        .time(System.currentTimeMillis(), TimeUnit.MILLISECONDS)
                        .tag("sensor", "1")
                        .tag("geo", "London")
                        .addField("value", 23.0 + r.nextDouble() * 10.0)
                        .build());
                try {
                    Thread.sleep(500 + r.nextInt(2000));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }
        logger.info("End");
    }
}
