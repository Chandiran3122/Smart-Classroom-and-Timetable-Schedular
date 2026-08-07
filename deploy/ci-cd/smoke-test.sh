#!/usr/bin/env bash
# ===========================================================
# Smart Scheduler – Kubernetes Smoke Test Suite
# Validates that all services are running and healthy
# ===========================================================
set -euo pipefail

NAMESPACE="smart-scheduler-prod"
TIMEOUT=120

echo "============================================================"
echo "   Smart Scheduler – Kubernetes Smoke Tests"
echo "   Namespace: ${NAMESPACE}"
echo "============================================================"

PASS=0
FAIL=0

run_test() {
  local test_name="$1"
  local cmd="$2"
  echo -n "  [TEST] ${test_name} ... "
  if eval "${cmd}" > /dev/null 2>&1; then
    echo "PASS"
    ((PASS++))
  else
    echo "FAIL"
    ((FAIL++))
  fi
}

echo ""
echo "── Namespaces ─────────────────────────────────────────"
run_test "Namespace 'smart-scheduler-prod' exists" \
  "kubectl get namespace ${NAMESPACE}"

echo ""
echo "── Deployments ────────────────────────────────────────"
run_test "Backend deployment is available" \
  "kubectl rollout status deployment/backend -n ${NAMESPACE} --timeout=${TIMEOUT}s"
run_test "Frontend deployment is available" \
  "kubectl rollout status deployment/frontend -n ${NAMESPACE} --timeout=${TIMEOUT}s"

echo ""
echo "── StatefulSets ───────────────────────────────────────"
run_test "MySQL StatefulSet is ready" \
  "kubectl rollout status statefulset/mysql -n ${NAMESPACE} --timeout=${TIMEOUT}s"
run_test "Redis StatefulSet is ready" \
  "kubectl rollout status statefulset/redis -n ${NAMESPACE} --timeout=${TIMEOUT}s"
run_test "RabbitMQ StatefulSet is ready" \
  "kubectl rollout status statefulset/rabbitmq -n ${NAMESPACE} --timeout=${TIMEOUT}s"

echo ""
echo "── Services ───────────────────────────────────────────"
run_test "Backend Service exists" \
  "kubectl get service backend -n ${NAMESPACE}"
run_test "Frontend Service exists" \
  "kubectl get service frontend -n ${NAMESPACE}"
run_test "MySQL Service exists" \
  "kubectl get service mysql -n ${NAMESPACE}"
run_test "Redis Service exists" \
  "kubectl get service redis -n ${NAMESPACE}"

echo ""
echo "── Pods Health ────────────────────────────────────────"
run_test "All backend pods are Running" \
  "kubectl get pods -l app=backend -n ${NAMESPACE} | grep -q Running"
run_test "All frontend pods are Running" \
  "kubectl get pods -l app=frontend -n ${NAMESPACE} | grep -q Running"

echo ""
echo "── Actuator Health ────────────────────────────────────"
BACKEND_POD=$(kubectl get pod -l app=backend -n ${NAMESPACE} -o jsonpath='{.items[0].metadata.name}')
if [ -n "${BACKEND_POD}" ]; then
  run_test "Backend actuator /health returns UP" \
    "kubectl exec ${BACKEND_POD} -n ${NAMESPACE} -- curl -sf http://localhost:8080/actuator/health | grep -q UP"
fi

echo ""
echo "── HPA ────────────────────────────────────────────────"
run_test "Backend HPA is configured" \
  "kubectl get hpa backend-hpa -n ${NAMESPACE}"

echo ""
echo "── PVCs ───────────────────────────────────────────────"
run_test "MySQL PVC is Bound" \
  "kubectl get pvc mysql-pvc -n ${NAMESPACE} | grep -q Bound"
run_test "Redis PVC is Bound" \
  "kubectl get pvc redis-pvc -n ${NAMESPACE} | grep -q Bound"

echo ""
echo "============================================================"
echo "  Results: ${PASS} PASSED | ${FAIL} FAILED"
echo "============================================================"

if [ "${FAIL}" -gt 0 ]; then
  echo "  ✗ Smoke tests FAILED. Investigate the failing tests above."
  exit 1
else
  echo "  ✓ All smoke tests PASSED."
  exit 0
fi
