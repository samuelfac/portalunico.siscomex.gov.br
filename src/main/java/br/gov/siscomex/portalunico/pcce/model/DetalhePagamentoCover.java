package br.gov.siscomex.portalunico.pcce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DetalhePagamentoCover", propOrder =
        {"codigoReceita", "descricaoTributo", "valor"
        })

@XmlRootElement(name = "DetalhePagamentoCover")
/**
 * Detalhamento de código de receita que compõe o pagamento
 **/
@ApiModel(description = "Detalhamento de código de receita que compõe o pagamento")
public class DetalhePagamentoCover {

    @XmlElement(name = "codigoReceita")
    @ApiModelProperty(example = "0086", value = "Código de receita do tributo")
    /**
     * Código de receita do tributo
     **/
    private String codigoReceita = null;

    @XmlElement(name = "descricaoTributo")
    @ApiModelProperty(example = "II - IMPORTACAO", value = "Descrição do código de receita")
    /**
     * Descrição do código de receita
     **/
    private String descricaoTributo = null;

    @XmlElement(name = "valor")
    @ApiModelProperty(example = "1500.0", value = "Valor do tributo (formato decimal com 2 casas)")
    @Valid
    /**
     * Valor do tributo (formato decimal com 2 casas)
     **/
    private BigDecimal valor = null;

    /**
     * Código de receita do tributo
     *
     * @return codigoReceita
     **/
    @JsonProperty("codigoReceita")
    public String getCodigoReceita() {
        return codigoReceita;
    }

    public void setCodigoReceita(String codigoReceita) {
        this.codigoReceita = codigoReceita;
    }

    public DetalhePagamentoCover codigoReceita(String codigoReceita) {
        this.codigoReceita = codigoReceita;
        return this;
    }

    /**
     * Descrição do código de receita
     *
     * @return descricaoTributo
     **/
    @JsonProperty("descricaoTributo")
    public String getDescricaoTributo() {
        return descricaoTributo;
    }

    public void setDescricaoTributo(String descricaoTributo) {
        this.descricaoTributo = descricaoTributo;
    }

    public DetalhePagamentoCover descricaoTributo(String descricaoTributo) {
        this.descricaoTributo = descricaoTributo;
        return this;
    }

    /**
     * Valor do tributo (formato decimal com 2 casas)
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

    public DetalhePagamentoCover valor(BigDecimal valor) {
        this.valor = valor;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DetalhePagamentoCover {\n" +
                "    codigoReceita: " + toIndentedString(codigoReceita) + "\n" +
                "    descricaoTributo: " + toIndentedString(descricaoTributo) + "\n" +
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
