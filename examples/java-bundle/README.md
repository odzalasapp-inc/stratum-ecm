# A Nuxeo bundle: type, operation, listener, tests

| File | Role |
|---|---|
| `schemas/sampledocument.xsd`, `OSGI-INF/sample-core-types-contrib.xml` | The schema `sampledocument` (prefix `sd`) and the type `SampleDocument` |
| `SampleIncrement.java`, `OSGI-INF/sample-operation-contrib.xml` | The operation `Sample.Increment`: adds 1 to `sd:counter` |
| `SampleNoteListener.java`, `OSGI-INF/sample-listener-contrib.xml` | A listener that fills `sd:note` before the creation |
| `META-INF/MANIFEST.MF` | The name of the bundle and its list of contributions |
| `SampleBundleTest.java` | Deploys the bundle and checks both |

## Use it

Copy `src` into a Maven module whose parent is `org.nuxeo:nuxeo-parent`, with these dependencies:

```xml
<dependency>
  <groupId>org.nuxeo.ecm.automation</groupId>
  <artifactId>nuxeo-automation-core</artifactId>
</dependency>
<dependency>
  <groupId>org.nuxeo.ecm.automation</groupId>
  <artifactId>nuxeo-automation-test</artifactId>
  <scope>test</scope>
</dependency>
```

Then run `mvn test`. The tests were run on Nuxeo 2023.58 and 2025.31.

On LTS 2025, replace `javax.inject.Inject` with `jakarta.inject.Inject` in `SampleBundleTest.java`; nothing else changes.

On a running server, the operation answers at:

```bash
curl -u <user> -H "Content-Type: application/json" \
  -d '{"input": "/default-domain/workspaces/sample", "params": {}}' \
  http://localhost:8080/nuxeo/api/v1/automation/Sample.Increment
```

## With the plugin

- **Nuxeo | Generate** writes an operation, a listener or a contribution, and adds it to the manifest.
- The ids of the contributions, the classes and the operations are completed; a manifest entry without its file is
  reported.
- Pro: a schema prefix or a field that does not exist is reported in the Java code; the `@Deploy` of the tests are
  checked.
