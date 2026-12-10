package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProrrogacaoLiExternalDTO", propOrder =
        {"prazo", "cpfAnuente", "dataProrrogacao"
        })

@XmlRootElement(name = "ProrrogacaoLiExternalDTO")
public class ProrrogacaoLiExternalDTO {

    @XmlElement(name = "prazo")
    @ApiModelProperty(value = "")
    private Integer prazo = null;

    @XmlElement(name = "cpfAnuente")
    @ApiModelProperty(value = "")
    private String cpfAnuente = null;

    @XmlElement(name = "dataProrrogacao")
    @ApiModelProperty(value = "")
    private String dataProrrogacao = null;

    /**
     * Get prazo
     *
     * @return prazo
     **/
    @JsonProperty("prazo")
    public Integer getPrazo() {
        return prazo;
    }

    public void setPrazo(Integer prazo) {
        this.prazo = prazo;
    }

    public ProrrogacaoLiExternalDTO prazo(Integer prazo) {
        this.prazo = prazo;
        return this;
    }

    /**
     * Get cpfAnuente
     *
     * @return cpfAnuente
     **/
    @JsonProperty("cpfAnuente")
    public String getCpfAnuente() {
        return cpfAnuente;
    }

    public void setCpfAnuente(String cpfAnuente) {
        this.cpfAnuente = cpfAnuente;
    }

    public ProrrogacaoLiExternalDTO cpfAnuente(String cpfAnuente) {
        this.cpfAnuente = cpfAnuente;
        return this;
    }

    /**
     * Get dataProrrogacao
     *
     * @return dataProrrogacao
     **/
    @JsonProperty("dataProrrogacao")
    public String getDataProrrogacao() {
        return dataProrrogacao;
    }

    public void setDataProrrogacao(String dataProrrogacao) {
        this.dataProrrogacao = dataProrrogacao;
    }

    public ProrrogacaoLiExternalDTO dataProrrogacao(String dataProrrogacao) {
        this.dataProrrogacao = dataProrrogacao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ProrrogacaoLiExternalDTO {\n" +
                "    prazo: " + toIndentedString(prazo) + "\n" +
                "    cpfAnuente: " + toIndentedString(cpfAnuente) + "\n" +
                "    dataProrrogacao: " + toIndentedString(dataProrrogacao) + "\n" +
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
