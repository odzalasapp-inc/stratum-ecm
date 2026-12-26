package com.acme.full;

import static org.junit.Assert.assertEquals;

import java.util.Map;

import javax.inject.Inject;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.nuxeo.ecm.automation.AutomationService;
import org.nuxeo.ecm.automation.OperationContext;
import org.nuxeo.ecm.automation.OperationException;
import org.nuxeo.ecm.automation.test.AutomationFeature;
import org.nuxeo.ecm.core.api.CoreSession;
import org.nuxeo.ecm.core.api.DocumentModel;
import org.nuxeo.ecm.core.test.DefaultRepositoryInit;
import org.nuxeo.ecm.core.test.annotations.RepositoryConfig;
import org.nuxeo.runtime.test.runner.Deploy;
import org.nuxeo.runtime.test.runner.Features;
import org.nuxeo.runtime.test.runner.FeaturesRunner;

@RunWith(FeaturesRunner.class)
@Features(AutomationFeature.class)
@RepositoryConfig(init = DefaultRepositoryInit.class)
@Deploy("com.acme.full.acme-full-core")
public class TestSampleOperation {

    @Inject
    protected CoreSession session;

    @Inject
    protected AutomationService automationService;

    @Test
    public void shouldReturnTheRootDocument() throws OperationException {
        DocumentModel doc = (DocumentModel) automationService.run(new OperationContext(session), SampleOperation.ID);
        assertEquals("/", doc.getPathAsString());
    }

    @Test
    public void shouldReturnTheDocumentOfThePath() throws OperationException {
        String path = "/default-domain";
        DocumentModel doc = (DocumentModel) automationService.run(new OperationContext(session), SampleOperation.ID, Map.of("path", path));
        assertEquals(path, doc.getPathAsString());
    }
}
