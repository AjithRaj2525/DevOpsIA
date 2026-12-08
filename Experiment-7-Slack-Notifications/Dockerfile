
FROM docker:cli

RUN apk add --no-cache curl

ENTRYPOINT ["/bin/sh", "-c"]

CMD ["docker events --filter type=container --format '{{.Action}}: {{.Actor.Attributes.name}}' | while IFS= read -r event; do curl -sS -X POST -H 'Content-type: application/json' --data \"{\\\"text\\\":\\\"Docker container event: ${event}\\\"}\" \"$SLACK_WEBHOOK_URL\"; done"]
