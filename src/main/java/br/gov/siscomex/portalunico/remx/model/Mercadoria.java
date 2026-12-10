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
@XmlType(name = "Mercadoria", propOrder =
        {"sequencia", "descricaoMercadoria", "quantidadeMercadoria", "unidadeMedidaMercadoria", "peso", "valorTotalMercadoria", "moedaMercadoria", "regimeTributacao", "codElementoNCM", "cClassTrib", "tratamentoAdm"
        })

@XmlRootElement(name = "Mercadoria")
public class Mercadoria {

    @XmlElement(name = "sequencia")
    @ApiModelProperty(example = "1", value = "Número sequencial de mercadoria enviado para uma determinada remessa. Este número é importante, pois será utilizado quando do envio da retificação do Lote de Declarações, para determinar qual mercadoria está sendo retificada. Valor sequencial, diário, com 5 dígitos numéricos.")
    /**
     * Número sequencial de mercadoria enviado para uma determinada remessa. Este número é importante, pois será utilizado quando do envio da retificação do Lote de Declarações, para determinar qual mercadoria está sendo retificada. Valor sequencial, diário, com 5 dígitos numéricos.
     **/
    private String sequencia = null;

    @XmlElement(name = "descricaoMercadoria")
    @ApiModelProperty(example = "Relógio de pulso", value = "Especifica a descrição da mercadoria. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Especifica a descrição da mercadoria. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String descricaoMercadoria = null;

    @XmlElement(name = "quantidadeMercadoria")
    @ApiModelProperty(example = "10", value = "Define o número de itens presentes da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 6 dígitos antes do ponto e 2 dígitos após o ponto.")
    @Valid
    /**
     * Define o número de itens presentes da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 6 dígitos antes do ponto e 2 dígitos após o ponto.
     **/
    private BigDecimal quantidadeMercadoria = null;

    @XmlElement(name = "unidadeMedidaMercadoria")
    @ApiModelProperty(example = "13", value = "Define a unidade de medida em que a mercadoria é mensurada. Valores de acordo com a tabela de domínio Unidade de Medida do Mercosul do sistema Siscomex Tabelas.")
    /**
     * Define a unidade de medida em que a mercadoria é mensurada. Valores de acordo com a tabela de domínio Unidade de Medida do Mercosul do sistema Siscomex Tabelas.
     **/
    private Integer unidadeMedidaMercadoria = null;

    @XmlElement(name = "peso")
    @ApiModelProperty(example = "2.5", value = "Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.")
    @Valid
    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
     **/
    private BigDecimal peso = null;

    @XmlElement(name = "valorTotalMercadoria")
    @ApiModelProperty(example = "500.0", value = "Valor total da mercadoria. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da mercadoria. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalMercadoria = null;

    @XmlElement(name = "moedaMercadoria")
    @ApiModelProperty(example = "220", value = "Código da moeda referente ao valor da mercadoria. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.")
    /**
     * Código da moeda referente ao valor da mercadoria. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.
     **/
    private String moedaMercadoria = null;

    @XmlElement(name = "regimeTributacao")
    @ApiModelProperty(example = "1", value = "Especifica o regime de tributação ao qual a mercadoria está suscetível, como: imune, isento ou Tributação Simplificada. Valores de acordo com a tabela de domínio “Tabela de Tipos de Regime de Tributação”.")
    /**
     * Especifica o regime de tributação ao qual a mercadoria está suscetível, como: imune, isento ou Tributação Simplificada. Valores de acordo com a tabela de domínio “Tabela de Tipos de Regime de Tributação”.
     **/
    private Integer regimeTributacao = null;

    @XmlElement(name = "codElementoNCM")
    @ApiModelProperty(example = "9102.11.00", value = "Classificação da mercadoria segundo a NCM. Caracteres numéricos com 6 ou 8 dígitos.")
    /**
     * Classificação da mercadoria segundo a NCM. Caracteres numéricos com 6 ou 8 dígitos.
     **/
    private String codElementoNCM = null;

    @XmlElement(name = "cClassTrib")
    @ApiModelProperty(example = "123456", value = "Código de Classificação Tributária. Detalha o enquadramento tributário de produtos e serviços para IBS/CBS. Caracteres numéricos com 6 dígitos.")
    /**
     * Código de Classificação Tributária. Detalha o enquadramento tributário de produtos e serviços para IBS/CBS. Caracteres numéricos com 6 dígitos.
     **/
    private String cClassTrib = null;

    @XmlElement(name = "tratamentoAdm")
    @ApiModelProperty(example = "01", value = "Indica o órgão fiscalizador da mercadoria.<br/>1- Fiscalização ANVISA<br/>2 - Fiscalização VIGIAGRO/MAPA<br/>3 - Fiscalização RFB<br/>4 - Fiscalização VIGIAGRO/MAPA e Anvisa<br/>5 - Fiscalização VIGIAGRO/MAPA e RFB<br/>6 - Fiscalização Anvisa e RFB<br/>7 - Fiscalização VIGIAGRO/MAPA, Anvisa e RFB<br/>8 - Fiscalização IBAMA<br/>9 - Fiscalização IBAMA e ANVISA<br/>10 - Fiscalização IBAMA e VIGIAGRO/MAPA<br/>11 - Fiscalização IBAMA e RFB<br/>12 - Fiscalização IBAMA, VIGIAGRO/MAPA e ANVISA<br/>13 - Fiscalização IBAMA, VIGIAGRO/MAPA e RFB<br/>14 - Fiscalização IBAMA, ANVISA e RFB<br/>15 - Fiscalização IBAMA, ANVISA, VIGIAGRO/MAPA e RFB")
    /**
     * Indica o órgão fiscalizador da mercadoria.<br/>1- Fiscalização ANVISA<br/>2 - Fiscalização VIGIAGRO/MAPA<br/>3 - Fiscalização RFB<br/>4 - Fiscalização VIGIAGRO/MAPA e Anvisa<br/>5 - Fiscalização VIGIAGRO/MAPA e RFB<br/>6 - Fiscalização Anvisa e RFB<br/>7 - Fiscalização VIGIAGRO/MAPA, Anvisa e RFB<br/>8 - Fiscalização IBAMA<br/>9 - Fiscalização IBAMA e ANVISA<br/>10 - Fiscalização IBAMA e VIGIAGRO/MAPA<br/>11 - Fiscalização IBAMA e RFB<br/>12 - Fiscalização IBAMA, VIGIAGRO/MAPA e ANVISA<br/>13 - Fiscalização IBAMA, VIGIAGRO/MAPA e RFB<br/>14 - Fiscalização IBAMA, ANVISA e RFB<br/>15 - Fiscalização IBAMA, ANVISA, VIGIAGRO/MAPA e RFB
     **/
    private String tratamentoAdm = null;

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

    public Mercadoria sequencia(String sequencia) {
        this.sequencia = sequencia;
        return this;
    }

    /**
     * Especifica a descrição da mercadoria. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return descricaoMercadoria
     **/
    @JsonProperty("descricaoMercadoria")
    public String getDescricaoMercadoria() {
        return descricaoMercadoria;
    }

    public void setDescricaoMercadoria(String descricaoMercadoria) {
        this.descricaoMercadoria = descricaoMercadoria;
    }

    public Mercadoria descricaoMercadoria(String descricaoMercadoria) {
        this.descricaoMercadoria = descricaoMercadoria;
        return this;
    }

    /**
     * Define o número de itens presentes da mercadoria. Número fracionário, maior que zero, aceitando no máximo até 6 dígitos antes do ponto e 2 dígitos após o ponto.
     *
     * @return quantidadeMercadoria
     **/
    @JsonProperty("quantidadeMercadoria")
    public BigDecimal getQuantidadeMercadoria() {
        return quantidadeMercadoria;
    }

    public void setQuantidadeMercadoria(BigDecimal quantidadeMercadoria) {
        this.quantidadeMercadoria = quantidadeMercadoria;
    }

    public Mercadoria quantidadeMercadoria(BigDecimal quantidadeMercadoria) {
        this.quantidadeMercadoria = quantidadeMercadoria;
        return this;
    }

    /**
     * Define a unidade de medida em que a mercadoria é mensurada. Valores de acordo com a tabela de domínio Unidade de Medida do Mercosul do sistema Siscomex Tabelas.
     *
     * @return unidadeMedidaMercadoria
     **/
    @JsonProperty("unidadeMedidaMercadoria")
    public Integer getUnidadeMedidaMercadoria() {
        return unidadeMedidaMercadoria;
    }

    public void setUnidadeMedidaMercadoria(Integer unidadeMedidaMercadoria) {
        this.unidadeMedidaMercadoria = unidadeMedidaMercadoria;
    }

    public Mercadoria unidadeMedidaMercadoria(Integer unidadeMedidaMercadoria) {
        this.unidadeMedidaMercadoria = unidadeMedidaMercadoria;
        return this;
    }

    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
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

    public Mercadoria peso(BigDecimal peso) {
        this.peso = peso;
        return this;
    }

    /**
     * Valor total da mercadoria. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalMercadoria
     **/
    @JsonProperty("valorTotalMercadoria")
    public BigDecimal getValorTotalMercadoria() {
        return valorTotalMercadoria;
    }

    public void setValorTotalMercadoria(BigDecimal valorTotalMercadoria) {
        this.valorTotalMercadoria = valorTotalMercadoria;
    }

    public Mercadoria valorTotalMercadoria(BigDecimal valorTotalMercadoria) {
        this.valorTotalMercadoria = valorTotalMercadoria;
        return this;
    }

    /**
     * Código da moeda referente ao valor da mercadoria. Valores de acordo com a tabela de domínio. O código de moeda contido no arquivo deve ter exatamente 3 dígitos.
     *
     * @return moedaMercadoria
     **/
    @JsonProperty("moedaMercadoria")
    public String getMoedaMercadoria() {
        return moedaMercadoria;
    }

    public void setMoedaMercadoria(String moedaMercadoria) {
        this.moedaMercadoria = moedaMercadoria;
    }

    public Mercadoria moedaMercadoria(String moedaMercadoria) {
        this.moedaMercadoria = moedaMercadoria;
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

    public Mercadoria regimeTributacao(Integer regimeTributacao) {
        this.regimeTributacao = regimeTributacao;
        return this;
    }

    /**
     * Classificação da mercadoria segundo a NCM. Caracteres numéricos com 6 ou 8 dígitos.
     *
     * @return codElementoNCM
     **/
    @JsonProperty("codElementoNCM")
    public String getCodElementoNCM() {
        return codElementoNCM;
    }

    public void setCodElementoNCM(String codElementoNCM) {
        this.codElementoNCM = codElementoNCM;
    }

    public Mercadoria codElementoNCM(String codElementoNCM) {
        this.codElementoNCM = codElementoNCM;
        return this;
    }

    /**
     * Código de Classificação Tributária. Detalha o enquadramento tributário de produtos e serviços para IBS/CBS. Caracteres numéricos com 6 dígitos.
     *
     * @return cClassTrib
     **/
    @JsonProperty("cClassTrib")
    public String getCClassTrib() {
        return cClassTrib;
    }

    public void setCClassTrib(String cClassTrib) {
        this.cClassTrib = cClassTrib;
    }

    public Mercadoria cClassTrib(String cClassTrib) {
        this.cClassTrib = cClassTrib;
        return this;
    }

    /**
     * Indica o órgão fiscalizador da mercadoria.&lt;br/&gt;1- Fiscalização ANVISA&lt;br/&gt;2 - Fiscalização VIGIAGRO/MAPA&lt;br/&gt;3 - Fiscalização RFB&lt;br/&gt;4 - Fiscalização VIGIAGRO/MAPA e Anvisa&lt;br/&gt;5 - Fiscalização VIGIAGRO/MAPA e RFB&lt;br/&gt;6 - Fiscalização Anvisa e RFB&lt;br/&gt;7 - Fiscalização VIGIAGRO/MAPA, Anvisa e RFB&lt;br/&gt;8 - Fiscalização IBAMA&lt;br/&gt;9 - Fiscalização IBAMA e ANVISA&lt;br/&gt;10 - Fiscalização IBAMA e VIGIAGRO/MAPA&lt;br/&gt;11 - Fiscalização IBAMA e RFB&lt;br/&gt;12 - Fiscalização IBAMA, VIGIAGRO/MAPA e ANVISA&lt;br/&gt;13 - Fiscalização IBAMA, VIGIAGRO/MAPA e RFB&lt;br/&gt;14 - Fiscalização IBAMA, ANVISA e RFB&lt;br/&gt;15 - Fiscalização IBAMA, ANVISA, VIGIAGRO/MAPA e RFB
     *
     * @return tratamentoAdm
     **/
    @JsonProperty("tratamentoAdm")
    public String getTratamentoAdm() {
        return tratamentoAdm;
    }

    public void setTratamentoAdm(String tratamentoAdm) {
        this.tratamentoAdm = tratamentoAdm;
    }

    public Mercadoria tratamentoAdm(String tratamentoAdm) {
        this.tratamentoAdm = tratamentoAdm;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Mercadoria {\n" +
                "    sequencia: " + toIndentedString(sequencia) + "\n" +
                "    descricaoMercadoria: " + toIndentedString(descricaoMercadoria) + "\n" +
                "    quantidadeMercadoria: " + toIndentedString(quantidadeMercadoria) + "\n" +
                "    unidadeMedidaMercadoria: " + toIndentedString(unidadeMedidaMercadoria) + "\n" +
                "    peso: " + toIndentedString(peso) + "\n" +
                "    valorTotalMercadoria: " + toIndentedString(valorTotalMercadoria) + "\n" +
                "    moedaMercadoria: " + toIndentedString(moedaMercadoria) + "\n" +
                "    regimeTributacao: " + toIndentedString(regimeTributacao) + "\n" +
                "    codElementoNCM: " + toIndentedString(codElementoNCM) + "\n" +
                "    cClassTrib: " + toIndentedString(cClassTrib) + "\n" +
                "    tratamentoAdm: " + toIndentedString(tratamentoAdm) + "\n" +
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
