NAMESPACE=observability

dry-run:
	kubectl apply -f influxdb-kubernetes.yaml --dry-run=client
	kubectl apply -f grafana-kubernetes.yaml  --dry-run=client

create-namespaces:
	kubectl create namespace $(NAMESPACE)

dry-run-server:
	kubectl apply -f influxdb-kubernetes.yaml --dry-run=server
	kubectl apply -f grafana-kubernetes.yaml  --dry-run=server

apply: apply-inf apply-gra

apply-inf:
	kubectl apply -f influxdb-kubernetes.yaml
	
apply-gra:
	kubectl apply -f grafana-kubernetes.yaml
	
check-all:
	kubectl get pods -n $(NAMESPACE)
	kubectl get svc -n $(NAMESPACE)
	kubectl get pvc -n $(NAMESPACE)

run-port-forward:
	nohup kubectl port-forward -n $(NAMESPACE) svc/influxdb 8086:8086 > /tmp/influxdb-port-forward.log 2>&1 < /dev/null &
	nohup kubectl port-forward -n $(NAMESPACE) svc/grafana  3000:3000 > /tmp/grafana-port-forward.log 2>&1  < /dev/null &

create-secrets:
	kubectl create secret generic monitoring-credentials \
		--namespace $(NAMESPACE) \
		--from-literal=influxdb-admin-username="*******************" \
		--from-literal=influxdb-admin-password="***" \
		--from-literal=influxdb-admin-token="**********" \
		--dry-run=client -o yaml | kubectl apply -f -
	kubectl create secret generic grafana-credentials \
		--namespace $(NAMESPACE) \
		--from-literal=grafana-admin-user="********************" \
		--from-literal=grafana-admin-password="*************************" \
		--dry-run=client -o yaml | kubectl apply -f -
