#!/bin/bash -v

kubectl rollout restart statefulset/influxdb deployment/grafana -n observability

sleep 3

nohup kubectl port-forward -n observability svc/influxdb 8086:8086 > /tmp/influxdb-port-forward.log 2>&1 < /dev/null &
