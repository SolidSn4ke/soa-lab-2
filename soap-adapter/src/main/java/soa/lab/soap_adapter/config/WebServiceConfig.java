package soa.lab.soap_adapter.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import soa.lab.soap_adapter.service.DisciplineClient;

@Configuration
public class WebServiceConfig {

    @Value("${discipline.service.url}")
    String url;

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("soa.lab.soap_adapter.model.dto");
        return marshaller;
    }

    @Bean
    public DisciplineClient countryClient(Jaxb2Marshaller marshaller) {
        DisciplineClient client = new DisciplineClient();
        client.setDefaultUri(url);
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }
}
