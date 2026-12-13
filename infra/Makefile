dry-run:
	kubectl apply -f influxdb-kubernetes.yaml --dry-run=client
	kubectl apply -f grafana-kubernetes.yaml  --dry-run=client

create-namespaces:
	kubectl create namespace observability

dry-run-server:
	kubectl apply -f influxdb-kubernetes.yaml --dry-run=server
	kubectl apply -f grafana-kubernetes.yaml  --dry-run=server

apply:
	kubectl apply -f influxdb-kubernetes.yaml
	kubectl apply -f grafana-kubernetes.yaml

check-pods:
	kubectl get pods -n observability
	kubectl get svc -n observability
	kubectl get pvc -n observability