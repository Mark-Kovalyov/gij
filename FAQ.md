# FAQ (public scope)

## Kind

- Secret
- ConfigMap
- Service
- Deployment
- PersistentVolumeClaim
- Namespace
- StatefulSet

## Reset password:

```sh
kubectl exec -n observability deploy/grafana -- grafana cli admin reset-admin-password '<new-password>'
```

### Where is phisical path for Influx database?

```sh
kubectl get pvc influxdb-data-influxdb-0 -n observability -o jsonpath='{.spec.volumeName}'; echo

Then:

kubectl get pv <PV_NAME> -o yaml
```

Look for spec.hostPath.path or spec.local.path

