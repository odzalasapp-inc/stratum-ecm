# acme-java: a Java bundle and its package, without Studio

A Maven project: a Nuxeo bundle and the Marketplace package that installs it. No Studio project, no test.

```text
acme-java
├── pom.xml                parent, on org.nuxeo:nuxeo-parent
├── acme-java-core         the bundle
│   └── src/main
│       ├── java           SampleIncrement (operation), SampleNoteListener (listener)
│       └── resources
│           ├── META-INF   MANIFEST.MF: name of the bundle and its contributions
│           ├── OSGI-INF   the contributions: type, operation, listener
│           └── schemas    sampledocument.xsd
└── acme-java-package      the package to install on a server
```

## What it does

- The type `SampleDocument` has a counter and a note (schema `sampledocument`, prefix `sd`).
- The listener fills `sd:note` before the creation of a document of this type.
- The operation `Sample.Increment` adds 1 to `sd:counter`.

## Open it

Open the folder in IntelliJ IDEA with JDK 17; Maven imports it. With the plugin, the contributions, the classes and the
operations are completed and checked.

## Build and run

```bash
mvn package
```

The package is `acme-java-package/target/acme-java-package-1.0.0-SNAPSHOT.zip`. With a **Server Local** configuration, select
it in **Project Packages** and start. Then create a document and call the operation, with your own user:

```bash
curl -u <user> -H "Content-Type: application/json" \
  -d '{"entity-type": "document", "type": "SampleDocument", "name": "sample", "properties": {"dc:title": "Sample"}}' \
  http://localhost:8080/nuxeo/api/v1/path/default-domain/workspaces

curl -u <user> -H "Content-Type: application/json" \
  -d '{"input": "/default-domain/workspaces/sample", "params": {}}' \
  http://localhost:8080/nuxeo/api/v1/automation/Sample.Increment
```

## Add to it

**Nuxeo | Generate** writes a service, a listener, an operation or a test and adds it to the manifest and to the `pom.xml`.
[acme-full](../acme-full/README.md) shows the same code with a Studio project and tests.
