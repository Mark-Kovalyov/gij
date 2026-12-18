package mkovalev.influx;

import org.influxdb.InfluxDB;
import org.influxdb.InfluxDBException;
import org.influxdb.dto.Point;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class DemoInfluxPusher {

    static final Logger logger = LoggerFactory.getLogger("demo-influx-pusher");

    public static void main(String[] args) {
        logger.info("Begin");


        String token = System.getenv("INFLUX_TOKEN");
        String url = System.getenv("INFLUX_URL");

        logger.info("INFLUX_TOKEN: {}", token);
        logger.info("INFLUX_URL: {}", url);

        String database = "demo_pusher";

        Random r = new Random();

        try (InfluxDB influxDB = InfluxUtils.connect(url)) {
            logger.info("InfluxDB version: " + influxDB.version()); // INFO: InfluxDB version: v2.7.12
            logger.info("Connected to InfluxDB at " + url);
            influxDB.setDatabase(database);

            for(int i = 0; i < 10; i++) {
                double t = 23.0 + 10.0 * r.nextGaussian();
                logger.info("write point {} with temperature {}", i, t);
                influxDB.write(Point.measurement("temperature")
                        .time(System.currentTimeMillis(), TimeUnit.MILLISECONDS)
                        .tag("sensor", "1")
                        .tag("geo", "London")
                        .addField("value", t)
                        .build());

                double t2 = 29.0 + 5.0 * r.nextGaussian();
                influxDB.write(Point.measurement("temperature")
                        .time(System.currentTimeMillis(), TimeUnit.MILLISECONDS)
                        .tag("sensor", "2")
                        .tag("geo", "Toronto")
                        .addField("value", t2)
                        .build());


                try {
                    Thread.sleep(500 + r.nextInt(2000));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        } catch (InfluxDBException ex) {
            logger.error("Error writing to InfluxDB: " + ex.getMessage());
        }
        logger.info("End");
    }
}
