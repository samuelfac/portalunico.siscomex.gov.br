package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProcessoAnuenteExternalDTO", propOrder =
        {"orgaoAnuente", "numeroProcesso"
        })

@XmlRootElement(name = "ProcessoAnuenteExternalDTO")
public class ProcessoAnuenteExternalDTO {

    @XmlElement(name = "orgaoAnuente")
    @ApiModelProperty(value = "")
    private String orgaoAnuente = null;

    @XmlElement(name = "numeroProcesso")
    @ApiModelProperty(value = "")
    private String numeroProcesso = null;

    /**
     * Get orgaoAnuente
     *
     * @return orgaoAnuente
     **/
    @JsonProperty("orgaoAnuente")
    public String getOrgaoAnuente() {
        return orgaoAnuente;
    }

    public void setOrgaoAnuente(String orgaoAnuente) {
        this.orgaoAnuente = orgaoAnuente;
    }

    public ProcessoAnuenteExternalDTO orgaoAnuente(String orgaoAnuente) {
        this.orgaoAnuente = orgaoAnuente;
        return this;
    }

    /**
     * Get numeroProcesso
     *
     * @return numeroProcesso
     **/
    @JsonProperty("numeroProcesso")
    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }

    public ProcessoAnuenteExternalDTO numeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ProcessoAnuenteExternalDTO {\n" +
                "    orgaoAnuente: " + toIndentedString(orgaoAnuente) + "\n" +
                "    numeroProcesso: " + toIndentedString(numeroProcesso) + "\n" +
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
