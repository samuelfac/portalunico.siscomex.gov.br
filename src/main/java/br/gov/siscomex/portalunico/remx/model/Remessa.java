package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Remessa", propOrder =
        {"numeroRemessa", "codigoSituacaoRemessa"
        })

@XmlRootElement(name = "Remessa")
public class Remessa {

    @XmlElement(name = "numeroRemessa")
    @ApiModelProperty(example = "123456789012345678", value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "codigoSituacaoRemessa")
    @ApiModelProperty(example = "18", value = "Código da situação da remessa. O código da situação é composto por 2 dígitos.")
    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     **/
    private String codigoSituacaoRemessa = null;

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public Remessa numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     *
     * @return codigoSituacaoRemessa
     **/
    @JsonProperty("codigoSituacaoRemessa")
    public String getCodigoSituacaoRemessa() {
        return codigoSituacaoRemessa;
    }

    public void setCodigoSituacaoRemessa(String codigoSituacaoRemessa) {
        this.codigoSituacaoRemessa = codigoSituacaoRemessa;
    }

    public Remessa codigoSituacaoRemessa(String codigoSituacaoRemessa) {
        this.codigoSituacaoRemessa = codigoSituacaoRemessa;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Remessa {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    codigoSituacaoRemessa: " + toIndentedString(codigoSituacaoRemessa) + "\n" +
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
