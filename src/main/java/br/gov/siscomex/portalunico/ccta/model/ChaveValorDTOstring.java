package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ChaveValorDTOstring", propOrder =
        {"chave", "enumeracao", "valor"
        })

@XmlRootElement(name = "ChaveValorDTOstring")
public class ChaveValorDTOstring {

    @XmlElement(name = "chave")
    @ApiModelProperty(value = "")
    private String chave = null;

    @XmlElement(name = "enumeracao")
    @ApiModelProperty(value = "")
    private String enumeracao = null;

    @XmlElement(name = "valor")
    @ApiModelProperty(value = "")
    private String valor = null;

    /**
     * Get chave
     *
     * @return chave
     **/
    @JsonProperty("chave")
    public String getChave() {
        return chave;
    }

    public void setChave(String chave) {
        this.chave = chave;
    }

    public ChaveValorDTOstring chave(String chave) {
        this.chave = chave;
        return this;
    }

    /**
     * Get enumeracao
     *
     * @return enumeracao
     **/
    @JsonProperty("enumeracao")
    public String getEnumeracao() {
        return enumeracao;
    }

    public void setEnumeracao(String enumeracao) {
        this.enumeracao = enumeracao;
    }

    public ChaveValorDTOstring enumeracao(String enumeracao) {
        this.enumeracao = enumeracao;
        return this;
    }

    /**
     * Get valor
     *
     * @return valor
     **/
    @JsonProperty("valor")
    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public ChaveValorDTOstring valor(String valor) {
        this.valor = valor;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ChaveValorDTOstring {\n" +
                "    chave: " + toIndentedString(chave) + "\n" +
                "    enumeracao: " + toIndentedString(enumeracao) + "\n" +
                "    valor: " + toIndentedString(valor) + "\n" +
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
