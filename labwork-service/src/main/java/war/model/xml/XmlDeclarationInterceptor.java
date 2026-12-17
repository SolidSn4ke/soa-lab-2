package war.model.xml;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.WriterInterceptor;
import jakarta.ws.rs.ext.WriterInterceptorContext;

@Provider
public class XmlDeclarationInterceptor implements WriterInterceptor {
    private static final byte[] DECLARATION = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
            .getBytes(StandardCharsets.UTF_8);

    @Override
    public void aroundWriteTo(WriterInterceptorContext context) throws IOException {
        MediaType type = context.getMediaType();
        if (type != null && (type.getSubtype().equalsIgnoreCase("xml")
                || type.getSubtype().toLowerCase(java.util.Locale.ROOT).endsWith("+xml"))) {
            context.setMediaType(type.withCharset(StandardCharsets.UTF_8.name()));
            context.getHeaders().remove(HttpHeaders.CONTENT_LENGTH);
            context.getOutputStream().write(DECLARATION);
        }
        context.proceed();
    }
}
