package com.acme.full;

import org.nuxeo.ecm.automation.core.Constants;
import org.nuxeo.ecm.automation.core.annotations.Context;
import org.nuxeo.ecm.automation.core.annotations.Operation;
import org.nuxeo.ecm.automation.core.annotations.OperationMethod;
import org.nuxeo.ecm.core.api.CoreSession;
import org.nuxeo.ecm.core.api.DocumentModel;

/**
 * Called by the chain AC_SampleDocument_Increment of the Studio project (Studio calls Java): adds 1 to sd:counter of the
 * SampleDocument and saves it.
 */
@Operation(id = "Sample.Increment", category = Constants.CAT_DOCUMENT, label = "Sample Increment",
        description = "Adds 1 to sd:counter of the document (sample of the Studio + Maven project).")
public class SampleIncrement {

    @Context
    protected CoreSession session;

    @OperationMethod
    public DocumentModel run(DocumentModel document) {
        Number counter = (Number) document.getPropertyValue("sd:counter");
        document.setPropertyValue("sd:counter", counter == null ? 1L : counter.longValue() + 1);
        return session.saveDocument(document);
    }
}
