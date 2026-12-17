package war.model.xml;

import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.ext.ContextResolver;
import jakarta.ws.rs.ext.Provider;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Provider
@Produces({ MediaType.APPLICATION_XML })
public class XmlContextResolver implements ContextResolver<JAXBContext> {

    private final ConcurrentMap<Class<?>, JAXBContext> contexts =
        new ConcurrentHashMap<>();

    @Override
    public JAXBContext getContext(Class<?> type) {
        return contexts.computeIfAbsent(type, this::createContext);
    }

    private JAXBContext createContext(Class<?> type) {
        try {
            JAXBContext delegate = JAXBContext.newInstance(type);
            return new JAXBContext() {
                @Override
                public Marshaller createMarshaller() throws JAXBException {
                    Marshaller marshaller = delegate.createMarshaller();
                    marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);
                    marshaller.setProperty(
                        Marshaller.JAXB_ENCODING,
                        StandardCharsets.UTF_8.name()
                    );
                    marshaller.setProperty(
                        "org.glassfish.jaxb.xmlHeaders",
                        String.format(
                            "<?xml version=\"1.0\" encoding=\"%s\"?>",
                            StandardCharsets.UTF_8.name()
                        )
                    );
                    return marshaller;
                }

                @Override
                public Unmarshaller createUnmarshaller() throws JAXBException {
                    return delegate.createUnmarshaller();
                }
            };
        } catch (JAXBException exception) {
            throw new IllegalStateException(
                "Could not create JAXB context for " + type.getName(),
                exception
            );
        }
    }
}
