package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DadosDrawbackExternalDTO", propOrder =
        {"item", "sequencial", "quantidade", "valor"
        })

@XmlRootElement(name = "DadosDrawbackExternalDTO")
public class DadosDrawbackExternalDTO {

    @XmlElement(name = "item")
    @ApiModelProperty(value = "")
    private String item = null;

    @XmlElement(name = "sequencial")
    @ApiModelProperty(value = "")
    private String sequencial = null;

    @XmlElement(name = "quantidade")
    @ApiModelProperty(value = "")
    private Integer quantidade = null;

    @XmlElement(name = "valor")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valor = null;

    /**
     * Get item
     *
     * @return item
     **/
    @JsonProperty("item")
    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public DadosDrawbackExternalDTO item(String item) {
        this.item = item;
        return this;
    }

    /**
     * Get sequencial
     *
     * @return sequencial
     **/
    @JsonProperty("sequencial")
    public String getSequencial() {
        return sequencial;
    }

    public void setSequencial(String sequencial) {
        this.sequencial = sequencial;
    }

    public DadosDrawbackExternalDTO sequencial(String sequencial) {
        this.sequencial = sequencial;
        return this;
    }

    /**
     * Get quantidade
     *
     * @return quantidade
     **/
    @JsonProperty("quantidade")
    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public DadosDrawbackExternalDTO quantidade(Integer quantidade) {
        this.quantidade = quantidade;
        return this;
    }

    /**
     * Get valor
     *
     * @return valor
     **/
    @JsonProperty("valor")
    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public DadosDrawbackExternalDTO valor(BigDecimal valor) {
        this.valor = valor;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosDrawbackExternalDTO {\n" +
                "    item: " + toIndentedString(item) + "\n" +
                "    sequencial: " + toIndentedString(sequencial) + "\n" +
                "    quantidade: " + toIndentedString(quantidade) + "\n" +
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
