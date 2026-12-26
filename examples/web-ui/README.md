# Web UI: a layout and a button

| File | Role |
|---|---|
| [nuxeo-sampledocument-edit-layout.html](nuxeo-sampledocument-edit-layout.html) | The edit form of the type `SampleDocument` |
| [acme-custom-bundle.html](acme-custom-bundle.html) | A button on the pages of a `SampleDocument`, that runs the operation `Sample.Increment` |

They use the type and the operation of the [java-bundle](../java-bundle/README.md) example.

## Use them

- In a Studio project, put the layout in `studio/resources/nuxeo.war/ui/document/sampledocument/`, and the content of the
  second file in `studio/resources/nuxeo.war/ui/nuxeo-<project>-custom-bundle.html`.
- Add the label `label.menu.counter` to the `messages.json` of the project.

These files follow the samples the project wizard of the plugin writes.

## With the plugin

- The elements, attributes and document fields are completed at the version of your Web UI.
- A generated layout for each type, and the translations as a table.
- Pro: checks with quick fixes, preview, breakpoints in the browser, elements that a later Web UI removes.
