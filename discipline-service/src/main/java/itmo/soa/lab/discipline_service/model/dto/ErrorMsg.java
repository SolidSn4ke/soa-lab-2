package itmo.soa.lab.discipline_service.model.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;

@Getter
@Setter
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonRootName("ErrorMsg")
public class ErrorMsg {

    @JsonCreator
    public ErrorMsg() {}

    private String msg;
    private String timestamp;

    @JsonProperty("details")
    @JacksonXmlElementWrapper(localName = "details")
    @JacksonXmlProperty(localName = "detail")
    private List<String> details;
}
