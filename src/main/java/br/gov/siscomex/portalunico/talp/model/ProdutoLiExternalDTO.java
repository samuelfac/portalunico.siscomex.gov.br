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
@XmlType(name = "ProdutoLiExternalDTO", propOrder =
        {"descricao", "sequencial", "dadosDrawback", "informacoesAdicionais", "unidadeMedidaComercializada", "pesoLiquidoTotal", "pesoLiquidoUnitario", "quantidadeUnidadeMedidaEstatistica", "quantidadeUnidadeMedidaComercializada", "valorTotalLocalEmbarqueMoedaNegociada", "valorTotalLocalEmbarqueDolar", "valorUnitarioLocalEmbarqueMoedaNegociada", "valorUnitarioLocalEmbarqueDolar", "valorUnitarioCondicaoVendaMoedaNegociada", "valorUnitarioCondicaoVendaDolar", "valorTotalCondicaoVendaMoedaNegociada", "valorTotalCondicaoVendaDolar"
        })

@XmlRootElement(name = "ProdutoLiExternalDTO")
public class ProdutoLiExternalDTO {

    @XmlElement(name = "descricao")
    @ApiModelProperty(value = "")
    private String descricao = null;

    @XmlElement(name = "sequencial")
    @ApiModelProperty(value = "")
    private Integer sequencial = null;

    @XmlElement(name = "dadosDrawback")
    @ApiModelProperty(value = "")
    @Valid
    private DadosDrawbackExternalDTO dadosDrawback = null;

    @XmlElement(name = "informacoesAdicionais")
    @ApiModelProperty(value = "")
    @Valid
    private InformacoesAdicionaisExternalDTO informacoesAdicionais = null;

    @XmlElement(name = "unidadeMedidaComercializada")
    @ApiModelProperty(value = "")
    private String unidadeMedidaComercializada = null;

    @XmlElement(name = "pesoLiquidoTotal")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal pesoLiquidoTotal = null;

    @XmlElement(name = "pesoLiquidoUnitario")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal pesoLiquidoUnitario = null;

    @XmlElement(name = "quantidadeUnidadeMedidaEstatistica")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal quantidadeUnidadeMedidaEstatistica = null;

    @XmlElement(name = "quantidadeUnidadeMedidaComercializada")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal quantidadeUnidadeMedidaComercializada = null;

    @XmlElement(name = "valorTotalLocalEmbarqueMoedaNegociada")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorTotalLocalEmbarqueMoedaNegociada = null;

    @XmlElement(name = "valorTotalLocalEmbarqueDolar")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorTotalLocalEmbarqueDolar = null;

    @XmlElement(name = "valorUnitarioLocalEmbarqueMoedaNegociada")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorUnitarioLocalEmbarqueMoedaNegociada = null;

    @XmlElement(name = "valorUnitarioLocalEmbarqueDolar")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorUnitarioLocalEmbarqueDolar = null;

    @XmlElement(name = "valorUnitarioCondicaoVendaMoedaNegociada")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorUnitarioCondicaoVendaMoedaNegociada = null;

    @XmlElement(name = "valorUnitarioCondicaoVendaDolar")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorUnitarioCondicaoVendaDolar = null;

    @XmlElement(name = "valorTotalCondicaoVendaMoedaNegociada")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorTotalCondicaoVendaMoedaNegociada = null;

    @XmlElement(name = "valorTotalCondicaoVendaDolar")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorTotalCondicaoVendaDolar = null;

    /**
     * Get descricao
     *
     * @return descricao
     **/
    @JsonProperty("descricao")
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ProdutoLiExternalDTO descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * Get sequencial
     *
     * @return sequencial
     **/
    @JsonProperty("sequencial")
    public Integer getSequencial() {
        return sequencial;
    }

    public void setSequencial(Integer sequencial) {
        this.sequencial = sequencial;
    }

    public ProdutoLiExternalDTO sequencial(Integer sequencial) {
        this.sequencial = sequencial;
        return this;
    }

    /**
     * Get dadosDrawback
     *
     * @return dadosDrawback
     **/
    @JsonProperty("dadosDrawback")
    public DadosDrawbackExternalDTO getDadosDrawback() {
        return dadosDrawback;
    }

    public void setDadosDrawback(DadosDrawbackExternalDTO dadosDrawback) {
        this.dadosDrawback = dadosDrawback;
    }

    public ProdutoLiExternalDTO dadosDrawback(DadosDrawbackExternalDTO dadosDrawback) {
        this.dadosDrawback = dadosDrawback;
        return this;
    }

    /**
     * Get informacoesAdicionais
     *
     * @return informacoesAdicionais
     **/
    @JsonProperty("informacoesAdicionais")
    public InformacoesAdicionaisExternalDTO getInformacoesAdicionais() {
        return informacoesAdicionais;
    }

    public void setInformacoesAdicionais(InformacoesAdicionaisExternalDTO informacoesAdicionais) {
        this.informacoesAdicionais = informacoesAdicionais;
    }

    public ProdutoLiExternalDTO informacoesAdicionais(InformacoesAdicionaisExternalDTO informacoesAdicionais) {
        this.informacoesAdicionais = informacoesAdicionais;
        return this;
    }

    /**
     * Get unidadeMedidaComercializada
     *
     * @return unidadeMedidaComercializada
     **/
    @JsonProperty("unidadeMedidaComercializada")
    public String getUnidadeMedidaComercializada() {
        return unidadeMedidaComercializada;
    }

    public void setUnidadeMedidaComercializada(String unidadeMedidaComercializada) {
        this.unidadeMedidaComercializada = unidadeMedidaComercializada;
    }

    public ProdutoLiExternalDTO unidadeMedidaComercializada(String unidadeMedidaComercializada) {
        this.unidadeMedidaComercializada = unidadeMedidaComercializada;
        return this;
    }

    /**
     * Get pesoLiquidoTotal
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

    public ProdutoLiExternalDTO pesoLiquidoTotal(BigDecimal pesoLiquidoTotal) {
        this.pesoLiquidoTotal = pesoLiquidoTotal;
        return this;
    }

    /**
     * Get pesoLiquidoUnitario
     *
     * @return pesoLiquidoUnitario
     **/
    @JsonProperty("pesoLiquidoUnitario")
    public BigDecimal getPesoLiquidoUnitario() {
        return pesoLiquidoUnitario;
    }

    public void setPesoLiquidoUnitario(BigDecimal pesoLiquidoUnitario) {
        this.pesoLiquidoUnitario = pesoLiquidoUnitario;
    }

    public ProdutoLiExternalDTO pesoLiquidoUnitario(BigDecimal pesoLiquidoUnitario) {
        this.pesoLiquidoUnitario = pesoLiquidoUnitario;
        return this;
    }

    /**
     * Get quantidadeUnidadeMedidaEstatistica
     *
     * @return quantidadeUnidadeMedidaEstatistica
     **/
    @JsonProperty("quantidadeUnidadeMedidaEstatistica")
    public BigDecimal getQuantidadeUnidadeMedidaEstatistica() {
        return quantidadeUnidadeMedidaEstatistica;
    }

    public void setQuantidadeUnidadeMedidaEstatistica(BigDecimal quantidadeUnidadeMedidaEstatistica) {
        this.quantidadeUnidadeMedidaEstatistica = quantidadeUnidadeMedidaEstatistica;
    }

    public ProdutoLiExternalDTO quantidadeUnidadeMedidaEstatistica(BigDecimal quantidadeUnidadeMedidaEstatistica) {
        this.quantidadeUnidadeMedidaEstatistica = quantidadeUnidadeMedidaEstatistica;
        return this;
    }

    /**
     * Get quantidadeUnidadeMedidaComercializada
     *
     * @return quantidadeUnidadeMedidaComercializada
     **/
    @JsonProperty("quantidadeUnidadeMedidaComercializada")
    public BigDecimal getQuantidadeUnidadeMedidaComercializada() {
        return quantidadeUnidadeMedidaComercializada;
    }

    public void setQuantidadeUnidadeMedidaComercializada(BigDecimal quantidadeUnidadeMedidaComercializada) {
        this.quantidadeUnidadeMedidaComercializada = quantidadeUnidadeMedidaComercializada;
    }

    public ProdutoLiExternalDTO quantidadeUnidadeMedidaComercializada(BigDecimal quantidadeUnidadeMedidaComercializada) {
        this.quantidadeUnidadeMedidaComercializada = quantidadeUnidadeMedidaComercializada;
        return this;
    }

    /**
     * Get valorTotalLocalEmbarqueMoedaNegociada
     *
     * @return valorTotalLocalEmbarqueMoedaNegociada
     **/
    @JsonProperty("valorTotalLocalEmbarqueMoedaNegociada")
    public BigDecimal getValorTotalLocalEmbarqueMoedaNegociada() {
        return valorTotalLocalEmbarqueMoedaNegociada;
    }

    public void setValorTotalLocalEmbarqueMoedaNegociada(BigDecimal valorTotalLocalEmbarqueMoedaNegociada) {
        this.valorTotalLocalEmbarqueMoedaNegociada = valorTotalLocalEmbarqueMoedaNegociada;
    }

    public ProdutoLiExternalDTO valorTotalLocalEmbarqueMoedaNegociada(BigDecimal valorTotalLocalEmbarqueMoedaNegociada) {
        this.valorTotalLocalEmbarqueMoedaNegociada = valorTotalLocalEmbarqueMoedaNegociada;
        return this;
    }

    /**
     * Get valorTotalLocalEmbarqueDolar
     *
     * @return valorTotalLocalEmbarqueDolar
     **/
    @JsonProperty("valorTotalLocalEmbarqueDolar")
    public BigDecimal getValorTotalLocalEmbarqueDolar() {
        return valorTotalLocalEmbarqueDolar;
    }

    public void setValorTotalLocalEmbarqueDolar(BigDecimal valorTotalLocalEmbarqueDolar) {
        this.valorTotalLocalEmbarqueDolar = valorTotalLocalEmbarqueDolar;
    }

    public ProdutoLiExternalDTO valorTotalLocalEmbarqueDolar(BigDecimal valorTotalLocalEmbarqueDolar) {
        this.valorTotalLocalEmbarqueDolar = valorTotalLocalEmbarqueDolar;
        return this;
    }

    /**
     * Get valorUnitarioLocalEmbarqueMoedaNegociada
     *
     * @return valorUnitarioLocalEmbarqueMoedaNegociada
     **/
    @JsonProperty("valorUnitarioLocalEmbarqueMoedaNegociada")
    public BigDecimal getValorUnitarioLocalEmbarqueMoedaNegociada() {
        return valorUnitarioLocalEmbarqueMoedaNegociada;
    }

    public void setValorUnitarioLocalEmbarqueMoedaNegociada(BigDecimal valorUnitarioLocalEmbarqueMoedaNegociada) {
        this.valorUnitarioLocalEmbarqueMoedaNegociada = valorUnitarioLocalEmbarqueMoedaNegociada;
    }

    public ProdutoLiExternalDTO valorUnitarioLocalEmbarqueMoedaNegociada(BigDecimal valorUnitarioLocalEmbarqueMoedaNegociada) {
        this.valorUnitarioLocalEmbarqueMoedaNegociada = valorUnitarioLocalEmbarqueMoedaNegociada;
        return this;
    }

    /**
     * Get valorUnitarioLocalEmbarqueDolar
     *
     * @return valorUnitarioLocalEmbarqueDolar
     **/
    @JsonProperty("valorUnitarioLocalEmbarqueDolar")
    public BigDecimal getValorUnitarioLocalEmbarqueDolar() {
        return valorUnitarioLocalEmbarqueDolar;
    }

    public void setValorUnitarioLocalEmbarqueDolar(BigDecimal valorUnitarioLocalEmbarqueDolar) {
        this.valorUnitarioLocalEmbarqueDolar = valorUnitarioLocalEmbarqueDolar;
    }

    public ProdutoLiExternalDTO valorUnitarioLocalEmbarqueDolar(BigDecimal valorUnitarioLocalEmbarqueDolar) {
        this.valorUnitarioLocalEmbarqueDolar = valorUnitarioLocalEmbarqueDolar;
        return this;
    }

    /**
     * Get valorUnitarioCondicaoVendaMoedaNegociada
     *
     * @return valorUnitarioCondicaoVendaMoedaNegociada
     **/
    @JsonProperty("valorUnitarioCondicaoVendaMoedaNegociada")
    public BigDecimal getValorUnitarioCondicaoVendaMoedaNegociada() {
        return valorUnitarioCondicaoVendaMoedaNegociada;
    }

    public void setValorUnitarioCondicaoVendaMoedaNegociada(BigDecimal valorUnitarioCondicaoVendaMoedaNegociada) {
        this.valorUnitarioCondicaoVendaMoedaNegociada = valorUnitarioCondicaoVendaMoedaNegociada;
    }

    public ProdutoLiExternalDTO valorUnitarioCondicaoVendaMoedaNegociada(BigDecimal valorUnitarioCondicaoVendaMoedaNegociada) {
        this.valorUnitarioCondicaoVendaMoedaNegociada = valorUnitarioCondicaoVendaMoedaNegociada;
        return this;
    }

    /**
     * Get valorUnitarioCondicaoVendaDolar
     *
     * @return valorUnitarioCondicaoVendaDolar
     **/
    @JsonProperty("valorUnitarioCondicaoVendaDolar")
    public BigDecimal getValorUnitarioCondicaoVendaDolar() {
        return valorUnitarioCondicaoVendaDolar;
    }

    public void setValorUnitarioCondicaoVendaDolar(BigDecimal valorUnitarioCondicaoVendaDolar) {
        this.valorUnitarioCondicaoVendaDolar = valorUnitarioCondicaoVendaDolar;
    }

    public ProdutoLiExternalDTO valorUnitarioCondicaoVendaDolar(BigDecimal valorUnitarioCondicaoVendaDolar) {
        this.valorUnitarioCondicaoVendaDolar = valorUnitarioCondicaoVendaDolar;
        return this;
    }

    /**
     * Get valorTotalCondicaoVendaMoedaNegociada
     *
     * @return valorTotalCondicaoVendaMoedaNegociada
     **/
    @JsonProperty("valorTotalCondicaoVendaMoedaNegociada")
    public BigDecimal getValorTotalCondicaoVendaMoedaNegociada() {
        return valorTotalCondicaoVendaMoedaNegociada;
    }

    public void setValorTotalCondicaoVendaMoedaNegociada(BigDecimal valorTotalCondicaoVendaMoedaNegociada) {
        this.valorTotalCondicaoVendaMoedaNegociada = valorTotalCondicaoVendaMoedaNegociada;
    }

    public ProdutoLiExternalDTO valorTotalCondicaoVendaMoedaNegociada(BigDecimal valorTotalCondicaoVendaMoedaNegociada) {
        this.valorTotalCondicaoVendaMoedaNegociada = valorTotalCondicaoVendaMoedaNegociada;
        return this;
    }

    /**
     * Get valorTotalCondicaoVendaDolar
     *
     * @return valorTotalCondicaoVendaDolar
     **/
    @JsonProperty("valorTotalCondicaoVendaDolar")
    public BigDecimal getValorTotalCondicaoVendaDolar() {
        return valorTotalCondicaoVendaDolar;
    }

    public void setValorTotalCondicaoVendaDolar(BigDecimal valorTotalCondicaoVendaDolar) {
        this.valorTotalCondicaoVendaDolar = valorTotalCondicaoVendaDolar;
    }

    public ProdutoLiExternalDTO valorTotalCondicaoVendaDolar(BigDecimal valorTotalCondicaoVendaDolar) {
        this.valorTotalCondicaoVendaDolar = valorTotalCondicaoVendaDolar;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ProdutoLiExternalDTO {\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    sequencial: " + toIndentedString(sequencial) + "\n" +
                "    dadosDrawback: " + toIndentedString(dadosDrawback) + "\n" +
                "    informacoesAdicionais: " + toIndentedString(informacoesAdicionais) + "\n" +
                "    unidadeMedidaComercializada: " + toIndentedString(unidadeMedidaComercializada) + "\n" +
                "    pesoLiquidoTotal: " + toIndentedString(pesoLiquidoTotal) + "\n" +
                "    pesoLiquidoUnitario: " + toIndentedString(pesoLiquidoUnitario) + "\n" +
                "    quantidadeUnidadeMedidaEstatistica: " + toIndentedString(quantidadeUnidadeMedidaEstatistica) + "\n" +
                "    quantidadeUnidadeMedidaComercializada: " + toIndentedString(quantidadeUnidadeMedidaComercializada) + "\n" +
                "    valorTotalLocalEmbarqueMoedaNegociada: " + toIndentedString(valorTotalLocalEmbarqueMoedaNegociada) + "\n" +
                "    valorTotalLocalEmbarqueDolar: " + toIndentedString(valorTotalLocalEmbarqueDolar) + "\n" +
                "    valorUnitarioLocalEmbarqueMoedaNegociada: " + toIndentedString(valorUnitarioLocalEmbarqueMoedaNegociada) + "\n" +
                "    valorUnitarioLocalEmbarqueDolar: " + toIndentedString(valorUnitarioLocalEmbarqueDolar) + "\n" +
                "    valorUnitarioCondicaoVendaMoedaNegociada: " + toIndentedString(valorUnitarioCondicaoVendaMoedaNegociada) + "\n" +
                "    valorUnitarioCondicaoVendaDolar: " + toIndentedString(valorUnitarioCondicaoVendaDolar) + "\n" +
                "    valorTotalCondicaoVendaMoedaNegociada: " + toIndentedString(valorTotalCondicaoVendaMoedaNegociada) + "\n" +
                "    valorTotalCondicaoVendaDolar: " + toIndentedString(valorTotalCondicaoVendaDolar) + "\n" +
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
