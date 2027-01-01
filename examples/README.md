# Example projects

Three complete projects to open in an IDE. They are written by the **New Project** wizard of the plugin: what you see here
is what **File | New | Project | Nuxeo** gives you.

| Project | Open it in | What it holds | Tests |
|---|---|---|---|
| [acme-full](acme-full/README.md) | IntelliJ IDEA | A Studio project (types, chain, Web UI layouts), a Java bundle and the package that installs both | JUnit and Playwright |
| [acme-web-ui](acme-web-ui/README.md) | IntelliJ IDEA or WebStorm | A Studio project alone: a type, a chain, Web UI layouts, a button, translations | No |
| [acme-java](acme-java/README.md) | IntelliJ IDEA | A Java bundle alone and its package: a type, an operation, a listener | No |

## Get one

Clone the repository, then copy the folder you want **out of it** and open the copy:

```bash
git clone https://github.com/odzalasapp-inc/stratum-ecm.git
cp -r stratum-ecm/examples/acme-full my-project
```

Keep the name of a Studio folder (`acme-studio`, `acme-web-ui`): it is the id of the Studio project, used in its files.

## What you need

| | acme-full | acme-web-ui | acme-java |
|---|:---:|:---:|:---:|
| [Stratum ECM Developer Pro](https://plugins.jetbrains.com/plugin/36515-stratum-ecm-developer-pro), free | ✓ | ✓ | optional |
| JDK 17 | ✓ | to build | ✓ |
| Nuxeo customer credentials for Maven | ✓ | to build | ✓ |
| Nuxeo Connect account | no | no | no |

The LTS versions of Nuxeo are only in the private Maven repository of Hyland. Enter your customer credentials in
**Settings | Tools | Stratum ECM | Maven**: the plugin writes them for Maven. Without them, the projects open and their files can
be read and edited, but Maven cannot build them.

## Another Nuxeo version

The projects target **LTS 2023** (`nuxeo-parent` 2023.58.6). For LTS 2025:

1. in `pom.xml`, set the version of `nuxeo-parent` and `nuxeo.target.version` (`2025.0`);
2. in `application.xml`, set `lts-2025.0` and the `nuxeo-web-ui` version of this LTS;
3. use JDK 21, and `jakarta.inject.Inject` instead of `javax.inject.Inject` in the tests.

Or create the same project with the wizard: it asks for the LTS and writes the right versions.

These examples are under the [MIT license](LICENSE). Names are invented. To send yours, read
[CONTRIBUTING](../CONTRIBUTING.md).
