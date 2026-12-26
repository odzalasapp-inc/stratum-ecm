# Contributing

Thank you for taking the time. The source code of the plugin is not public, so it takes no code contribution, but the
following help a lot.

## Report a bug

Use the [bug form](https://github.com/odzalasapp-inc/stratum-ecm/issues/new/choose). A report that can be reproduced is
fixed much sooner:

- the versions of the plugin, of the IDE and of Nuxeo: the plugin writes the first two for you in **Nuxeo window |
  Help & Feedback | Report a problem**;
- the steps, from an open project to the problem;
- a small example: a few lines of XML, Java, NXQL or HTML with invented names (`acme`, `contoso`).

## Never post

- customer or company names, documents, screenshots of a real application;
- passwords, tokens, a CLID, a `settings.xml` or a `nuxeo.conf` with its values;
- a heap dump: it holds the memory of the IDE. A log or a thread dump can hold paths and names: read it first.

A post that holds such data is edited or deleted. Change the password or the token at once if you posted one.

## Suggest a feature

Describe the need before the solution: what you do today, how often, and what is slow or risky. For a first idea, a
[discussion](https://github.com/odzalasapp-inc/stratum-ecm/discussions) is enough.

## Improve the documentation or the examples

Pull requests are welcome on `docs/` and `examples/`:

1. Fork the repository and create a branch.
2. Keep one subject for each pull request.
3. Say on which Nuxeo version you tried an example.

By sending an example you accept that it is published under the [MIT license](examples/LICENSE); by sending a
correction of the documentation you allow OdzalasApp Inc. (EI) to publish it with the documentation of the plugin.

## How issues are handled

| Label | Meaning |
|---|---|
| `needs triage` | Not read yet |
| `needs info` | A detail is missing; closed after 30 days without an answer |
| `confirmed` | Reproduced |
| `planned` | Accepted, for a later version |
| `fixed in next release` | Done, waits for the next version on the Marketplace |

Everyone here follows the [code of conduct](CODE_OF_CONDUCT.md).
