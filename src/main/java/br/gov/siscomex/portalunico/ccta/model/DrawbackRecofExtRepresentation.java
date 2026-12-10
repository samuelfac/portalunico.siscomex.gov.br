package br.gov.siscomex.portalunico.ccta.model;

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
@XmlType(name = "DrawbackRecofExtRepresentation", propOrder =
        {"pesoLiquidoTotal", "quantidadeTotalItens", "valorTotalMercadoriaLocalDescarga"
        })

@XmlRootElement(name = "DrawbackRecofExtRepresentation")
public class DrawbackRecofExtRepresentation {

    @XmlElement(name = "pesoLiquidoTotal")
    @ApiModelProperty(example = "105.478", value = "Peso líquido total dos itens")
    @Valid
    /**
     * Peso líquido total dos itens
     **/
    private BigDecimal pesoLiquidoTotal = null;

    @XmlElement(name = "quantidadeTotalItens")
    @ApiModelProperty(example = "5", value = "Quantidade total de itens")
    /**
     * Quantidade total de itens
     **/
    private Integer quantidadeTotalItens = null;

    @XmlElement(name = "valorTotalMercadoriaLocalDescarga")
    @ApiModelProperty(example = "5866.26", value = "Valor total da mercadoria no local de descarga")
    @Valid
    /**
     * Valor total da mercadoria no local de descarga
     **/
    private BigDecimal valorTotalMercadoriaLocalDescarga = null;

    /**
     * Peso líquido total dos itens
     *
     * @return pesoLiquidoTotal
     **/
    @JsonProperty("pesoLiquidoTotal")
    public BigDecimal getPesoLiquidoTotal() {
        return pesoLiquidoTotal;
    }

    public void setPesoLiquidoTotal(BigDecimal pesoLiquidoTotal) {
        this.pesoLiquidoTotal = pesoLiquidoTotal;
    }

    public DrawbackRecofExtRepresentation pesoLiquidoTotal(BigDecimal pesoLiquidoTotal) {
        this.pesoLiquidoTotal = pesoLiquidoTotal;
        return this;
    }

    /**
     * Quantidade total de itens
     *
     * @return quantidadeTotalItens
     **/
    @JsonProperty("quantidadeTotalItens")
    public Integer getQuantidadeTotalItens() {
        return quantidadeTotalItens;
    }

    public void setQuantidadeTotalItens(Integer quantidadeTotalItens) {
        this.quantidadeTotalItens = quantidadeTotalItens;
    }

    public DrawbackRecofExtRepresentation quantidadeTotalItens(Integer quantidadeTotalItens) {
        this.quantidadeTotalItens = quantidadeTotalItens;
        return this;
    }

    /**
     * Valor total da mercadoria no local de descarga
     *
     * @return valorTotalMercadoriaLocalDescarga
     **/
    @JsonProperty("valorTotalMercadoriaLocalDescarga")
    public BigDecimal getValorTotalMercadoriaLocalDescarga() {
        return valorTotalMercadoriaLocalDescarga;
    }

    public void setValorTotalMercadoriaLocalDescarga(BigDecimal valorTotalMercadoriaLocalDescarga) {
        this.valorTotalMercadoriaLocalDescarga = valorTotalMercadoriaLocalDescarga;
    }

    public DrawbackRecofExtRepresentation valorTotalMercadoriaLocalDescarga(BigDecimal valorTotalMercadoriaLocalDescarga) {
        this.valorTotalMercadoriaLocalDescarga = valorTotalMercadoriaLocalDescarga;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DrawbackRecofExtRepresentation {\n" +
                "    pesoLiquidoTotal: " + toIndentedString(pesoLiquidoTotal) + "\n" +
                "    quantidadeTotalItens: " + toIndentedString(quantidadeTotalItens) + "\n" +
                "    valorTotalMercadoriaLocalDescarga: " + toIndentedString(valorTotalMercadoriaLocalDescarga) + "\n" +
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
