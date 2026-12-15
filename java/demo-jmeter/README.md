# Influx CLI

```sh
wget https://dl.influxdata.com/influxdb/releases/influxdb2-client-latest-linux-amd64.tar.gz
  
tar xvzf path/to/influxdb2-client-latest-linux-amd64.tar.gz

sudo cp influxdb2-client-latest-linux-amd64/influx /usr/local/bin/
```

## Useful InfluxDB CLI commands



# InfluxDB Hello World

The demo writes a `hello_world` point and can query the latest point using
`influxdb-java` and the InfluxDB 1.x API.

Set `INFLUX_TOKEN` to an API token with read and write access to the bucket.
Set `INFLUX_URL` if the server is not at `http://localhost:8086`. Set
`INFLUX_DATABASE` to the database name mapped to the bucket (default: `demo`).
Then run:

```sh
make demo-influx
mvn compile exec:java -Dexec.mainClass="mkovalev.DemoInfluxReader"
```

For InfluxDB 2.x, configure a [database and retention policy mapping](https://docs.influxdata.com/influxdb/v2/query-data/influxql/dbrp/)
to an existing bucket. The token is sent in the `Authorization: Token` header;
the InfluxDB UI username and password are not needed.
