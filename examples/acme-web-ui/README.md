# acme-web-ui: a Studio project with its Web UI, without Java

The files of a Nuxeo Studio project, as Studio keeps them in Git. No Java, no test.

```text
acme-web-ui
├── application.xml                              target LTS and packages (Web UI)
├── studio/.metadata
│   ├── SampleDocument.doc.xml                   the type: a counter and a note
│   └── AC_SampleDocument_Increment.ops.xml      the chain that adds 1 to the counter
└── studio/resources
    ├── i18n                                     labels in English and French
    └── nuxeo.war/ui
        ├── document/sampledocument              create, edit, import, view and metadata layouts
        ├── images/doctypes                      the icon of the type
        ├── nuxeo-acme-web-ui-bundle.html        bundle written by Studio
        └── nuxeo-acme-web-ui-custom-bundle.html the button that runs the chain
```

## Open it

1. Install the plugin, then open the folder in IntelliJ IDEA or WebStorm.
2. In the notification **Nuxeo Project Detected**, click **Configure now**. The plugin downloads the Web UI of this version,
   without an account.
3. Open a layout: the elements, their attributes and the fields of the document are completed.

## Try

- Add a field in a layout: type `<nuxeo-`, then `document.properties.sd:`.
- Open the **Designer** tab of the **Nuxeo** window: the layouts of the type; **Translations** shows both languages.
- Change the label of the button in `studio/resources/i18n/messages.json`.

## See it run

In IntelliJ IDEA with JDK 17, **Studio Build acme-web-ui** writes the package `target/acme-web-ui-0.0.0-SNAPSHOT.zip`. A
**Server Local** configuration installs it with Web UI. Create a **Sample Document** in a folder: the button **Add 1 to the
counter** is on its page.

To work with Nuxeo Studio online, push these files to the Git repository of your own Studio project: rename the two
`nuxeo-acme-web-ui-*` files with its id.
