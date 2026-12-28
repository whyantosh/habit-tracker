#!/usr/bin/env bash
set -euo pipefail
url="http://127.0.0.1:${APP_PORT:-8080}"
request() {
  echo "curl $*" >&2
  curl -fsS "$@" | tee /dev/stderr
  echo >&2
}
echo 'docker compose up -d --wait --build'
docker compose up -d --wait --build
docker compose ps
before=$(request "$url/progress" | jq .completed)
habit=$(request --json '{"name":"Read 10 pages","completedToday":false}' "$url/habits")
id=$(jq -er .id <<< "$habit")
request "$url/advice" >/dev/null
request -X PUT --json '{"name":"Read 10 pages","completedToday":true}' "$url/habits/$id" >/dev/null
request "$url/progress" | jq -e --argjson n "$before" '.completed == $n + 1' >/dev/null
request "$url/advice" | jq -e '.remaining >= 0' >/dev/null
docker compose logs --tail 8 advice progress habits
echo 'docker compose down && docker compose up -d --wait'
docker compose down
docker compose up -d --wait
docker compose ps
request "$url/habits/$id" | jq -e --argjson id "$id" '.id == $id and .completedToday and .name == "Read 10 pages"' >/dev/null
echo 'PASS: habit preserved after container recreation'
