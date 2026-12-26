# acme-full: Studio, Java and Web UI together, with tests

A Studio project and a Java bundle that work together, and the package that installs both.

```text
acme-full
├── pom.xml                  parent of the Maven modules
├── acme-studio              Studio project: Modeler, Designer, tests
│   ├── application.xml      target LTS and packages (Web UI)
│   ├── studio/.metadata     type SampleDocument, chain, event handler
│   ├── studio/resources     Web UI layouts, button, icon, translations
│   └── src                  tests of the model (test) and of Web UI (it)
├── acme-full-core           Java bundle: operations, listener, test
├── acme-full-package        Marketplace package: the bundle and the Studio project
└── .run                     run configurations of the three test classes
```

## What it does

1. You create a **Sample Document** in a folder of Web UI.
2. The Java listener `SampleNoteListener` fills its note (Java uses the Studio type).
3. The event handler of Studio runs the chain `AC_SampleDocument_Increment`, which calls the Java operation
   `Sample.Increment`: the counter becomes 1 (Studio calls Java).
4. The button **Incremented by the Java operation** adds 1 each time.

## Open it

1. Install the plugin, then open the folder in IntelliJ IDEA with JDK 17.
2. In the notification **Nuxeo Project Detected**, click **Configure now**.
3. Run **Studio Build acme-studio**: it tests the Studio project and installs it in the local Maven repository.
4. Reload the Maven project. **Before step 3, Maven reports `com.acme.full:acme-studio` as missing: this is expected.**

## Build and test

| To | Do |
|---|---|
| Test the Studio model | Run **Studio Build acme-studio** (`AcmeStudioStudioTest`) |
| Test the Java code | Run `TestSampleOperation`, or `mvn test` at the root |
| Make the package | `mvn package` at the root: `acme-full-package/target/acme-full-package-1.0.0-SNAPSHOT.zip` |
| See it run | Add a **Server Local** configuration, select the package in **Project Packages**, start, open `http://localhost:8080/nuxeo` |
| Test Web UI | With the server started, run `AcmeStudioWebUiIT` (Playwright), or check the Web UI tests in the Studio Build |

The three test classes have a run configuration in the list of the IDE. It passes the classpath in a file (**Shorten
command line: @argfile**): Nuxeo tests have hundreds of libraries, too many for the command line of Windows. Set the same
option on the test configurations you add.

The two test classes of the Studio project were written by **Nuxeo | Studio | Generate Studio Tests** (Pro). They are
plain JUnit: running them needs no license.

## Where to look first

- `acme-full-core/src/main/java/com/acme/full/SampleIncrement.java`, then **Find Usages**: the chain of Studio is there.
- The **Modeler** tab of the **Nuxeo** window: the type, its schema and its chain.
- `studio/resources/nuxeo.war/ui/document/sampledocument`: the five layouts, with completion of the fields.
