package itmo.soa.lab.discipline_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.dataformat.xml.XmlMapper;
import tools.jackson.dataformat.xml.XmlWriteFeature;

@Configuration
public class XmlConfig {

    @Bean
    public XmlMapper xmlMapper() {
        return XmlMapper.builder()
            .enable(XmlWriteFeature.WRITE_XML_DECLARATION)
            .build();
    }
}
