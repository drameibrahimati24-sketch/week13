#!/bin/sh
# ----------------------------------------------------------------------------
# Licensed to the Apache Software Foundation (ASF) under one
# or more contributor license agreements.
# Maven Wrapper Script for Unix/Mac
# ----------------------------------------------------------------------------

if [ -z "$JAVA_HOME" ] ; then
  JAVACMD=`which java`
else
  JAVACMD="$JAVA_HOME/bin/java"
fi

if [ ! -x "$JAVACMD" ] ; then
  echo "Error: JAVA_HOME is not defined correctly."
  exit 1
fi

MAVEN_PROJECTBASEDIR="$( cd "$(dirname "$0")" ; pwd -P )"
MAVEN_WRAPPER_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
MAVEN_WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"

# Download the maven-wrapper.jar if not present
if [ -r "$MAVEN_WRAPPER_JAR" ]; then
    if [ "$MVNW_VERBOSE" = true ]; then
        echo "Found $MAVEN_WRAPPER_JAR"
    fi
else
    DOWNLOAD_URL=$(grep distributionUrl "$MAVEN_WRAPPER_PROPERTIES" | sed 's/distributionUrl=//' | tr -d '\r\n')
    JAR_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"
    echo "Downloading $JAR_URL"
    if command -v curl > /dev/null; then
        curl -o "$MAVEN_WRAPPER_JAR" "$JAR_URL"
    elif command -v wget > /dev/null; then
        wget -O "$MAVEN_WRAPPER_JAR" "$JAR_URL"
    else
        echo "Error: neither wget nor curl is available. Cannot download Maven Wrapper."
        exit 1
    fi
fi

exec "$JAVACMD" \
  -classpath "$MAVEN_WRAPPER_JAR" \
  "-Dmaven.multiModuleProjectDirectory=$MAVEN_PROJECTBASEDIR" \
  org.apache.maven.wrapper.MavenWrapperMain "$@"
