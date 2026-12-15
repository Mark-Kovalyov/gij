#!/bin/bash -v

NAMESPACE=observability

kubectl rollout restart statefulset/influxdb deployment/grafana -n $NAMESPACE

sleep 3

nohup kubectl port-forward -n $NAMESPACE svc/influxdb 8086:8086 > /tmp/influxdb-port-forward.log 2>&1 < /dev/null &
nohup kubectl port-forward -n $NAMESPACE svc/grafana  3000:3000 > /tmp/grafana-port-forward.log 2>&1  < /dev/null &