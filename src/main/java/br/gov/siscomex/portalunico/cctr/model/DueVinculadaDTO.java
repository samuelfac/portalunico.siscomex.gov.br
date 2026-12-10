package br.gov.siscomex.portalunico.cctr.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DueVinculadaDTO", propOrder =
        {"due", "urlConsulta"
        })

@XmlRootElement(name = "DueVinculadaDTO")
public class DueVinculadaDTO {

    @XmlElement(name = "due")
    @ApiModelProperty(value = "")
    private String due = null;

    @XmlElement(name = "urlConsulta")
    @ApiModelProperty(value = "")
    private String urlConsulta = null;

    /**
     * Get due
     *
     * @return due
     **/
    @JsonProperty("due")
    public String getDue() {
        return due;
    }

    public void setDue(String due) {
        this.due = due;
    }

    public DueVinculadaDTO due(String due) {
        this.due = due;
        return this;
    }

    /**
     * Get urlConsulta
     *
     * @return urlConsulta
     **/
    @JsonProperty("urlConsulta")
    public String getUrlConsulta() {
        return urlConsulta;
    }

    public void setUrlConsulta(String urlConsulta) {
        this.urlConsulta = urlConsulta;
    }

    public DueVinculadaDTO urlConsulta(String urlConsulta) {
        this.urlConsulta = urlConsulta;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DueVinculadaDTO {\n" +
                "    due: " + toIndentedString(due) + "\n" +
                "    urlConsulta: " + toIndentedString(urlConsulta) + "\n" +
                "}";
        return sb;
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private static String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
