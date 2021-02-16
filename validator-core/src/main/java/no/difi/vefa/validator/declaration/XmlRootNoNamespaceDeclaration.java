package no.difi.vefa.validator.declaration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import javax.xml.bind.ValidationException;

import no.difi.vefa.validator.annotation.Type;
import no.difi.vefa.validator.api.Declaration;
import no.difi.vefa.validator.api.Expectation;
import no.difi.vefa.validator.lang.ValidatorException;
import no.difi.vefa.validator.util.StreamUtils;
import no.difi.vefa.validator.util.XmlUtils;
import org.kohsuke.MetaInfServices;

@Type("xml-root-no-namespace")
@MetaInfServices(Declaration.class)
public class XmlRootNoNamespaceDeclaration extends AbstractXmlDeclaration {

    @Override
    public boolean verify(byte[] content, List<String> parent) throws ValidatorException {
        String c = new String(content);
        return XmlUtils.extractRootNamespace(c) == null && XmlUtils.extractLocalName(c) != null;
    }

    @Override
    public List<String> detect(InputStream contentStream, List<String> parent) throws ValidatorException {

        try {
            byte[] content= StreamUtils.readAndReset(contentStream, 10*1024);
            String c = new String(content);
            return Collections.singletonList(XmlUtils.extractLocalName(c));
        } catch (IOException e) {
            new ValidationException("Couldn't detect XmlDeclaration", e);
        }

        return null;
    }

    @Override
    public Expectation expectations(byte[] content) throws ValidatorException {
        return null;
    }
}
