# Influx CLI

```sh
wget https://dl.influxdata.com/influxdb/releases/influxdb2-client-latest-linux-amd64.tar.gz
  
tar xvzf path/to/influxdb2-client-latest-linux-amd64.tar.gz

sudo cp influxdb2-client-latest-linux-amd64/influx /usr/local/bin/
```

## Influx Objects Hierarchy

```
InfluxDB Instance
│
├── Organizations
│   │
│   ├── Buckets
│   │   │
│   │   ├── Measurements
│   │   │   │
│   │   │   ├── Tags (indexed dimensions)
│   │   │   ├── Fields (actual metric values)
│   │   │   └── Timestamp
│   │   │
│   │   └── Points
│   │
│   └── ...
│
└── ...
```