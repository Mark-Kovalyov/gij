# Grafana / Influx / Java  infrastructure (pub)

|Serv      |Port|Protocol|Purpose            |
|----------|----|--------|-------------------|
|Grafana	3000|HTTP    |Web UI and REST API
|InfluxDB	8086|HTTP    |Write/query API


## Status

- k3s - OK
- nodes: Control Plane OK
- pods (namespace=observability) (runs your application)
  - grafana-77555fbdf5-dpp44                  1/1     Running     3 (45m ago)    21h
  - influxdb-0                                1/1     Running     3 (45m ago)    22h
- svc: (provides stable network access to your application)
  - grafana    ClusterIP   10.43.127.166   <none>        3000/TCP   41h
  - influxdb   ClusterIP   10.43.165.105   <none>        8086/TCP   41h
- pvc (PersistentVolumeClaim) — provides persistent storage to your application.)
  - grafana-data               Bound    pvc-7a3cc9be-973a-450c-857a-bd4dc3b41c09   2Gi        RWO            local-path     <unset>                 41h
  - influxdb-data-influxdb-0   Bound    pvc-fefc8665-7380-4842-bebf-098191c02bd4   10Gi       RWO            local-path     <unset>                 22h
- access:
  ```
  nohup kubectl port-forward -n observability svc/influxdb 8086:8086 > /tmp/influxdb-port-forward.log 2>&1 < /dev/null &
  ```
  $ nc -zv localhost 8086
  Connection to localhost (127.0.0.1) 8086 port [tcp/*] succeeded!
  $ nc -zv localhost 3000
  nc: connect to localhost (127.0.0.1) port 3000 (tcp) failed: Connection refused
  ```

## Check the k3s status:

```sh
$ sudo systemctl status k3s --no-pager
[sudo: authenticate] Password:              
● k3s.service - Lightweight Kubernetes
     Loaded: loaded (/etc/systemd/system/k3s.service; enabled; preset: enabled)
    Drop-In: /etc/systemd/system/k3s.service.d
             └─override.conf
     Active: active (running) since Mon 2026-12-14 14:22:21 EET; 7min ago
 Invocation: cbd07a5bcafc40c182214b28c79202d1
       Docs: https://k3s.io
   Main PID: 7131 (k3s-server)
      Tasks: 150
     Memory: 897.7M (peak: 900.5M)
        CPU: 1min 14.535s
     CGroup: /system.slice/k3s.service


$ sudo k3s kubectl get nodes -o wide
NAME     STATUS   ROLES           AGE    VERSION        INTERNAL-IP     EXTERNAL-IP   OS-IMAGE             KERNEL-VERSION             CONTAINER-RUNTIME
forest   Ready    control-plane   2d2h   v1.37.3+k3s1   192.168.0.200   <none>        Ubuntu 26.04.1 LTS   7.0.0-48-generic (amd64)   containerd://2.3.7-k3s1


$ sudo k3s kubectl get pods -A
NAMESPACE       NAME                                      READY   STATUS      RESTARTS        AGE
kube-system     coredns-b665f9f77-k8jlp                   1/1     Running     6 (8m54s ago)   2d2h
kube-system     helm-install-gateway-api-crd-hcsh8        0/1     Completed   0               2d2h
kube-system     helm-install-traefik-crd-p7sws            0/1     Completed   0               2d2h
kube-system     helm-install-traefik-pzfn4                0/1     Completed   1 (2d2h ago)    2d2h
kube-system     local-path-provisioner-56c6584955-r4q4z   1/1     Running     4 (8m54s ago)   2d2h
kube-system     metrics-server-7ff696777f-g6bqh           1/1     Running     6 (8m54s ago)   2d2h
kube-system     svclb-traefik-0ce8ee7b-j584j              2/2     Running     8 (8m54s ago)   2d2h
kube-system     traefik-587fc9b5d6-bkfrr                  1/1     Running     6 (8m54s ago)   2d2h
observability   grafana-5b594bb56-bzjlf                   1/1     Running     2 (8m54s ago)   18h
observability   influxdb-0                                1/1     Running     2 (8m54s ago)   19h
```

## Check current status:

### Pods:
```sh
kubectl get pods -n observability

$ kubectl get pods -n observability
NAME                      READY   STATUS    RESTARTS   AGE
grafana-5b594bb56-bzjlf   1/1     Running   0          17m
influxdb-0                1/1     Running   0          41m
```

### SVC:
```sh
$ kubectl get svc -n observability
NAME       TYPE        CLUSTER-IP      EXTERNAL-IP   PORT(S)    AGE
grafana    ClusterIP   10.43.127.166   <none>        3000/TCP   18h
influxdb   ClusterIP   10.43.165.105   <none>        8086/TCP   18h
```

### PVC:
```sh
$ kubectl get pvc -n observability
NAME                       STATUS   VOLUME                                     CAPACITY   ACCESS MODES   STORAGECLASS   VOLUMEATTRIBUTESCLASS   AGE
grafana-data               Bound    pvc-7a3cc9be-973a-450c-857a-bd4dc3b41c09   2Gi        RWO            local-path     <unset>                 18h
influxdb-data-influxdb-0   Bound    pvc-590b761d-075c-45b0-b576-699fc4b949ec   10Gi       RWO            local-path     <unset>                 18h
```

## Start port forwarding:
```
nohup kubectl port-forward -n observability svc/influxdb 8086:8086 > /tmp/influxdb-port-forward.log 2>&1 < /dev/null &
nohup kubectl port-forward -n observability svc/grafana  3000:3000 > /tmp/grafana-port-forward.log 2>&1 < /dev/null &

```

## Influx:

### Check logs:
```sh
kubectl logs -n observability statefulset/influxdb -f
2026-12-14T12:44:14.269550399Z	info	found existing boltdb file, skipping setup wrapper	{"system": "docker", "bolt_path": "/var/lib/influxdb2/influxd.bolt"}
2026-12-14T12:44:14.345744201Z	info	found existing boltdb file, skipping setup wrapper	{"system": "docker", "bolt_path": "/var/lib/influxdb2/influxd.bolt"}
```

### Where is phisical path for Influx database?

```
kubectl get pvc influxdb-data-influxdb-0 -n observability -o jsonpath='{.spec.volumeName}'; echo

Then:

kubectl get pv <PV_NAME> -o yaml
```

Look for spec.hostPath.path or spec.local.path