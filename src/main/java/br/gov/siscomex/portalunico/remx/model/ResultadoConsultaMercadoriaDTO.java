package br.gov.siscomex.portalunico.remx.model;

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
@XmlType(name = "ResultadoConsultaMercadoriaDTO", propOrder =
        {"sequencia", "regimeTributacao", "valor", "moeda", "unidade", "quantidade", "peso", "tratamentoAdm", "codElementoNcm", "getcClassTrib", "descricao", "valorFreteReal", "valorCBS", "valorIBSEstadual", "valorIBSMunicipal", "aliquotaCBS", "aliquotaIBSEstadual", "aliquotaIBSMunicipal", "reducaoCBS", "reducaoIBSEstadual", "reducaoIBSMunicipal", "valorII", "aliquotaII", "valorDescontoIIDolar"
        })

@XmlRootElement(name = "ResultadoConsultaMercadoriaDTO")
public class ResultadoConsultaMercadoriaDTO {

    @XmlElement(name = "sequencia")
    @ApiModelProperty(value = "Número sequencial de mercadoria enviado para uma determinada remessa. Este número é importante, pois será utilizado quando do envio da retificação do Lote de Declarações, para determinar qual mercadoria está sendo retificada. Valor sequencial, diário, com 5 dígitos numéricos.")
    /**
     * Número sequencial de mercadoria enviado para uma determinada remessa. Este número é importante, pois será utilizado quando do envio da retificação do Lote de Declarações, para determinar qual mercadoria está sendo retificada. Valor sequencial, diário, com 5 dígitos numéricos.
     **/
    private String sequencia = null;

    @XmlElement(name = "regimeTributacao")
    @ApiModelProperty(value = "Especifica o regime de tributação ao qual a mercadoria está suscetível, como: imune, isento ou Tributação Simplificada. Valores de acordo com a tabela de domínio “Tabela de Tipos de Regime de Tributação”.")
    /**
     * Especifica o regime de tributação ao qual a mercadoria está suscetível, como: imune, isento ou Tributação Simplificada. Valores de acordo com a tabela de domínio “Tabela de Tipos de Regime de Tributação”.
     **/
    private Integer regimeTributacao = null;

    @XmlElement(name = "valor")
    @ApiModelProperty(value = "Valor total da mercadoria. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da mercadoria. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valor = null;

    @XmlElement(name = "moeda")
    @ApiModelProperty(value = "Código da moeda referente ao valor da mercadoria. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.")
    /**
     * Código da moeda referente ao valor da mercadoria. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.
     **/
    private String moeda = null;

    @XmlElement(name = "unidade")
    @ApiModelProperty(value = "Define a unidade de medida em que a mercadoria é mensurada. Valores de acordo com a tabela de domínio Unidade de Medida do Mercosul do sistema Siscomex Tabelas.")
    /**
     * Define a unidade de medida em que a mercadoria é mensurada. Valores de acordo com a tabela de domínio Unidade de Medida do Mercosul do sistema Siscomex Tabelas.
     **/
    private Integer unidade = null;

    @XmlElement(name = "quantidade")
    @ApiModelProperty(value = "Define o número de itens presentes da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 6 dígitos antes do ponto e 2 dígitos após o ponto.")
    @Valid
    /**
     * Define o número de itens presentes da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 6 dígitos antes do ponto e 2 dígitos após o ponto.
     **/
    private BigDecimal quantidade = null;

    @XmlElement(name = "peso")
    @ApiModelProperty(value = "Peso em quilogramas da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto.")
    @Valid
    /**
     * Peso em quilogramas da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto.
     **/
    private BigDecimal peso = null;

    @XmlElement(name = "tratamentoAdm")
    @ApiModelProperty(value = "Indica o órgão fiscalizador da mercadoria.<br/>1- Fiscalização ANVISA<br/>2 - Fiscalização VIGIAGRO/MAPA<br/>3 - Fiscalização RFB<br/>4 - Fiscalização VIGIAGRO/MAPA e Anvisa<br/>5 - Fiscalização VIGIAGRO/MAPA e RFB<br/>6 - Fiscalização Anvisa e RFB<br/>7 - Fiscalização VIGIAGRO/MAPA, Anvisa e RFB<br/>8 - Fiscalização IBAMA<br/>9 - Fiscalização IBAMA e ANVISA<br/>10 - Fiscalização IBAMA e VIGIAGRO/MAPA<br/>11 - Fiscalização IBAMA e RFB<br/>12 - Fiscalização IBAMA, VIGIAGRO/MAPA e ANVISA<br/>13 - Fiscalização IBAMA, VIGIAGRO/MAPA e RFB<br/>14 - Fiscalização IBAMA, ANVISA e RFB<br/>15 - Fiscalização IBAMA, ANVISA, VIGIAGRO/MAPA e RFB")
    /**
     * Indica o órgão fiscalizador da mercadoria.<br/>1- Fiscalização ANVISA<br/>2 - Fiscalização VIGIAGRO/MAPA<br/>3 - Fiscalização RFB<br/>4 - Fiscalização VIGIAGRO/MAPA e Anvisa<br/>5 - Fiscalização VIGIAGRO/MAPA e RFB<br/>6 - Fiscalização Anvisa e RFB<br/>7 - Fiscalização VIGIAGRO/MAPA, Anvisa e RFB<br/>8 - Fiscalização IBAMA<br/>9 - Fiscalização IBAMA e ANVISA<br/>10 - Fiscalização IBAMA e VIGIAGRO/MAPA<br/>11 - Fiscalização IBAMA e RFB<br/>12 - Fiscalização IBAMA, VIGIAGRO/MAPA e ANVISA<br/>13 - Fiscalização IBAMA, VIGIAGRO/MAPA e RFB<br/>14 - Fiscalização IBAMA, ANVISA e RFB<br/>15 - Fiscalização IBAMA, ANVISA, VIGIAGRO/MAPA e RFB
     **/
    private Integer tratamentoAdm = null;

    @XmlElement(name = "codElementoNcm")
    @ApiModelProperty(value = "Classificação da mercadoria segundo a NCM. Caracteres numéricos com 6 ou 8 dígitos.")
    /**
     * Classificação da mercadoria segundo a NCM. Caracteres numéricos com 6 ou 8 dígitos.
     **/
    private String codElementoNcm = null;

    @XmlElement(name = "getcClassTrib")
    @ApiModelProperty(value = "Código de Classificação Tributária. Detalha o enquadramento tributário de produtos e serviços para IBS/CBS. Caracteres numéricos com 6 dígitos.")
    /**
     * Código de Classificação Tributária. Detalha o enquadramento tributário de produtos e serviços para IBS/CBS. Caracteres numéricos com 6 dígitos.
     **/
    private String getcClassTrib = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(value = "Especifica a descrição da mercadoria. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Especifica a descrição da mercadoria. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String descricao = null;

    @XmlElement(name = "valorFreteReal")
    @ApiModelProperty(value = "Valor do Frete da mercadoria em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da mercadoria em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorFreteReal = null;

    @XmlElement(name = "valorCBS")
    @ApiModelProperty(value = "Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBS = null;

    @XmlElement(name = "valorIBSEstadual")
    @ApiModelProperty(value = "Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSEstadual = null;

    @XmlElement(name = "valorIBSMunicipal")
    @ApiModelProperty(value = "Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSMunicipal = null;

    @XmlElement(name = "aliquotaCBS")
    @ApiModelProperty(value = "Alíquota CBS. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Alíquota CBS. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal aliquotaCBS = null;

    @XmlElement(name = "aliquotaIBSEstadual")
    @ApiModelProperty(value = "Alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal aliquotaIBSEstadual = null;

    @XmlElement(name = "aliquotaIBSMunicipal")
    @ApiModelProperty(value = "Alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal aliquotaIBSMunicipal = null;

    @XmlElement(name = "reducaoCBS")
    @ApiModelProperty(value = "Redução da alíquota CBS. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Redução da alíquota CBS. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal reducaoCBS = null;

    @XmlElement(name = "reducaoIBSEstadual")
    @ApiModelProperty(value = "Redução da alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Redução da alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal reducaoIBSEstadual = null;

    @XmlElement(name = "reducaoIBSMunicipal")
    @ApiModelProperty(value = "Redução da alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Redução da alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal reducaoIBSMunicipal = null;

    @XmlElement(name = "valorII")
    @ApiModelProperty(value = "Imposto de importacao da mercadoria em reais.")
    @Valid
    /**
     * Imposto de importacao da mercadoria em reais.
     **/
    private BigDecimal valorII = null;

    @XmlElement(name = "aliquotaII")
    @ApiModelProperty(value = "Aliquota do regime tributario (0.6 representa 60%).")
    @Valid
    /**
     * Aliquota do regime tributario (0.6 representa 60%).
     **/
    private BigDecimal aliquotaII = null;

    @XmlElement(name = "valorDescontoIIDolar")
    @ApiModelProperty(value = "Desconto de II da mercadoria em dolares.")
    @Valid
    /**
     * Desconto de II da mercadoria em dolares.
     **/
    private BigDecimal valorDescontoIIDolar = null;

    /**
     * Número sequencial de mercadoria enviado para uma determinada remessa. Este número é importante, pois será utilizado quando do envio da retificação do Lote de Declarações, para determinar qual mercadoria está sendo retificada. Valor sequencial, diário, com 5 dígitos numéricos.
     *
     * @return sequencia
     **/
    @JsonProperty("sequencia")
    public String getSequencia() {
        return sequencia;
    }

    public void setSequencia(String sequencia) {
        this.sequencia = sequencia;
    }

    public ResultadoConsultaMercadoriaDTO sequencia(String sequencia) {
        this.sequencia = sequencia;
        return this;
    }

    /**
     * Especifica o regime de tributação ao qual a mercadoria está suscetível, como: imune, isento ou Tributação Simplificada. Valores de acordo com a tabela de domínio “Tabela de Tipos de Regime de Tributação”.
     *
     * @return regimeTributacao
     **/
    @JsonProperty("regimeTributacao")
    public Integer getRegimeTributacao() {
        return regimeTributacao;
    }

    public void setRegimeTributacao(Integer regimeTributacao) {
        this.regimeTributacao = regimeTributacao;
    }

    public ResultadoConsultaMercadoriaDTO regimeTributacao(Integer regimeTributacao) {
        this.regimeTributacao = regimeTributacao;
        return this;
    }

    /**
     * Valor total da mercadoria. Número fracionário com 2 dígitos após o ponto.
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

    public ResultadoConsultaMercadoriaDTO valor(BigDecimal valor) {
        this.valor = valor;
        return this;
    }

    /**
     * Código da moeda referente ao valor da mercadoria. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.
     *
     * @return moeda
     **/
    @JsonProperty("moeda")
    public String getMoeda() {
        return moeda;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    public ResultadoConsultaMercadoriaDTO moeda(String moeda) {
        this.moeda = moeda;
        return this;
    }

    /**
     * Define a unidade de medida em que a mercadoria é mensurada. Valores de acordo com a tabela de domínio Unidade de Medida do Mercosul do sistema Siscomex Tabelas.
     *
     * @return unidade
     **/
    @JsonProperty("unidade")
    public Integer getUnidade() {
        return unidade;
    }

    public void setUnidade(Integer unidade) {
        this.unidade = unidade;
    }

    public ResultadoConsultaMercadoriaDTO unidade(Integer unidade) {
        this.unidade = unidade;
        return this;
    }

    /**
     * Define o número de itens presentes da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 6 dígitos antes do ponto e 2 dígitos após o ponto.
     *
     * @return quantidade
     **/
    @JsonProperty("quantidade")
    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
    }

    public ResultadoConsultaMercadoriaDTO quantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
        return this;
    }

    /**
     * Peso em quilogramas da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto.
     *
     * @return peso
     **/
    @JsonProperty("peso")
    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public ResultadoConsultaMercadoriaDTO peso(BigDecimal peso) {
        this.peso = peso;
        return this;
    }

    /**
     * Indica o órgão fiscalizador da mercadoria.&lt;br/&gt;1- Fiscalização ANVISA&lt;br/&gt;2 - Fiscalização VIGIAGRO/MAPA&lt;br/&gt;3 - Fiscalização RFB&lt;br/&gt;4 - Fiscalização VIGIAGRO/MAPA e Anvisa&lt;br/&gt;5 - Fiscalização VIGIAGRO/MAPA e RFB&lt;br/&gt;6 - Fiscalização Anvisa e RFB&lt;br/&gt;7 - Fiscalização VIGIAGRO/MAPA, Anvisa e RFB&lt;br/&gt;8 - Fiscalização IBAMA&lt;br/&gt;9 - Fiscalização IBAMA e ANVISA&lt;br/&gt;10 - Fiscalização IBAMA e VIGIAGRO/MAPA&lt;br/&gt;11 - Fiscalização IBAMA e RFB&lt;br/&gt;12 - Fiscalização IBAMA, VIGIAGRO/MAPA e ANVISA&lt;br/&gt;13 - Fiscalização IBAMA, VIGIAGRO/MAPA e RFB&lt;br/&gt;14 - Fiscalização IBAMA, ANVISA e RFB&lt;br/&gt;15 - Fiscalização IBAMA, ANVISA, VIGIAGRO/MAPA e RFB
     *
     * @return tratamentoAdm
     **/
    @JsonProperty("tratamentoAdm")
    public Integer getTratamentoAdm() {
        return tratamentoAdm;
    }

    public void setTratamentoAdm(Integer tratamentoAdm) {
        this.tratamentoAdm = tratamentoAdm;
    }

    public ResultadoConsultaMercadoriaDTO tratamentoAdm(Integer tratamentoAdm) {
        this.tratamentoAdm = tratamentoAdm;
        return this;
    }

    /**
     * Classificação da mercadoria segundo a NCM. Caracteres numéricos com 6 ou 8 dígitos.
     *
     * @return codElementoNcm
     **/
    @JsonProperty("codElementoNcm")
    public String getCodElementoNcm() {
        return codElementoNcm;
    }

    public void setCodElementoNcm(String codElementoNcm) {
        this.codElementoNcm = codElementoNcm;
    }

    public ResultadoConsultaMercadoriaDTO codElementoNcm(String codElementoNcm) {
        this.codElementoNcm = codElementoNcm;
        return this;
    }

    /**
     * Código de Classificação Tributária. Detalha o enquadramento tributário de produtos e serviços para IBS/CBS. Caracteres numéricos com 6 dígitos.
     *
     * @return getcClassTrib
     **/
    @JsonProperty("getcClassTrib")
    public String getGetcClassTrib() {
        return getcClassTrib;
    }

    public void setGetcClassTrib(String getcClassTrib) {
        this.getcClassTrib = getcClassTrib;
    }

    public ResultadoConsultaMercadoriaDTO getcClassTrib(String getcClassTrib) {
        this.getcClassTrib = getcClassTrib;
        return this;
    }

    /**
     * Especifica a descrição da mercadoria. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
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

    public ResultadoConsultaMercadoriaDTO descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * Valor do Frete da mercadoria em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorFreteReal
     **/
    @JsonProperty("valorFreteReal")
    public BigDecimal getValorFreteReal() {
        return valorFreteReal;
    }

    public void setValorFreteReal(BigDecimal valorFreteReal) {
        this.valorFreteReal = valorFreteReal;
    }

    public ResultadoConsultaMercadoriaDTO valorFreteReal(BigDecimal valorFreteReal) {
        this.valorFreteReal = valorFreteReal;
        return this;
    }

    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorCBS
     **/
    @JsonProperty("valorCBS")
    public BigDecimal getValorCBS() {
        return valorCBS;
    }

    public void setValorCBS(BigDecimal valorCBS) {
        this.valorCBS = valorCBS;
    }

    public ResultadoConsultaMercadoriaDTO valorCBS(BigDecimal valorCBS) {
        this.valorCBS = valorCBS;
        return this;
    }

    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSEstadual
     **/
    @JsonProperty("valorIBSEstadual")
    public BigDecimal getValorIBSEstadual() {
        return valorIBSEstadual;
    }

    public void setValorIBSEstadual(BigDecimal valorIBSEstadual) {
        this.valorIBSEstadual = valorIBSEstadual;
    }

    public ResultadoConsultaMercadoriaDTO valorIBSEstadual(BigDecimal valorIBSEstadual) {
        this.valorIBSEstadual = valorIBSEstadual;
        return this;
    }

    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSMunicipal
     **/
    @JsonProperty("valorIBSMunicipal")
    public BigDecimal getValorIBSMunicipal() {
        return valorIBSMunicipal;
    }

    public void setValorIBSMunicipal(BigDecimal valorIBSMunicipal) {
        this.valorIBSMunicipal = valorIBSMunicipal;
    }

    public ResultadoConsultaMercadoriaDTO valorIBSMunicipal(BigDecimal valorIBSMunicipal) {
        this.valorIBSMunicipal = valorIBSMunicipal;
        return this;
    }

    /**
     * Alíquota CBS. Número fracionário com 5 dígitos após o ponto.
     *
     * @return aliquotaCBS
     **/
    @JsonProperty("aliquotaCBS")
    public BigDecimal getAliquotaCBS() {
        return aliquotaCBS;
    }

    public void setAliquotaCBS(BigDecimal aliquotaCBS) {
        this.aliquotaCBS = aliquotaCBS;
    }

    public ResultadoConsultaMercadoriaDTO aliquotaCBS(BigDecimal aliquotaCBS) {
        this.aliquotaCBS = aliquotaCBS;
        return this;
    }

    /**
     * Alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.
     *
     * @return aliquotaIBSEstadual
     **/
    @JsonProperty("aliquotaIBSEstadual")
    public BigDecimal getAliquotaIBSEstadual() {
        return aliquotaIBSEstadual;
    }

    public void setAliquotaIBSEstadual(BigDecimal aliquotaIBSEstadual) {
        this.aliquotaIBSEstadual = aliquotaIBSEstadual;
    }

    public ResultadoConsultaMercadoriaDTO aliquotaIBSEstadual(BigDecimal aliquotaIBSEstadual) {
        this.aliquotaIBSEstadual = aliquotaIBSEstadual;
        return this;
    }

    /**
     * Alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.
     *
     * @return aliquotaIBSMunicipal
     **/
    @JsonProperty("aliquotaIBSMunicipal")
    public BigDecimal getAliquotaIBSMunicipal() {
        return aliquotaIBSMunicipal;
    }

    public void setAliquotaIBSMunicipal(BigDecimal aliquotaIBSMunicipal) {
        this.aliquotaIBSMunicipal = aliquotaIBSMunicipal;
    }

    public ResultadoConsultaMercadoriaDTO aliquotaIBSMunicipal(BigDecimal aliquotaIBSMunicipal) {
        this.aliquotaIBSMunicipal = aliquotaIBSMunicipal;
        return this;
    }

    /**
     * Redução da alíquota CBS. Número fracionário com 5 dígitos após o ponto.
     *
     * @return reducaoCBS
     **/
    @JsonProperty("reducaoCBS")
    public BigDecimal getReducaoCBS() {
        return reducaoCBS;
    }

    public void setReducaoCBS(BigDecimal reducaoCBS) {
        this.reducaoCBS = reducaoCBS;
    }

    public ResultadoConsultaMercadoriaDTO reducaoCBS(BigDecimal reducaoCBS) {
        this.reducaoCBS = reducaoCBS;
        return this;
    }

    /**
     * Redução da alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.
     *
     * @return reducaoIBSEstadual
     **/
    @JsonProperty("reducaoIBSEstadual")
    public BigDecimal getReducaoIBSEstadual() {
        return reducaoIBSEstadual;
    }

    public void setReducaoIBSEstadual(BigDecimal reducaoIBSEstadual) {
        this.reducaoIBSEstadual = reducaoIBSEstadual;
    }

    public ResultadoConsultaMercadoriaDTO reducaoIBSEstadual(BigDecimal reducaoIBSEstadual) {
        this.reducaoIBSEstadual = reducaoIBSEstadual;
        return this;
    }

    /**
     * Redução da alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.
     *
     * @return reducaoIBSMunicipal
     **/
    @JsonProperty("reducaoIBSMunicipal")
    public BigDecimal getReducaoIBSMunicipal() {
        return reducaoIBSMunicipal;
    }

    public void setReducaoIBSMunicipal(BigDecimal reducaoIBSMunicipal) {
        this.reducaoIBSMunicipal = reducaoIBSMunicipal;
    }

    public ResultadoConsultaMercadoriaDTO reducaoIBSMunicipal(BigDecimal reducaoIBSMunicipal) {
        this.reducaoIBSMunicipal = reducaoIBSMunicipal;
        return this;
    }

    /**
     * Imposto de importacao da mercadoria em reais.
     *
     * @return valorII
     **/
    @JsonProperty("valorII")
    public BigDecimal getValorII() {
        return valorII;
    }

    public void setValorII(BigDecimal valorII) {
        this.valorII = valorII;
    }

    public ResultadoConsultaMercadoriaDTO valorII(BigDecimal valorII) {
        this.valorII = valorII;
        return this;
    }

    /**
     * Aliquota do regime tributario (0.6 representa 60%).
     *
     * @return aliquotaII
     **/
    @JsonProperty("aliquotaII")
    public BigDecimal getAliquotaII() {
        return aliquotaII;
    }

    public void setAliquotaII(BigDecimal aliquotaII) {
        this.aliquotaII = aliquotaII;
    }

    public ResultadoConsultaMercadoriaDTO aliquotaII(BigDecimal aliquotaII) {
        this.aliquotaII = aliquotaII;
        return this;
    }

    /**
     * Desconto de II da mercadoria em dolares.
     *
     * @return valorDescontoIIDolar
     **/
    @JsonProperty("valorDescontoIIDolar")
    public BigDecimal getValorDescontoIIDolar() {
        return valorDescontoIIDolar;
    }

    public void setValorDescontoIIDolar(BigDecimal valorDescontoIIDolar) {
        this.valorDescontoIIDolar = valorDescontoIIDolar;
    }

    public ResultadoConsultaMercadoriaDTO valorDescontoIIDolar(BigDecimal valorDescontoIIDolar) {
        this.valorDescontoIIDolar = valorDescontoIIDolar;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaMercadoriaDTO {\n" +
                "    sequencia: " + toIndentedString(sequencia) + "\n" +
                "    regimeTributacao: " + toIndentedString(regimeTributacao) + "\n" +
                "    valor: " + toIndentedString(valor) + "\n" +
                "    moeda: " + toIndentedString(moeda) + "\n" +
                "    unidade: " + toIndentedString(unidade) + "\n" +
                "    quantidade: " + toIndentedString(quantidade) + "\n" +
                "    peso: " + toIndentedString(peso) + "\n" +
                "    tratamentoAdm: " + toIndentedString(tratamentoAdm) + "\n" +
                "    codElementoNcm: " + toIndentedString(codElementoNcm) + "\n" +
                "    getcClassTrib: " + toIndentedString(getcClassTrib) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    valorFreteReal: " + toIndentedString(valorFreteReal) + "\n" +
                "    valorCBS: " + toIndentedString(valorCBS) + "\n" +
                "    valorIBSEstadual: " + toIndentedString(valorIBSEstadual) + "\n" +
                "    valorIBSMunicipal: " + toIndentedString(valorIBSMunicipal) + "\n" +
                "    aliquotaCBS: " + toIndentedString(aliquotaCBS) + "\n" +
                "    aliquotaIBSEstadual: " + toIndentedString(aliquotaIBSEstadual) + "\n" +
                "    aliquotaIBSMunicipal: " + toIndentedString(aliquotaIBSMunicipal) + "\n" +
                "    reducaoCBS: " + toIndentedString(reducaoCBS) + "\n" +
                "    reducaoIBSEstadual: " + toIndentedString(reducaoIBSEstadual) + "\n" +
                "    reducaoIBSMunicipal: " + toIndentedString(reducaoIBSMunicipal) + "\n" +
                "    valorII: " + toIndentedString(valorII) + "\n" +
                "    aliquotaII: " + toIndentedString(aliquotaII) + "\n" +
                "    valorDescontoIIDolar: " + toIndentedString(valorDescontoIIDolar) + "\n" +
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
