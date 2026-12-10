package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ChaveViagemGru", propOrder =
        {"identificacaoViagem"
        })

@XmlRootElement(name = "ChaveViagemGru")
public class ChaveViagemGru {

    @XmlElement(name = "identificacaoViagem")
    @ApiModelProperty(example = "XX099020200922MIA", value = "Número de identificação do manifesto<br/>Tamanho: 17")
    /**
     * Número de identificação do manifesto<br/>Tamanho: 17
     **/
    private String identificacaoViagem = null;

    /**
     * Número de identificação do manifesto&lt;br/&gt;Tamanho: 17
     *
     * @return identificacaoViagem
     **/
    @JsonProperty("identificacaoViagem")
    public String getIdentificacaoViagem() {
        return identificacaoViagem;
    }

    public void setIdentificacaoViagem(String identificacaoViagem) {
        this.identificacaoViagem = identificacaoViagem;
    }

    public ChaveViagemGru identificacaoViagem(String identificacaoViagem) {
        this.identificacaoViagem = identificacaoViagem;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ChaveViagemGru {\n" +
                "    identificacaoViagem: " + toIndentedString(identificacaoViagem) + "\n" +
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
