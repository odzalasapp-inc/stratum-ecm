package com.acme.sample;

import org.nuxeo.ecm.core.api.DocumentModel;
import org.nuxeo.ecm.core.event.Event;
import org.nuxeo.ecm.core.event.EventListener;
import org.nuxeo.ecm.core.event.impl.DocumentEventContext;

/** Fills sd:note of a SampleDocument before it is created. */
public class SampleNoteListener implements EventListener {

    @Override
    public void handleEvent(Event event) {
        if (!(event.getContext() instanceof DocumentEventContext)) {
            return;
        }
        DocumentModel document = ((DocumentEventContext) event.getContext()).getSourceDocument();
        if (document != null && "SampleDocument".equals(document.getType())) {
            document.setPropertyValue("sd:note", "Set by the listener");
        }
    }
}
