package itmo.soa.lab.discipline_service.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.ResolvableType;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverters;
import org.springframework.http.converter.xml.JacksonXmlHttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// @Configuration
// public class XmlResponseConfig implements WebMvcConfigurer {
//     @Override
//     public void configureMessageConverters(HttpMessageConverters.ServerBuilder builder) {
//         builder.withXmlConverter(new XmlResponseConverter());
//     }

//     static class XmlResponseConverter extends JacksonXmlHttpMessageConverter {
//         private static final byte[] DECLARATION = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
//                 .getBytes(StandardCharsets.UTF_8);

//         @Override
//         protected void writeInternal(Object value, ResolvableType type, HttpOutputMessage outputMessage,
//                 Map<String, Object> hints) throws IOException {
//             MediaType contentType = outputMessage.getHeaders().getContentType();
//             outputMessage.getHeaders().setContentType(new MediaType(
//                     contentType != null ? contentType : MediaType.APPLICATION_XML, StandardCharsets.UTF_8));
//             outputMessage.getHeaders().remove(HttpHeaders.CONTENT_LENGTH);
//             outputMessage.getBody().write(DECLARATION);
//             super.writeInternal(value, type, outputMessage, hints);
//         }
//     }
// }
