# Collect diagnostics for a report

Everything is in **Nuxeo window | Help & Feedback**. The files stay on your machine; nothing is sent.

## Versions

**Report a problem on GitHub** opens an issue with the versions of the plugin and of the IDE already written. To give
more, copy these lines into your issue:

```text
Plugin: Stratum ECM Developer Pro 1.0.6
IDE: IntelliJ IDEA 2026.3 (IU-263.0000.00)
JVM: OpenJDK 64-Bit Server VM 25
OS: Windows 11 10.0 amd64
Memory: 4096 MB max
```

## The plugin does the wrong thing

1. Click **Start** next to **Flight recorder**.
2. Reproduce the problem.
3. Click **Stop**: the folder of the recording opens, with the log of the plugin.

## The IDE is slow or frozen

Click **Capture** next to **Thread dump** while it is slow.

## Before you attach a file

This repository is public. Open each file and remove the paths, addresses and names that belong to your company or your
customers. **Never attach a heap dump**: it holds the memory of the IDE, credentials included. If a file is needed but
cannot be shown, write to contact@odzalasapp.fr.
