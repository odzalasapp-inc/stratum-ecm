# Known issues

What is known in the current version, and what to do meanwhile. The
[open issues](https://github.com/odzalasapp-inc/stratum-ecm/issues) have the details of the others.

| Where | What happens | Meanwhile |
|---|---|---|
| NXQL Explain, from the Java code | Only the first text of a query built by concatenation is read | Paste the complete query in the NXQL console |
| Java tests on Windows | A Nuxeo test can fail because its command line is too long | Set **Shorten command line** in the run configuration of the test |
| Dev Stack with LTS 2025.29 | The server keeps its search on the repository and creates no index in OpenSearch | Use an earlier version of LTS 2025 to test the search index |
| Any IDE | The plugin asks for a restart after its installation or update | Restart the IDE |
