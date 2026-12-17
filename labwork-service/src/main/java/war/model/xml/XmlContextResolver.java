package war.model.xml;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.ext.ContextResolver;
import jakarta.ws.rs.ext.Provider;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.ValidationEvent;

@Provider
@Produces({ MediaType.APPLICATION_XML, MediaType.TEXT_XML, "application/*+xml" })
public class XmlContextResolver implements ContextResolver<JAXBContext> {
    private final ConcurrentMap<Class<?>, JAXBContext> contexts = new ConcurrentHashMap<>();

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
                    return marshaller;
                }

                @Override
                public Unmarshaller createUnmarshaller() throws JAXBException {
                    Unmarshaller unmarshaller = delegate.createUnmarshaller();
                    unmarshaller.setEventHandler(event -> event.getSeverity() == ValidationEvent.WARNING);
                    return unmarshaller;
                }
            };
        } catch (JAXBException exception) {
            throw new IllegalStateException("Could not create JAXB context for " + type.getName(), exception);
        }
    }
}
