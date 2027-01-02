#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
root="$PWD/.offline"
home="$root/apache-maven-3.9.11"
archive=apache-maven-3.9.11-bin.tar.gz
sha=bcfe4fe305c962ace56ac7b5fc7a08b87d5abd8b7e89027ab251069faebee516b0ded8961445d6d91ec1985dfe30f8153268843c89aa392733d1a3ec956c9978
if [[ "$(uname)" == Darwin ]] && [[ -z "${JAVA_HOME:-}" ]]; then
  export JAVA_HOME="$(/usr/libexec/java_home -v 21 2>/dev/null || true)"
  if [[ -z "$JAVA_HOME" && -x "/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home/bin/javac" ]]; then
    export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
  fi
fi
if [[ -n "${JAVA_HOME:-}" ]]; then export PATH="$JAVA_HOME/bin:$PATH"; fi
if ! javac -version 2>&1 | grep -Eq '^javac 21([.]|$)'; then
  echo 'Set JAVA_HOME to a full JDK 21 and retry.' >&2
  exit 2
fi
mkdir -p "$root"
build() {
  "$home/bin/mvn" -B -ntp -Dmaven.repo.local="$root/repository" "$@"
}
case "${1:-check}" in
  prepare)
    if [[ ! -x "$home/bin/mvn" ]]; then
      curl -fL --retry 4 "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.11/$archive" -o "$root/$archive"
      (cd "$root"; echo "$sha  $archive" | shasum -a 512 -c -; tar -xzf "$archive")
    fi
    build clean install
    ;;
  check) ;;
  mvn) shift; build -o "$@"; exit ;;
  *) echo 'Usage: bash offline.sh prepare | check | mvn <goals>' >&2; exit 2 ;;
esac
[[ -x "$home/bin/mvn" ]] || { echo 'Extract the cache or run bash offline.sh prepare while online.' >&2; exit 1; }
build -o clean install
echo "OFFLINE BUILD PASSED"
