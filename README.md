<p align="center"><img src="assets/logo.svg" width="96" alt="Stratum ECM Developer Pro logo"></p>

# Stratum ECM Developer Pro: Nuxeo tools for IntelliJ IDEA and WebStorm

[![Marketplace version](https://img.shields.io/jetbrains/plugin/v/36515?label=Marketplace)](https://plugins.jetbrains.com/plugin/36515-stratum-ecm-developer-pro)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/36515)](https://plugins.jetbrains.com/plugin/36515-stratum-ecm-developer-pro)
[![Documentation](https://img.shields.io/badge/docs-stratum.odzalasapp.fr-blue)](https://stratum.odzalasapp.fr)

A plugin for JetBrains IDEs that brings the work on a **Nuxeo Platform** application into one place: the Studio
project, the Java code, the Web UI layouts, the server and its data. It complements Nuxeo Studio and the Nuxeo tools.

**[Install](https://plugins.jetbrains.com/plugin/36515-stratum-ecm-developer-pro)** ·
**[Documentation](https://stratum.odzalasapp.fr/docs/)** ·
**[Demo video (4 min 30)](https://youtu.be/cXVNwGgBco8)** ·
**[Report a bug](https://github.com/odzalasapp-inc/stratum-ecm/issues/new/choose)** ·
**[Ask a question](https://github.com/odzalasapp-inc/stratum-ecm/discussions)**

![Impact: what a change of the Studio project breaks in the Java code, the queries and the layouts](assets/impact.png)

## What this repository is for

The source code of the plugin is not public. This repository is the public place for:

- [issues](https://github.com/odzalasapp-inc/stratum-ecm/issues): bugs, compatibility with a Nuxeo version, feature
  requests;
- [discussions](https://github.com/odzalasapp-inc/stratum-ecm/discussions): questions, ideas, what you do with it;
- a short [documentation](docs/README.md), with the known issues; the complete guide is on
  [the site](https://stratum.odzalasapp.fr/docs/);
- three [example projects](examples/README.md) to open in an IDE, under the MIT license;
- the [changelog](CHANGELOG.md).

## Install

In the IDE: **Settings | Plugins | Marketplace**, search for `Stratum ECM`, then **Install** and restart. Open a Nuxeo
project and look for the **Nuxeo** menu and the **Nuxeo** window. The [first steps](docs/getting-started.md) take a few
minutes.

| | Supported |
|---|---|
| IDE | IntelliJ IDEA and WebStorm, 2025.3 to 2026.3 |
| Nuxeo | LTS 2021, 2023 and 2025 |
| System | Windows, macOS, Linux |

The Java, Maven and server run configurations need IntelliJ IDEA.

## Features

| | Free | Pro |
|---|:---:|:---:|
| Studio projects: clone, configuration, packages synchronized with `application.xml` | ✓ | ✓ |
| Completion and documentation of Web UI, Polymer, OSGi contributions and Automation | ✓ | ✓ |
| Project wizard and code generators, without the Nuxeo CLI | ✓ | ✓ |
| Server Local, Server Remote and Studio Build run configurations | ✓ | ✓ |
| Studio, Modeler and Designer views, translations | ✓ | ✓ |
| Impact and Map of a Studio project, workflows as a graph | | ✓ |
| NXQL console and Explain, documents, permission simulator | | ✓ |
| Java, Web UI and test inspections with quick fixes | | ✓ |
| Dev Stack with Docker, automatic hot deploy, structured logs | | ✓ |
| LTS migration: inspections, notes and report | | ✓ |
| Tools of the Studio project for AI assistants (MCP) | | ✓ |

The free part has no time limit. The Pro features have a free trial, started from the IDE. The
[licensing page](https://stratum.odzalasapp.fr/docs/licensing.html) has the complete list.

| Workflow as a graph | NXQL console |
|---|---|
| ![A Studio workflow shown as a graph in the IDE](assets/workflow.png) | ![The NXQL console with its results](assets/nxql.png) |

## Get help

| You want to | Go to |
|---|---|
| Report a bug | [New issue](https://github.com/odzalasapp-inc/stratum-ecm/issues/new/choose) |
| Ask how to do something | [Discussions](https://github.com/odzalasapp-inc/stratum-ecm/discussions) |
| Report a vulnerability | [Security policy](SECURITY.md), never a public issue |
| Ask about a license or an invoice | [Support](SUPPORT.md) |

Never post customer data, passwords, tokens or heap dumps here: this repository is public.

## Privacy

The plugin sends no data to its publisher and has no telemetry. See the
[privacy statement](https://stratum.odzalasapp.fr/legal/privacy/).

## License

The texts and images are © OdzalasApp Inc. (EI), all rights reserved; the [examples](examples) are under the MIT
license. The plugin is under its own End User License Agreement. See [LICENSE](LICENSE).

Nuxeo is a trademark of Hyland Software. IntelliJ IDEA, WebStorm and JetBrains are trademarks of JetBrains s.r.o.
Stratum ECM Developer Pro is not affiliated with or endorsed by Hyland or JetBrains.
