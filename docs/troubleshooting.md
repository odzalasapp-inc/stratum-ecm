# Troubleshooting

The most common problems. The [complete page](https://stratum.odzalasapp.fr/docs/troubleshooting.html) is on the site.

| Problem | What to do |
|---|---|
| Hot Reload or Synchronize Front-End Files is missing | They need IntelliJ IDEA with its Maven plugin, and a **Server Local** configuration. WebStorm does not have them. |
| Hot Reload fails | Select **Hot reload (SDK mode)** in the **Startup/Connection** tab of Server Local, choose the packages in **Project Packages**, then restart the server. |
| Hot Reload worked, a Java class keeps its old code | A standard JVM replaces the body of a method, not an added method or field. Restart the server. |
| The JRE of Server Local is refused | LTS 2025 runs on Java 21, LTS 2023 on 17, LTS 2021 on 11 to 14. Leave the **JRE** field empty: the plugin chooses. |
| An LTS server cannot be downloaded | Enter your Nuxeo customer credentials in **Settings \| Tools \| Nuxeo \| Maven**. They are not those of Nuxeo Connect. |
| Maven does not resolve the Nuxeo dependencies | Read the **Nuxeo Maven** notification: it names the cause and offers its fix. |
| CORS errors in the browser | Check **CORS origins** in the run configuration, then restart the server. |
| Generated files do not appear | **File \| Reload All from Disk**, and check that the open folder is the root of the project. |
| JavaScript is only colored, without completion | The analysis of JavaScript needs IntelliJ IDEA Ultimate or WebStorm. The plugin has a basic mode elsewhere. |
| A Pro feature does nothing | Start the trial or activate a license in **Help \| Register**. |
| Behind a proxy | The plugin uses the proxy of the IDE: **Settings \| Appearance & Behavior \| System Settings \| HTTP Proxy**. |

Still stuck? [Collect the diagnostics](diagnostics.md), then
[open an issue](https://github.com/odzalasapp-inc/stratum-ecm/issues/new/choose).
