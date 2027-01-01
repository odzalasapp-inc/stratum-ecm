# Changelog

What changed in each version of the plugin. The same notes are on
[JetBrains Marketplace](https://plugins.jetbrains.com/plugin/36515-stratum-ecm-developer-pro/versions).

## 1.0.6 (January 2027)

Nuxeo names, Web UI functions and searches that LTS 2025 ignores: checks that say what the server says.

- **Nuxeo schemas**: the 71 schemas the server declares are known, for the LTS of the project (2021, 2023 or 2025).
  `uid:uid`, `aud:duration` or `nt:name` are no longer reported as unknown in Java, Web UI and NXQL.
- **Schemas of the connected server**: after a call to a server, the completion and the checks know its schemas, those
  of its packages too.
- **NXQL**: the system properties of the server are complete, and a name that Nuxeo refuses in a query has a clear
  message, with the name to use.
- **Search mapping of LTS 2025**: a mapping written for LTS 2023, which LTS 2025 ignores, is reported in the project and
  on the dependency of the `pom.xml` whose jar holds it.
- **Web UI navigation**: Ctrl+Click opens the schema of a property, a vocabulary and the functions of `observers`; Find
  Usages and Rename of a Polymer function include its template.
- **Polymer**: the functions called by name (`on-*`, bindings, `observer`, `computed`) are no longer grayed out as unused.
- **Settings**: the pages are under **Settings | Tools | Stratum ECM**, instead of **Nuxeo**. Your settings do not change.
- **Help & Feedback**: a problem opens a prefilled GitHub issue, and ideas go to the GitHub discussions.
- **Pro options**: **Streams** and **Enhanced HotSwap** of Server Local need a license or a trial, as documented. Without
  one, the Pro options of the forms are off, and their saved value comes back with the license.
- After several days of use, a notification asks once for a rating, and once more a month later if you do not answer.
  Nothing is sent.
- Fixed: Nuxeo tests started on Windows ("Command line is too long"); server libraries in the packages of **New
  Project** and **Package Module…**; links that opened the wrong settings page; message of an unfinished MVEL
  expression.

## 1.0.5 (December 2026)

Read a Studio workflow as a graph, and know what to test after a Studio change, why a query is slow and why a user
cannot see a document.

- **Workflow** (Pro), a tab of **Studio**: a workflow as a graph, read only, with the task, variables, chains and
  conditions of each node, its MVEL checked, a comparison of two versions, and the open tasks of the connected server.
  The workflows Nuxeo ships are listed too. Mermaid and SVG export.
- **Impact** (Pro): **Tests to run** lists the test classes concerned by a Studio change, with the reason of each.
- **NXQL Explain** (Pro): where a query runs, what it costs or forgets, and the query of the search index.
- **Permission Simulator** (Pro): every permission of a user on a document, granted or denied and why, and what if an
  entry were added or removed. Read only.
- **Streams** (Pro), a tab of **Nuxeo Health**: streams and consumers with their lag, and the bulk commands.
- **Map** (Pro): links in right angles, one line for the links to a same box, the box pointed at and its neighbours
  brought forward.
- **Dev Stack** (Pro): Nuxeo alone for a quick test, without a database or a search service to start.
- **JavaScript and CSS without the plugins of the IDE**: the scripts and styles of the Web UI files are colored and
  their unclosed strings, comments and brackets reported, in IntelliJ IDEA without a subscription.
- **AI context file**: **Nuxeo > Generate AI Context File…** writes `AGENTS.md` for AI coding assistants.
- The Nuxeo window follows the UI guidelines of the IDE more closely: empty tabs that say what to do, **Copy** in the
  menu of a right click, one line under each bar of actions.

## 1.0.4 (December 2026)

Check a Studio project before you deliver it: what a change breaks in the project, and a map of its features.

- **Impact** (Pro): compare two versions of the Studio project and see every place that still uses an old name, in Java,
  NXQL, layouts, contributions and labels; rename everywhere with a preview, export the report.
- **Map** (Pro): the Studio project as a diagram, from the document types to the vocabularies; Mermaid and SVG export.
- **Nuxeo tools for AI assistants** (Pro): read-only tools in the MCP server of the IDE, so that an assistant uses the
  real names of your Studio project. Off by default, chosen for each project.
- The **Studio** tab has three tabs: Application, Impact and Map.
- **Migration** (Pro): starts on the LTS of the project, notes up to Nuxeo 2025.28 and 2023.56, with their date.
- Fixed: the list of Marketplace packages of a Dev Stack without a Studio project never loaded; findings of the former
  versions kept in Migration; a "null" group in the preview of a Studio rename.

## 1.0 (December 2026)

First stable release of Stratum ECM Developer Pro, for IntelliJ IDEA and WebStorm 2025.3 to 2026.3.

### Free
- No Nuxeo CLI, no Node.js: New Project wizard (Studio, Maven or both, with samples), native generators (operation,
  service, listener, enricher, adapter, contribution, test, bundle and package modules), Link to Studio Project.
- Nuxeo Connect accounts in the IDE password safe; Studio projects cloned and configured, packages synchronized
  with `application.xml` and downloaded in the background.
- Web UI front end at the version of the project, without an account; Polymer and Web UI completion, quick
  documentation and navigation; OSGi, Automation, NXQL and `nuxeo.conf` support.
- Nuxeo window: Studio, Designer and Translations tabs; Studio Build of the packages; a Studio project embedded as
  a Maven dependency, linked read-only from your accounts, read from its Maven jar when its repository cannot be
  reached.
- Server Local run configuration: LTS servers downloaded with your Nuxeo customer credentials, Project Packages,
  CLID, CORS open to every origin by default, debugging and automatic reload of changed classes; Hot Reload of the
  selected packages (Java and Studio) and front-end sync (IntelliJ IDEA). Server Remote run configuration: debugging
  of a Nuxeo server from its URL.
- Nuxeo Health: the packages really deployed on the server, with their version and state, against those of the run.
- Every request through the HTTP proxy of the IDE; errors reported from the IDE error dialog through the JetBrains
  Marketplace; native interface.

### Pro (free trial from Help | Register)
- Modeler of the Studio schemas, document types and vocabularies; Studio ↔ Java synchronization, rename and
  constants; Studio tests and Studio Release.
- Polymer linter rules as inspections, Lint of the Web UI files, Java code, Studio Modeler and Designer or whole project, Web UI migration check, preview and debugging.
- Nuxeo Java inspections and quick fixes; test deployments assistance, report and minimization.
- Dev Stack (a production-like Nuxeo environment with Docker), automatic hot deploy, Nuxeo Logs, Enhanced HotSwap,
  Automation breakpoints.
- Server tools: Dev Tools, NXQL console, Documents, Playground, Admin Console; assisted LTS migration.
- Pro features marked with a PRO badge, offering the trial without blocking anything else.

### Privacy
- No data sent to the vendor, no telemetry; the license is checked by the IDE.

