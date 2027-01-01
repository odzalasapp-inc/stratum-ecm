# First steps

## 1. Install

**Settings | Plugins | Marketplace**, search for `Stratum ECM Developer Pro`, **Install**, then restart the IDE if asked.
It works with IntelliJ IDEA and WebStorm, 2025.3 to 2026.3.

## 2. Open or create a project

- **An existing project**: open its root folder, the one that holds the `pom.xml` or the Studio project. The **Nuxeo**
  menu and the **Nuxeo** window appear.
- **An example**: copy one of the three [example projects](../examples/README.md) and open it.
- **A new project**: **File | New | Project**, then **Nuxeo**. A Studio project, a Maven project or both, with samples if
  you want them. No Nuxeo Connect account is needed.

## 3. Link your Studio project (optional)

Add your Nuxeo Connect account in **Settings | Tools | Stratum ECM | Accounts**; the token stays in the password safe of the
IDE. The plugin then clones the Studio project, and its document types, schemas, chains and page providers are known in
your Java code, your queries and your layouts.

## 4. Start a server

In IntelliJ IDEA, add a **Server Local** run configuration. **Download…** gets a Nuxeo server; the LTS versions need
your Nuxeo customer credentials. **Server Remote** connects to a server that already runs.

## 5. Try the Pro features (optional)

**Help | Register** starts the free trial. Without a license, the free part keeps working, with no time limit.

Next: the [example projects](../examples/README.md), or the [user guide](https://stratum.odzalasapp.fr/docs/user-guide.html).
