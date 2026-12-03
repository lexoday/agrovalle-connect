#!/bin/sh
set -eu

case "${DB_URL:-}" in
  postgresql://*)
    DB_URL="jdbc:${DB_URL}"
    export DB_URL
    ;;
  postgres://*)
    DB_URL="jdbc:postgresql://${DB_URL#postgres://}"
    export DB_URL
    ;;
esac

exec java -Dspring.profiles.active="${SPRING_PROFILES_ACTIVE:-prod}" -jar /app/app.jar
