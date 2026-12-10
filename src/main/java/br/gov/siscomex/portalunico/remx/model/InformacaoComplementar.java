package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InformacaoComplementar", propOrder =
        {"descricaoInformacaoComplementar"
        })

@XmlRootElement(name = "InformacaoComplementar")
public class InformacaoComplementar {

    @XmlElement(name = "descricaoInformacaoComplementar")
    @ApiModelProperty(example = "Informação adicional", value = "Descrição da informação complementar.")
    /**
     * Descrição da informação complementar.
     **/
    private String descricaoInformacaoComplementar = null;

    /**
     * Descrição da informação complementar.
     *
     * @return descricaoInformacaoComplementar
     **/
    @JsonProperty("descricaoInformacaoComplementar")
    public String getDescricaoInformacaoComplementar() {
        return descricaoInformacaoComplementar;
    }

    public void setDescricaoInformacaoComplementar(String descricaoInformacaoComplementar) {
        this.descricaoInformacaoComplementar = descricaoInformacaoComplementar;
    }

    public InformacaoComplementar descricaoInformacaoComplementar(String descricaoInformacaoComplementar) {
        this.descricaoInformacaoComplementar = descricaoInformacaoComplementar;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class InformacaoComplementar {\n" +
                "    descricaoInformacaoComplementar: " + toIndentedString(descricaoInformacaoComplementar) + "\n" +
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
