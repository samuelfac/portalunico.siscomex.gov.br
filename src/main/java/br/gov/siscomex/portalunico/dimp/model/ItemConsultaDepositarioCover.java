package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ItemConsultaDepositarioCover", propOrder =
        {"numeroItem", "pesoLiquido", "versaoProduto", "codigoProduto", "ncm", "unidadeComercial", "quantidadeComercial", "quantidadeMedidaEstatistica", "descricao", "valorAduaneiro", "tributosAplicados", "tributosCalculados", "declaracoes"
        })

@XmlRootElement(name = "ItemConsultaDepositarioCover")
/**
 * Dados do item de uma Duimp.
 **/
@ApiModel(description = "Dados do item de uma Duimp.")
public class ItemConsultaDepositarioCover {

    @XmlElement(name = "numeroItem")
    @ApiModelProperty(example = "1", value = "Número do item da Duimp.<br>Formato: Inteiro, com até 5 dígitos")
    /**
     * Número do item da Duimp.<br>Formato: Inteiro, com até 5 dígitos
     **/
    private Integer numeroItem = null;

    @XmlElement(name = "pesoLiquido")
    @ApiModelProperty(example = "100.0", value = "Peso líquido, em quilogramas, que corresponde ao quantitativo total das mercadorias do item.<br>Tamanho: 9,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    /**
     * Peso líquido, em quilogramas, que corresponde ao quantitativo total das mercadorias do item.<br>Tamanho: 9,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private Double pesoLiquido = null;

    @XmlElement(name = "versaoProduto", required = true)
    @ApiModelProperty(example = "1", required = true, value = "Versão do produto.<br>Tamanho mínimo: 1<br>Tamanho máximo: 7")
    /**
     * Versão do produto.<br>Tamanho mínimo: 1<br>Tamanho máximo: 7
     **/
    private String versaoProduto = null;

    @XmlElement(name = "codigoProduto")
    @ApiModelProperty(example = "123456", value = "Código do produto.")
    /**
     * Código do produto.
     **/
    private String codigoProduto = null;

    @XmlElement(name = "ncm")
    @ApiModelProperty(example = "02013000", value = "Código da NCM associada ao produto.<br>Tamanho: 8<br>Formato: 'NNNNNNNN'")
    /**
     * Código da NCM associada ao produto.<br>Tamanho: 8<br>Formato: 'NNNNNNNN'
     **/
    private String ncm = null;

    @XmlElement(name = "unidadeComercial", required = true)
    @ApiModelProperty(example = "SACAS", required = true, value = "Unidade de medida utilizada na comercialização da mercadoria.<br>Tamanho mínimo: 1<br>Tamanho máximo: 20")
    /**
     * Unidade de medida utilizada na comercialização da mercadoria.<br>Tamanho mínimo: 1<br>Tamanho máximo: 20
     **/
    private String unidadeComercial = null;

    @XmlElement(name = "quantidadeComercial", required = true)
    @ApiModelProperty(example = "100.5", required = true, value = "Quantidade da mercadoria na unidade de medida comercial.<br>Tamanho: 9,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    /**
     * Quantidade da mercadoria na unidade de medida comercial.<br>Tamanho: 9,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private Double quantidadeComercial = null;

    @XmlElement(name = "quantidadeMedidaEstatistica", required = true)
    @ApiModelProperty(example = "12.12345", required = true, value = "Quantidade na unidade de medida estatística associada à NCM do produto.<br>Tamanho: 9,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    /**
     * Quantidade na unidade de medida estatística associada à NCM do produto.<br>Tamanho: 9,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private Double quantidadeMedidaEstatistica = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Texto de exemplo.", value = "Descrição complementar da mercadoria.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000")
    /**
     * Descrição complementar da mercadoria.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000
     **/
    private String descricao = null;

    @XmlElement(name = "valorAduaneiro")
    @ApiModelProperty(example = "1500.75", value = "Valor total aduaneiro em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor total aduaneiro em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double valorAduaneiro = null;

    @XmlElement(name = "tributosAplicados")
    @ApiModelProperty(value = "")
    @Valid
    private List<TributoAplicadoConsultaDepositarioCover> tributosAplicados = null;

    @XmlElement(name = "tributosCalculados")
    @ApiModelProperty(value = "")
    @Valid
    private List<TributoCalculadoConsultaDepositarioCover> tributosCalculados = null;

    @XmlElement(name = "declaracoes")
    @ApiModelProperty(value = "")
    @Valid
    private List<DeclaracaoConsultaDepositarioCover> declaracoes = null;

    /**
     * Número do item da Duimp.&lt;br&gt;Formato: Inteiro, com até 5 dígitos
     *
     * @return numeroItem
     **/
    @JsonProperty("numeroItem")
    public Integer getNumeroItem() {
        return numeroItem;
    }

    public void setNumeroItem(Integer numeroItem) {
        this.numeroItem = numeroItem;
    }

    public ItemConsultaDepositarioCover numeroItem(Integer numeroItem) {
        this.numeroItem = numeroItem;
        return this;
    }

    /**
     * Peso líquido, em quilogramas, que corresponde ao quantitativo total das mercadorias do item.&lt;br&gt;Tamanho: 9,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return pesoLiquido
     **/
    @JsonProperty("pesoLiquido")
    public Double getPesoLiquido() {
        return pesoLiquido;
    }

    public void setPesoLiquido(Double pesoLiquido) {
        this.pesoLiquido = pesoLiquido;
    }

    public ItemConsultaDepositarioCover pesoLiquido(Double pesoLiquido) {
        this.pesoLiquido = pesoLiquido;
        return this;
    }

    /**
     * Versão do produto.&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 7
     *
     * @return versaoProduto
     **/
    @JsonProperty("versaoProduto")
    @NotNull
    public String getVersaoProduto() {
        return versaoProduto;
    }

    public void setVersaoProduto(String versaoProduto) {
        this.versaoProduto = versaoProduto;
    }

    public ItemConsultaDepositarioCover versaoProduto(String versaoProduto) {
        this.versaoProduto = versaoProduto;
        return this;
    }

    /**
     * Código do produto.
     *
     * @return codigoProduto
     **/
    @JsonProperty("codigoProduto")
    public String getCodigoProduto() {
        return codigoProduto;
    }

    public void setCodigoProduto(String codigoProduto) {
        this.codigoProduto = codigoProduto;
    }

    public ItemConsultaDepositarioCover codigoProduto(String codigoProduto) {
        this.codigoProduto = codigoProduto;
        return this;
    }

    /**
     * Código da NCM associada ao produto.&lt;br&gt;Tamanho: 8&lt;br&gt;Formato: &#39;NNNNNNNN&#39;
     *
     * @return ncm
     **/
    @JsonProperty("ncm")
    public String getNcm() {
        return ncm;
    }

    public void setNcm(String ncm) {
        this.ncm = ncm;
    }

    public ItemConsultaDepositarioCover ncm(String ncm) {
        this.ncm = ncm;
        return this;
    }

    /**
     * Unidade de medida utilizada na comercialização da mercadoria.&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 20
     *
     * @return unidadeComercial
     **/
    @JsonProperty("unidadeComercial")
    @NotNull
    public String getUnidadeComercial() {
        return unidadeComercial;
    }

    public void setUnidadeComercial(String unidadeComercial) {
        this.unidadeComercial = unidadeComercial;
    }

    public ItemConsultaDepositarioCover unidadeComercial(String unidadeComercial) {
        this.unidadeComercial = unidadeComercial;
        return this;
    }

    /**
     * Quantidade da mercadoria na unidade de medida comercial.&lt;br&gt;Tamanho: 9,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return quantidadeComercial
     **/
    @JsonProperty("quantidadeComercial")
    @NotNull
    public Double getQuantidadeComercial() {
        return quantidadeComercial;
    }

    public void setQuantidadeComercial(Double quantidadeComercial) {
        this.quantidadeComercial = quantidadeComercial;
    }

    public ItemConsultaDepositarioCover quantidadeComercial(Double quantidadeComercial) {
        this.quantidadeComercial = quantidadeComercial;
        return this;
    }

    /**
     * Quantidade na unidade de medida estatística associada à NCM do produto.&lt;br&gt;Tamanho: 9,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return quantidadeMedidaEstatistica
     **/
    @JsonProperty("quantidadeMedidaEstatistica")
    @NotNull
    public Double getQuantidadeMedidaEstatistica() {
        return quantidadeMedidaEstatistica;
    }

    public void setQuantidadeMedidaEstatistica(Double quantidadeMedidaEstatistica) {
        this.quantidadeMedidaEstatistica = quantidadeMedidaEstatistica;
    }

    public ItemConsultaDepositarioCover quantidadeMedidaEstatistica(Double quantidadeMedidaEstatistica) {
        this.quantidadeMedidaEstatistica = quantidadeMedidaEstatistica;
        return this;
    }

    /**
     * Descrição complementar da mercadoria.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 4000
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

    public ItemConsultaDepositarioCover descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * Valor total aduaneiro em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorAduaneiro
     **/
    @JsonProperty("valorAduaneiro")
    public Double getValorAduaneiro() {
        return valorAduaneiro;
    }

    public void setValorAduaneiro(Double valorAduaneiro) {
        this.valorAduaneiro = valorAduaneiro;
    }

    public ItemConsultaDepositarioCover valorAduaneiro(Double valorAduaneiro) {
        this.valorAduaneiro = valorAduaneiro;
        return this;
    }

    /**
     * Get tributosAplicados
     *
     * @return tributosAplicados
     **/
    @JsonProperty("tributosAplicados")
    public List<TributoAplicadoConsultaDepositarioCover> getTributosAplicados() {
        return tributosAplicados;
    }

    public void setTributosAplicados(List<TributoAplicadoConsultaDepositarioCover> tributosAplicados) {
        this.tributosAplicados = tributosAplicados;
    }

    public ItemConsultaDepositarioCover tributosAplicados(List<TributoAplicadoConsultaDepositarioCover> tributosAplicados) {
        this.tributosAplicados = tributosAplicados;
        return this;
    }

    public ItemConsultaDepositarioCover addTributosAplicadosItem(TributoAplicadoConsultaDepositarioCover tributosAplicadosItem) {
        this.tributosAplicados.add(tributosAplicadosItem);
        return this;
    }

    /**
     * Get tributosCalculados
     *
     * @return tributosCalculados
     **/
    @JsonProperty("tributosCalculados")
    public List<TributoCalculadoConsultaDepositarioCover> getTributosCalculados() {
        return tributosCalculados;
    }

    public void setTributosCalculados(List<TributoCalculadoConsultaDepositarioCover> tributosCalculados) {
        this.tributosCalculados = tributosCalculados;
    }

    public ItemConsultaDepositarioCover tributosCalculados(List<TributoCalculadoConsultaDepositarioCover> tributosCalculados) {
        this.tributosCalculados = tributosCalculados;
        return this;
    }

    public ItemConsultaDepositarioCover addTributosCalculadosItem(TributoCalculadoConsultaDepositarioCover tributosCalculadosItem) {
        this.tributosCalculados.add(tributosCalculadosItem);
        return this;
    }

    /**
     * Get declaracoes
     *
     * @return declaracoes
     **/
    @JsonProperty("declaracoes")
    public List<DeclaracaoConsultaDepositarioCover> getDeclaracoes() {
        return declaracoes;
    }

    public void setDeclaracoes(List<DeclaracaoConsultaDepositarioCover> declaracoes) {
        this.declaracoes = declaracoes;
    }

    public ItemConsultaDepositarioCover declaracoes(List<DeclaracaoConsultaDepositarioCover> declaracoes) {
        this.declaracoes = declaracoes;
        return this;
    }

    public ItemConsultaDepositarioCover addDeclaracoesItem(DeclaracaoConsultaDepositarioCover declaracoesItem) {
        this.declaracoes.add(declaracoesItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ItemConsultaDepositarioCover {\n" +
                "    numeroItem: " + toIndentedString(numeroItem) + "\n" +
                "    pesoLiquido: " + toIndentedString(pesoLiquido) + "\n" +
                "    versaoProduto: " + toIndentedString(versaoProduto) + "\n" +
                "    codigoProduto: " + toIndentedString(codigoProduto) + "\n" +
                "    ncm: " + toIndentedString(ncm) + "\n" +
                "    unidadeComercial: " + toIndentedString(unidadeComercial) + "\n" +
                "    quantidadeComercial: " + toIndentedString(quantidadeComercial) + "\n" +
                "    quantidadeMedidaEstatistica: " + toIndentedString(quantidadeMedidaEstatistica) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    valorAduaneiro: " + toIndentedString(valorAduaneiro) + "\n" +
                "    tributosAplicados: " + toIndentedString(tributosAplicados) + "\n" +
                "    tributosCalculados: " + toIndentedString(tributosCalculados) + "\n" +
                "    declaracoes: " + toIndentedString(declaracoes) + "\n" +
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
