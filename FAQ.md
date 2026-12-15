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
