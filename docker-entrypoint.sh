#!/bin/sh
set -eu

case "${DB_URL:-}" in
  postgresql://*|postgres://*)
    DB_CONNECTION="${DB_URL#*://}"
    DB_CONNECTION="${DB_CONNECTION#*@}"
    DB_URL="jdbc:postgresql://${DB_CONNECTION}"
    export DB_URL
    ;;
esac

exec java -Dspring.profiles.active="${SPRING_PROFILES_ACTIVE:-prod}" -jar /app/app.jar
