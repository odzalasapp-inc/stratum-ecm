package com.acme.sample;

import static org.junit.Assert.assertEquals;

import javax.inject.Inject;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.nuxeo.ecm.automation.AutomationService;
import org.nuxeo.ecm.automation.OperationContext;
import org.nuxeo.ecm.automation.test.AutomationFeature;
import org.nuxeo.ecm.core.api.CoreSession;
import org.nuxeo.ecm.core.api.DocumentModel;
import org.nuxeo.runtime.test.runner.Deploy;
import org.nuxeo.runtime.test.runner.Features;
import org.nuxeo.runtime.test.runner.FeaturesRunner;

@RunWith(FeaturesRunner.class)
@Features(AutomationFeature.class)
@Deploy("com.acme.sample.acme-sample-core")
public class SampleBundleTest {

    @Inject
    protected CoreSession session;

    @Inject
    protected AutomationService automation;

    @Test
    public void listenerFillsTheNote() {
        assertEquals("Set by the listener", create().getPropertyValue("sd:note"));
    }

    @Test
    public void operationAddsOne() throws Exception {
        DocumentModel document = create();
        for (long expected = 1; expected <= 2; expected++) {
            try (OperationContext context = new OperationContext(session)) {
                context.setInput(document);
                document = (DocumentModel) automation.run(context, "Sample.Increment");
            }
            assertEquals(expected, document.getPropertyValue("sd:counter"));
        }
    }

    protected DocumentModel create() {
        return session.createDocument(session.createDocumentModel("/", "sample", "SampleDocument"));
    }
}
