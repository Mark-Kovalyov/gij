# Influx CLI

## Remove Legacy client
```sh
sudo apt remove influxdb-client
```

## Install the official 2.x CLI
```sh
cd /tmp

wget https://dl.influxdata.com/influxdb/releases/influxdb2-client-2.9.1-linux-amd64.tar.gz

tar xzf influxdb2-client-2.9.1-linux-amd64.tar.gz

sudo install influx /usr/local/bin/influx
```


## List buckets:

```sh
influx bucket list
```

## Drop bucket
```sh
influx bucket delete --name observ
```