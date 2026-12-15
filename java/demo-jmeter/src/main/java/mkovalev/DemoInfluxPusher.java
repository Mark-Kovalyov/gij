package mkovalev;

import org.influxdb.InfluxDB;
import org.influxdb.dto.Point;

import java.util.concurrent.TimeUnit;

public class DemoInfluxPusher {

    public static void main(String[] args) {

        String token = System.getenv().get("INFLUX_TOKEN");

        System.setProperty("INFLUX_TOKEN", token);

        String url = System.getenv().getOrDefault("INFLUX_URL", "http://localhost:8086");

        String database = System.getenv().getOrDefault("INFLUX_DATABASE", "demo");

        try (InfluxDB influxDB = InfluxConnection.connect(url)) {

            influxDB.setDatabase(database);
            influxDB.write(Point.measurement("hello_world")
                    .time(System.currentTimeMillis(), TimeUnit.MILLISECONDS)
                    .addField("message", "Hello, World!")
                    .build());

        }
    }
}
