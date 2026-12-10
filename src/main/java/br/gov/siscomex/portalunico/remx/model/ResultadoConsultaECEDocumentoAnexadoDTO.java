package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoConsultaECEDocumentoAnexadoDTO", propOrder =
        {"documentoAnexado"
        })

@XmlRootElement(name = "ResultadoConsultaECEDocumentoAnexadoDTO")
public class ResultadoConsultaECEDocumentoAnexadoDTO {

    @XmlElement(name = "documentoAnexado")
    @ApiModelProperty(value = "Indica se a remessa tem documento anexado ou não.")
    /**
     * Indica se a remessa tem documento anexado ou não.
     **/
    private String documentoAnexado = null;

    /**
     * Indica se a remessa tem documento anexado ou não.
     *
     * @return documentoAnexado
     **/
    @JsonProperty("documentoAnexado")
    public String getDocumentoAnexado() {
        return documentoAnexado;
    }

    public void setDocumentoAnexado(String documentoAnexado) {
        this.documentoAnexado = documentoAnexado;
    }

    public ResultadoConsultaECEDocumentoAnexadoDTO documentoAnexado(String documentoAnexado) {
        this.documentoAnexado = documentoAnexado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaECEDocumentoAnexadoDTO {\n" +
                "    documentoAnexado: " + toIndentedString(documentoAnexado) + "\n" +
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
