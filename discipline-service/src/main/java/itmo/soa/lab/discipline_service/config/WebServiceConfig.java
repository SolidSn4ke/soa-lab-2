package itmo.soa.lab.discipline_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;

@Configuration(proxyBeanMethods = false)
public class WebServiceConfig {

    @Bean
    public DefaultWsdl11Definition disciplineScema(
        SimpleXsdSchema disciplineXsd
    ) {
        DefaultWsdl11Definition wsdl11Definition =
            new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("LabworkPort");
        wsdl11Definition.setLocationUri("/services");
        wsdl11Definition.setTargetNamespace(
            "http://soa.lab/discipline_service"
        );
        wsdl11Definition.setSchema(disciplineXsd);
        return wsdl11Definition;
    }
}
