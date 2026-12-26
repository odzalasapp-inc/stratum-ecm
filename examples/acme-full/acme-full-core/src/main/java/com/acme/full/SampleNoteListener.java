package com.acme.full;

import org.nuxeo.ecm.core.api.DocumentModel;
import org.nuxeo.ecm.core.event.Event;
import org.nuxeo.ecm.core.event.EventContext;
import org.nuxeo.ecm.core.event.EventListener;
import org.nuxeo.ecm.core.event.impl.DocumentEventContext;

/**
 * Listens to aboutToCreate (Java works on the Studio model): fills sd:note of a SampleDocument, the document
 * type of the Studio project, before it is created.
 */
public class SampleNoteListener implements EventListener {

    @Override
    public void handleEvent(Event event) {
        EventContext context = event.getContext();
        if (!(context instanceof DocumentEventContext)) {
            return;
        }
        DocumentModel document = ((DocumentEventContext) context).getSourceDocument();
        if (document != null && "SampleDocument".equals(document.getType())) {
            document.setPropertyValue("sd:note", "Set by the Java listener");
        }
    }
}
