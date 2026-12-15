package mkovalev;

import okhttp3.OkHttpClient;
import org.influxdb.InfluxDB;
import org.influxdb.InfluxDBFactory;

public class InfluxConnection {

    private InfluxConnection() {
    }

    public static InfluxDB connect(String url) {
        String token = System.getenv("INFLUX_TOKEN");
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("INFLUX_TOKEN must be set to an InfluxDB API token");
        }

        OkHttpClient.Builder client = new OkHttpClient.Builder()
                .addInterceptor(chain -> chain.proceed(chain.request().newBuilder()
                        .header("Authorization", "Token " + token)
                        .build()));
        return InfluxDBFactory.connect(url, client);
    }
}
