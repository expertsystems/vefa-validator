package no.difi.vefa.validator.declaration;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import com.google.common.io.ByteStreams;
import org.testng.Assert;
import org.testng.annotations.Test;

public class XmlRootNoNamespaceDeclarationTest {

    private XmlRootNoNamespaceDeclaration declaration = new XmlRootNoNamespaceDeclaration();

    @Test
    public void validFile() throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        try (InputStream inputStream = getClass().getResourceAsStream("/documents/root-no-namespace.xml")) {
            ByteStreams.copy(inputStream, byteArrayOutputStream);
        }

        Assert.assertTrue(declaration.verify(byteArrayOutputStream.toByteArray(), null));
    }

    @Test
    public void invalidFile() throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        try (InputStream inputStream = getClass().getResourceAsStream("/documents/peppol-bis-invoice-sbdh.xml")) {
            ByteStreams.copy(inputStream, byteArrayOutputStream);
        }

        Assert.assertFalse(declaration.verify(byteArrayOutputStream.toByteArray(), null));
    }
}
