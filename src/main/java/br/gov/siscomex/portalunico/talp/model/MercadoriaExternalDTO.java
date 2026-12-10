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
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MercadoriaExternalDTO", propOrder =
        {"valorLocalEmbarqueMoedaNegociada", "ncm", "naladi", "unidadeMedidaEstatistica", "moeda", "incoterm", "quantidadeMedidaEstatistica", "pesoLiquido", "valorLocalEmbarqueDolar", "valorCondicaoVendaMoedaNegociada", "valorCondicaoVendaDolar", "condicaoMercadoria", "informacoesDrawback", "processosAnuente", "produtos"
        })

@XmlRootElement(name = "MercadoriaExternalDTO")
public class MercadoriaExternalDTO {

    @XmlElement(name = "valorLocalEmbarqueMoedaNegociada")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorLocalEmbarqueMoedaNegociada = null;

    @XmlElement(name = "ncm")
    @ApiModelProperty(value = "")
    @Valid
    private NcmLiExternalDTO ncm = null;

    @XmlElement(name = "naladi")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO naladi = null;

    @XmlElement(name = "unidadeMedidaEstatistica")
    @ApiModelProperty(value = "")
    private String unidadeMedidaEstatistica = null;

    @XmlElement(name = "moeda")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO moeda = null;

    @XmlElement(name = "incoterm")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO incoterm = null;

    @XmlElement(name = "quantidadeMedidaEstatistica")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal quantidadeMedidaEstatistica = null;

    @XmlElement(name = "pesoLiquido")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal pesoLiquido = null;

    @XmlElement(name = "valorLocalEmbarqueDolar")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorLocalEmbarqueDolar = null;

    @XmlElement(name = "valorCondicaoVendaMoedaNegociada")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorCondicaoVendaMoedaNegociada = null;

    @XmlElement(name = "valorCondicaoVendaDolar")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal valorCondicaoVendaDolar = null;

    @XmlElement(name = "condicaoMercadoria")
    @ApiModelProperty(value = "")
    @Valid
    private CondicaoMercadoriaExternalDTO condicaoMercadoria = null;

    @XmlElement(name = "informacoesDrawback")
    @ApiModelProperty(value = "")
    @Valid
    private InformacoesDrawbackExternalDTO informacoesDrawback = null;

    @XmlElement(name = "processosAnuente")
    @ApiModelProperty(value = "")
    @Valid
    private List<ProcessoAnuenteExternalDTO> processosAnuente = null;

    @XmlElement(name = "produtos")
    @ApiModelProperty(value = "")
    @Valid
    private List<ProdutoLiExternalDTO> produtos = null;

    /**
     * Get valorLocalEmbarqueMoedaNegociada
     *
     * @return valorLocalEmbarqueMoedaNegociada
     **/
    @JsonProperty("valorLocalEmbarqueMoedaNegociada")
    public BigDecimal getValorLocalEmbarqueMoedaNegociada() {
        return valorLocalEmbarqueMoedaNegociada;
    }

    public void setValorLocalEmbarqueMoedaNegociada(BigDecimal valorLocalEmbarqueMoedaNegociada) {
        this.valorLocalEmbarqueMoedaNegociada = valorLocalEmbarqueMoedaNegociada;
    }

    public MercadoriaExternalDTO valorLocalEmbarqueMoedaNegociada(BigDecimal valorLocalEmbarqueMoedaNegociada) {
        this.valorLocalEmbarqueMoedaNegociada = valorLocalEmbarqueMoedaNegociada;
        return this;
    }

    /**
     * Get ncm
     *
     * @return ncm
     **/
    @JsonProperty("ncm")
    public NcmLiExternalDTO getNcm() {
        return ncm;
    }

    public void setNcm(NcmLiExternalDTO ncm) {
        this.ncm = ncm;
    }

    public MercadoriaExternalDTO ncm(NcmLiExternalDTO ncm) {
        this.ncm = ncm;
        return this;
    }

    /**
     * Get naladi
     *
     * @return naladi
     **/
    @JsonProperty("naladi")
    public CodigoDescricaoExternalDTO getNaladi() {
        return naladi;
    }

    public void setNaladi(CodigoDescricaoExternalDTO naladi) {
        this.naladi = naladi;
    }

    public MercadoriaExternalDTO naladi(CodigoDescricaoExternalDTO naladi) {
        this.naladi = naladi;
        return this;
    }

    /**
     * Get unidadeMedidaEstatistica
     *
     * @return unidadeMedidaEstatistica
     **/
    @JsonProperty("unidadeMedidaEstatistica")
    public String getUnidadeMedidaEstatistica() {
        return unidadeMedidaEstatistica;
    }

    public void setUnidadeMedidaEstatistica(String unidadeMedidaEstatistica) {
        this.unidadeMedidaEstatistica = unidadeMedidaEstatistica;
    }

    public MercadoriaExternalDTO unidadeMedidaEstatistica(String unidadeMedidaEstatistica) {
        this.unidadeMedidaEstatistica = unidadeMedidaEstatistica;
        return this;
    }

    /**
     * Get moeda
     *
     * @return moeda
     **/
    @JsonProperty("moeda")
    public CodigoDescricaoExternalDTO getMoeda() {
        return moeda;
    }

    public void setMoeda(CodigoDescricaoExternalDTO moeda) {
        this.moeda = moeda;
    }

    public MercadoriaExternalDTO moeda(CodigoDescricaoExternalDTO moeda) {
        this.moeda = moeda;
        return this;
    }

    /**
     * Get incoterm
     *
     * @return incoterm
     **/
    @JsonProperty("incoterm")
    public CodigoDescricaoExternalDTO getIncoterm() {
        return incoterm;
    }

    public void setIncoterm(CodigoDescricaoExternalDTO incoterm) {
        this.incoterm = incoterm;
    }

    public MercadoriaExternalDTO incoterm(CodigoDescricaoExternalDTO incoterm) {
        this.incoterm = incoterm;
        return this;
    }

    /**
     * Get quantidadeMedidaEstatistica
     *
     * @return quantidadeMedidaEstatistica
     **/
    @JsonProperty("quantidadeMedidaEstatistica")
    public BigDecimal getQuantidadeMedidaEstatistica() {
        return quantidadeMedidaEstatistica;
    }

    public void setQuantidadeMedidaEstatistica(BigDecimal quantidadeMedidaEstatistica) {
        this.quantidadeMedidaEstatistica = quantidadeMedidaEstatistica;
    }

    public MercadoriaExternalDTO quantidadeMedidaEstatistica(BigDecimal quantidadeMedidaEstatistica) {
        this.quantidadeMedidaEstatistica = quantidadeMedidaEstatistica;
        return this;
    }

    /**
     * Get pesoLiquido
     *
     * @return pesoLiquido
     **/
    @JsonProperty("pesoLiquido")
    public BigDecimal getPesoLiquido() {
        return pesoLiquido;
    }

    public void setPesoLiquido(BigDecimal pesoLiquido) {
        this.pesoLiquido = pesoLiquido;
    }

    public MercadoriaExternalDTO pesoLiquido(BigDecimal pesoLiquido) {
        this.pesoLiquido = pesoLiquido;
        return this;
    }

    /**
     * Get valorLocalEmbarqueDolar
     *
     * @return valorLocalEmbarqueDolar
     **/
    @JsonProperty("valorLocalEmbarqueDolar")
    public BigDecimal getValorLocalEmbarqueDolar() {
        return valorLocalEmbarqueDolar;
    }

    public void setValorLocalEmbarqueDolar(BigDecimal valorLocalEmbarqueDolar) {
        this.valorLocalEmbarqueDolar = valorLocalEmbarqueDolar;
    }

    public MercadoriaExternalDTO valorLocalEmbarqueDolar(BigDecimal valorLocalEmbarqueDolar) {
        this.valorLocalEmbarqueDolar = valorLocalEmbarqueDolar;
        return this;
    }

    /**
     * Get valorCondicaoVendaMoedaNegociada
     *
     * @return valorCondicaoVendaMoedaNegociada
     **/
    @JsonProperty("valorCondicaoVendaMoedaNegociada")
    public BigDecimal getValorCondicaoVendaMoedaNegociada() {
        return valorCondicaoVendaMoedaNegociada;
    }

    public void setValorCondicaoVendaMoedaNegociada(BigDecimal valorCondicaoVendaMoedaNegociada) {
        this.valorCondicaoVendaMoedaNegociada = valorCondicaoVendaMoedaNegociada;
    }

    public MercadoriaExternalDTO valorCondicaoVendaMoedaNegociada(BigDecimal valorCondicaoVendaMoedaNegociada) {
        this.valorCondicaoVendaMoedaNegociada = valorCondicaoVendaMoedaNegociada;
        return this;
    }

    /**
     * Get valorCondicaoVendaDolar
     *
     * @return valorCondicaoVendaDolar
     **/
    @JsonProperty("valorCondicaoVendaDolar")
    public BigDecimal getValorCondicaoVendaDolar() {
        return valorCondicaoVendaDolar;
    }

    public void setValorCondicaoVendaDolar(BigDecimal valorCondicaoVendaDolar) {
        this.valorCondicaoVendaDolar = valorCondicaoVendaDolar;
    }

    public MercadoriaExternalDTO valorCondicaoVendaDolar(BigDecimal valorCondicaoVendaDolar) {
        this.valorCondicaoVendaDolar = valorCondicaoVendaDolar;
        return this;
    }

    /**
     * Get condicaoMercadoria
     *
     * @return condicaoMercadoria
     **/
    @JsonProperty("condicaoMercadoria")
    public CondicaoMercadoriaExternalDTO getCondicaoMercadoria() {
        return condicaoMercadoria;
    }

    public void setCondicaoMercadoria(CondicaoMercadoriaExternalDTO condicaoMercadoria) {
        this.condicaoMercadoria = condicaoMercadoria;
    }

    public MercadoriaExternalDTO condicaoMercadoria(CondicaoMercadoriaExternalDTO condicaoMercadoria) {
        this.condicaoMercadoria = condicaoMercadoria;
        return this;
    }

    /**
     * Get informacoesDrawback
     *
     * @return informacoesDrawback
     **/
    @JsonProperty("informacoesDrawback")
    public InformacoesDrawbackExternalDTO getInformacoesDrawback() {
        return informacoesDrawback;
    }

    public void setInformacoesDrawback(InformacoesDrawbackExternalDTO informacoesDrawback) {
        this.informacoesDrawback = informacoesDrawback;
    }

    public MercadoriaExternalDTO informacoesDrawback(InformacoesDrawbackExternalDTO informacoesDrawback) {
        this.informacoesDrawback = informacoesDrawback;
        return this;
    }

    /**
     * Get processosAnuente
     *
     * @return processosAnuente
     **/
    @JsonProperty("processosAnuente")
    public List<ProcessoAnuenteExternalDTO> getProcessosAnuente() {
        return processosAnuente;
    }

    public void setProcessosAnuente(List<ProcessoAnuenteExternalDTO> processosAnuente) {
        this.processosAnuente = processosAnuente;
    }

    public MercadoriaExternalDTO processosAnuente(List<ProcessoAnuenteExternalDTO> processosAnuente) {
        this.processosAnuente = processosAnuente;
        return this;
    }

    public MercadoriaExternalDTO addProcessosAnuenteItem(ProcessoAnuenteExternalDTO processosAnuenteItem) {
        this.processosAnuente.add(processosAnuenteItem);
        return this;
    }

    /**
     * Get produtos
     *
     * @return produtos
     **/
    @JsonProperty("produtos")
    public List<ProdutoLiExternalDTO> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<ProdutoLiExternalDTO> produtos) {
        this.produtos = produtos;
    }

    public MercadoriaExternalDTO produtos(List<ProdutoLiExternalDTO> produtos) {
        this.produtos = produtos;
        return this;
    }

    public MercadoriaExternalDTO addProdutosItem(ProdutoLiExternalDTO produtosItem) {
        this.produtos.add(produtosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class MercadoriaExternalDTO {\n" +
                "    valorLocalEmbarqueMoedaNegociada: " + toIndentedString(valorLocalEmbarqueMoedaNegociada) + "\n" +
                "    ncm: " + toIndentedString(ncm) + "\n" +
                "    naladi: " + toIndentedString(naladi) + "\n" +
                "    unidadeMedidaEstatistica: " + toIndentedString(unidadeMedidaEstatistica) + "\n" +
                "    moeda: " + toIndentedString(moeda) + "\n" +
                "    incoterm: " + toIndentedString(incoterm) + "\n" +
                "    quantidadeMedidaEstatistica: " + toIndentedString(quantidadeMedidaEstatistica) + "\n" +
                "    pesoLiquido: " + toIndentedString(pesoLiquido) + "\n" +
                "    valorLocalEmbarqueDolar: " + toIndentedString(valorLocalEmbarqueDolar) + "\n" +
                "    valorCondicaoVendaMoedaNegociada: " + toIndentedString(valorCondicaoVendaMoedaNegociada) + "\n" +
                "    valorCondicaoVendaDolar: " + toIndentedString(valorCondicaoVendaDolar) + "\n" +
                "    condicaoMercadoria: " + toIndentedString(condicaoMercadoria) + "\n" +
                "    informacoesDrawback: " + toIndentedString(informacoesDrawback) + "\n" +
                "    processosAnuente: " + toIndentedString(processosAnuente) + "\n" +
                "    produtos: " + toIndentedString(produtos) + "\n" +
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
