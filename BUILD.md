# Build

Prerequisites:

- JDK 27
- JavaFX 27
- Maven 3.9.+

```shell script
export JAVA_HOME=/path/to/jdk27
mvn clean verify
```

# Run

```shell
mvn exec:exec@run
```

# Binary Distribution

Download and unpack [JavaFX JMODs distribution](https://jdk.java.net/javafx27/).

```shell
export JAVAFX_JMODS=/path/to/javafx-jmods-27
```

## OS X and MS Windows

```shell
mvn -DskipTests=true clean verify jpackage:jpackage
```

```target/dist``` directory will contain an installation package.

## Linux

```shell
mvn -DskipTests=true clean verify jpackage:jpackage assembly:single
```

```target``` directory will contain tarboll named as `sapper-${project.version}-linux-x86_64.tar.gz` with the folowing
structure:

```text
sapper-${project.version}/
├── sapper.sh
├── bin/
└── lib/
```
