init:
	kubectl apply -f influxdb2-grafana-kubernetes.yaml

check-pods:
	kubectl get pods -n observability
	kubectl get svc -n observability
	kubectl get pvc -n observability