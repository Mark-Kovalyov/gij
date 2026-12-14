#!/bin/bash -v

kubectl delete statefulset influxdb -n observability
kubectl delete pvc influxdb-data-influxdb-0 -n observability
kubectl apply -f influxdb-kubernetes.yaml
kubectl rollout status statefulset/influxdb -n observability
