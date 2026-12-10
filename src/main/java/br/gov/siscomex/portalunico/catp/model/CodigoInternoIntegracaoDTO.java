package br.gov.siscomex.portalunico.catp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CodigoInternoIntegracaoDTO", propOrder =
        {"codigoInterno"
        })

@XmlRootElement(name = "CodigoInternoIntegracaoDTO")
public class CodigoInternoIntegracaoDTO {

    @XmlElement(name = "codigoInterno")
    @ApiModelProperty(example = "COD_123", value = "Código interno do produto do Exportador/Importador<br>Tamanho: 60")
    /**
     * Código interno do produto do Exportador/Importador<br>Tamanho: 60
     **/
    private String codigoInterno = null;

    /**
     * Código interno do produto do Exportador/Importador&lt;br&gt;Tamanho: 60
     *
     * @return codigoInterno
     **/
    @JsonProperty("codigoInterno")
    public String getCodigoInterno() {
        return codigoInterno;
    }

    public void setCodigoInterno(String codigoInterno) {
        this.codigoInterno = codigoInterno;
    }

    public CodigoInternoIntegracaoDTO codigoInterno(String codigoInterno) {
        this.codigoInterno = codigoInterno;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CodigoInternoIntegracaoDTO {\n" +
                "    codigoInterno: " + toIndentedString(codigoInterno) + "\n" +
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
