package br.gov.siscomex.portalunico.dimp.model;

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
@XmlType(name = "SefazValorMercadoriaCover", propOrder =
        {"valorMercadoria", "valorFreteRateado", "valorSeguroRateado", "valorAduaneiro", "taxaUtilizacaoRateada", "afrmmRateado", "tumRateada"
        })

@XmlRootElement(name = "SefazValorMercadoriaCover")
/**
 * Valores da mercadoria
 **/
@ApiModel(description = "Valores da mercadoria")
public class SefazValorMercadoriaCover {

    @XmlElement(name = "valorMercadoria")
    @ApiModelProperty(example = "3806.5", value = "Valor da mercadoria no local de embarque.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor da mercadoria no local de embarque.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorMercadoria = null;

    @XmlElement(name = "valorFreteRateado")
    @ApiModelProperty(example = "380.65", value = "Valor do frete em reais (rateado).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor do frete em reais (rateado).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorFreteRateado = null;

    @XmlElement(name = "valorSeguroRateado")
    @ApiModelProperty(example = "380.65", value = "Valor do seguro em reais (rateado).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor do seguro em reais (rateado).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorSeguroRateado = null;

    @XmlElement(name = "valorAduaneiro")
    @ApiModelProperty(example = "4567.8", value = "Valor aduaneiro em reais (VMDL).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor aduaneiro em reais (VMDL).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAduaneiro = null;

    @XmlElement(name = "taxaUtilizacaoRateada")
    @ApiModelProperty(example = "100.12", value = "Parcela do valor da taxa de utilização da Duimp que foi rateada para este item.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Parcela do valor da taxa de utilização da Duimp que foi rateada para este item.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal taxaUtilizacaoRateada = null;

    @XmlElement(name = "afrmmRateado")
    @ApiModelProperty(example = "100.12", value = "Parcela do valor do AFRMM da Duimp que foi rateada para este item, quando existir.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Parcela do valor do AFRMM da Duimp que foi rateada para este item, quando existir.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal afrmmRateado = null;

    @XmlElement(name = "tumRateada")
    @ApiModelProperty(example = "100.12", value = "Parcela do valor da taxa de utilização do Mercante (TUM) que foi rateada para este item.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Parcela do valor da taxa de utilização do Mercante (TUM) que foi rateada para este item.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal tumRateada = null;

    /**
     * Valor da mercadoria no local de embarque.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorMercadoria
     **/
    @JsonProperty("valorMercadoria")
    public BigDecimal getValorMercadoria() {
        return valorMercadoria;
    }

    public void setValorMercadoria(BigDecimal valorMercadoria) {
        this.valorMercadoria = valorMercadoria;
    }

    public SefazValorMercadoriaCover valorMercadoria(BigDecimal valorMercadoria) {
        this.valorMercadoria = valorMercadoria;
        return this;
    }

    /**
     * Valor do frete em reais (rateado).&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorFreteRateado
     **/
    @JsonProperty("valorFreteRateado")
    public BigDecimal getValorFreteRateado() {
        return valorFreteRateado;
    }

    public void setValorFreteRateado(BigDecimal valorFreteRateado) {
        this.valorFreteRateado = valorFreteRateado;
    }

    public SefazValorMercadoriaCover valorFreteRateado(BigDecimal valorFreteRateado) {
        this.valorFreteRateado = valorFreteRateado;
        return this;
    }

    /**
     * Valor do seguro em reais (rateado).&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorSeguroRateado
     **/
    @JsonProperty("valorSeguroRateado")
    public BigDecimal getValorSeguroRateado() {
        return valorSeguroRateado;
    }

    public void setValorSeguroRateado(BigDecimal valorSeguroRateado) {
        this.valorSeguroRateado = valorSeguroRateado;
    }

    public SefazValorMercadoriaCover valorSeguroRateado(BigDecimal valorSeguroRateado) {
        this.valorSeguroRateado = valorSeguroRateado;
        return this;
    }

    /**
     * Valor aduaneiro em reais (VMDL).&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorAduaneiro
     **/
    @JsonProperty("valorAduaneiro")
    public BigDecimal getValorAduaneiro() {
        return valorAduaneiro;
    }

    public void setValorAduaneiro(BigDecimal valorAduaneiro) {
        this.valorAduaneiro = valorAduaneiro;
    }

    public SefazValorMercadoriaCover valorAduaneiro(BigDecimal valorAduaneiro) {
        this.valorAduaneiro = valorAduaneiro;
        return this;
    }

    /**
     * Parcela do valor da taxa de utilização da Duimp que foi rateada para este item.&lt;br&gt;Tamanho: 13,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return taxaUtilizacaoRateada
     **/
    @JsonProperty("taxaUtilizacaoRateada")
    public BigDecimal getTaxaUtilizacaoRateada() {
        return taxaUtilizacaoRateada;
    }

    public void setTaxaUtilizacaoRateada(BigDecimal taxaUtilizacaoRateada) {
        this.taxaUtilizacaoRateada = taxaUtilizacaoRateada;
    }

    public SefazValorMercadoriaCover taxaUtilizacaoRateada(BigDecimal taxaUtilizacaoRateada) {
        this.taxaUtilizacaoRateada = taxaUtilizacaoRateada;
        return this;
    }

    /**
     * Parcela do valor do AFRMM da Duimp que foi rateada para este item, quando existir.&lt;br&gt;Tamanho: 13,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return afrmmRateado
     **/
    @JsonProperty("afrmmRateado")
    public BigDecimal getAfrmmRateado() {
        return afrmmRateado;
    }

    public void setAfrmmRateado(BigDecimal afrmmRateado) {
        this.afrmmRateado = afrmmRateado;
    }

    public SefazValorMercadoriaCover afrmmRateado(BigDecimal afrmmRateado) {
        this.afrmmRateado = afrmmRateado;
        return this;
    }

    /**
     * Parcela do valor da taxa de utilização do Mercante (TUM) que foi rateada para este item.&lt;br&gt;Tamanho: 13,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return tumRateada
     **/
    @JsonProperty("tumRateada")
    public BigDecimal getTumRateada() {
        return tumRateada;
    }

    public void setTumRateada(BigDecimal tumRateada) {
        this.tumRateada = tumRateada;
    }

    public SefazValorMercadoriaCover tumRateada(BigDecimal tumRateada) {
        this.tumRateada = tumRateada;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazValorMercadoriaCover {\n" +
                "    valorMercadoria: " + toIndentedString(valorMercadoria) + "\n" +
                "    valorFreteRateado: " + toIndentedString(valorFreteRateado) + "\n" +
                "    valorSeguroRateado: " + toIndentedString(valorSeguroRateado) + "\n" +
                "    valorAduaneiro: " + toIndentedString(valorAduaneiro) + "\n" +
                "    taxaUtilizacaoRateada: " + toIndentedString(taxaUtilizacaoRateada) + "\n" +
                "    afrmmRateado: " + toIndentedString(afrmmRateado) + "\n" +
                "    tumRateada: " + toIndentedString(tumRateada) + "\n" +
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
