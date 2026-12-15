package mkovalev;

import org.influxdb.InfluxDB;
import org.influxdb.dto.Query;
import org.influxdb.dto.QueryResult;

public class DemoInfluxReader {

    static void main() {

        String url = System.getenv().getOrDefault("INFLUX_URL", "http://localhost:8086");

        String database = System.getenv().getOrDefault("INFLUX_DATABASE", "demo");

        try (InfluxDB influxDB = InfluxConnection.connect(url)) {

            QueryResult result = influxDB.query(
                    new Query("SELECT * FROM hello_world ORDER BY time DESC LIMIT 1",
                            database));

            if (result.hasError()) {
                throw new IllegalStateException("InfluxDB query failed: " + result.getError());
            }

            if (result.getResults() != null) {
                for (QueryResult.Result statement : result.getResults()) {
                    if (statement.hasError()) {
                        throw new IllegalStateException("InfluxDB query failed: " + statement.getError());
                    }
                }
            }

            System.out.println(result);
        }
    }

}
