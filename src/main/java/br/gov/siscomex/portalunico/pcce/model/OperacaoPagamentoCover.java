package br.gov.siscomex.portalunico.pcce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OperacaoPagamentoCover", propOrder =
        {"cnpjCpfContribuinte", "cnpjCpfImportador", "contaBancaria", "cpfRepresentante", "dataHora", "id", "numRefDebito", "numeroOperacaoOrigem", "situacao", "tipoOperacaoOrigem", "tipoTributo", "valorTotal"
        })

@XmlRootElement(name = "OperacaoPagamentoCover")
/**
 * Dados de uma operação de pagamento realizada pelo importador
 **/
@ApiModel(description = "Dados de uma operação de pagamento realizada pelo importador")
public class OperacaoPagamentoCover {

    @XmlElement(name = "cnpjCpfContribuinte")
    @ApiModelProperty(example = "12345678000199", value = "CNPJ/CPF do contribuinte.")
    /**
     * CNPJ/CPF do contribuinte.
     **/
    private String cnpjCpfContribuinte = null;

    @XmlElement(name = "cnpjCpfImportador")
    @ApiModelProperty(example = "12345678000199", value = "CNPJ/CPF do importador<br>Formato: 'NNNNNNNNNNNNNN'")
    /**
     * CNPJ/CPF do importador<br>Formato: 'NNNNNNNNNNNNNN'
     **/
    private String cnpjCpfImportador = null;

    @XmlElement(name = "contaBancaria")
    @ApiModelProperty(value = "")
    @Valid
    private ContaBancariaPagamentoCover contaBancaria = null;

    @XmlElement(name = "cpfRepresentante")
    @ApiModelProperty(example = "12345678901", value = "CPF do Representante (usuário que realizou o pagamento)<br>Formato: 'NNNNNNNNNNN'")
    /**
     * CPF do Representante (usuário que realizou o pagamento)<br>Formato: 'NNNNNNNNNNN'
     **/
    private String cpfRepresentante = null;

    @XmlElement(name = "dataHora")
    @ApiModelProperty(example = "2026-07-29T10:30:00-0300", value = "Data e hora da realização do pagamento<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'")
    /**
     * Data e hora da realização do pagamento<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'
     **/
    private String dataHora = null;

    @XmlElement(name = "id")
    @ApiModelProperty(example = "-1234", value = "Identificação única da solicitação de pagamento. IDs positivos identificam pagamentos processados pelo sistema DARA. IDs negativos identificam pagamentos processados pela rotina de débito automático Siscomex. ")
    /**
     * Identificação única da solicitação de pagamento. IDs positivos identificam pagamentos processados pelo sistema DARA. IDs negativos identificam pagamentos processados pela rotina de débito automático Siscomex.
     **/
    private Long id = null;

    @XmlElement(name = "numRefDebito")
    @ApiModelProperty(example = "000000000222666DIMP", value = "Identificador da operação exibido no extrato bancário do importador. Corresponde à Referência de débito do pagamento online ou ao número do protocolo de pagamento/estorno da rotina de débito automático Siscomex.<br>Tamanho máximo: 19 caracteres")
    /**
     * Identificador da operação exibido no extrato bancário do importador. Corresponde à Referência de débito do pagamento online ou ao número do protocolo de pagamento/estorno da rotina de débito automático Siscomex.<br>Tamanho máximo: 19 caracteres
     **/
    private String numRefDebito = null;

    @XmlElement(name = "numeroOperacaoOrigem")
    @ApiModelProperty(example = "26BR00001284844", value = "Número da operação de origem<br>Tamanho máximo: 15 caracteres")
    /**
     * Número da operação de origem<br>Tamanho máximo: 15 caracteres
     **/
    private String numeroOperacaoOrigem = null;


    @XmlType(name = "SituacaoEnum")
    @XmlEnum(String.class)
    public enum SituacaoEnum {

        @XmlEnumValue("SUCESSO")
        @JsonProperty("SUCESSO")
        SUCESSO("SUCESSO"),

        @XmlEnumValue("ERRO")
        @JsonProperty("ERRO")
        ERRO("ERRO");


        private final String value;

        SituacaoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SituacaoEnum fromValue(String v) {
            for (SituacaoEnum b : SituacaoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SituacaoEnum");
        }
    }

    @XmlElement(name = "situacao")
    @ApiModelProperty(example = "SUCESSO", value = "Identificador de situação da operação")
    /**
     * Identificador de situação da operação
     **/
    private SituacaoEnum situacao = null;


    @XmlType(name = "TipoOperacaoOrigemEnum")
    @XmlEnum(String.class)
    public enum TipoOperacaoOrigemEnum {

        @XmlEnumValue("LPCO")
        @JsonProperty("LPCO")
        LPCO("LPCO"),

        @XmlEnumValue("DUIMP")
        @JsonProperty("DUIMP")
        DUIMP("DUIMP");


        private final String value;

        TipoOperacaoOrigemEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoOperacaoOrigemEnum fromValue(String v) {
            for (TipoOperacaoOrigemEnum b : TipoOperacaoOrigemEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoOperacaoOrigemEnum");
        }
    }

    @XmlElement(name = "tipoOperacaoOrigem")
    @ApiModelProperty(example = "DUIMP", value = "Identificador da Operação de Origem")
    /**
     * Identificador da Operação de Origem
     **/
    private TipoOperacaoOrigemEnum tipoOperacaoOrigem = null;


    @XmlType(name = "TipoTributoEnum")
    @XmlEnum(String.class)
    public enum TipoTributoEnum {

        @XmlEnumValue("FEDERAL")
        @JsonProperty("FEDERAL")
        FEDERAL("FEDERAL"),

        @XmlEnumValue("ICMS")
        @JsonProperty("ICMS")
        ICMS("ICMS"),

        @XmlEnumValue("TAXA")
        @JsonProperty("TAXA")
        TAXA("TAXA");


        private final String value;

        TipoTributoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoTributoEnum fromValue(String v) {
            for (TipoTributoEnum b : TipoTributoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoTributoEnum");
        }
    }

    @XmlElement(name = "tipoTributo")
    @ApiModelProperty(example = "FEDERAL", value = "Identificador do Tipo de Tributo")
    /**
     * Identificador do Tipo de Tributo
     **/
    private TipoTributoEnum tipoTributo = null;

    @XmlElement(name = "valorTotal")
    @ApiModelProperty(example = "1500.0", value = "Valor consolidado do pagamento (soma de todos os valores pagos por código de receita)<br>Formato: Decimal, com 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor consolidado do pagamento (soma de todos os valores pagos por código de receita)<br>Formato: Decimal, com 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorTotal = null;

    /**
     * CNPJ/CPF do contribuinte.
     *
     * @return cnpjCpfContribuinte
     **/
    @JsonProperty("cnpjCpfContribuinte")
    public String getCnpjCpfContribuinte() {
        return cnpjCpfContribuinte;
    }

    public void setCnpjCpfContribuinte(String cnpjCpfContribuinte) {
        this.cnpjCpfContribuinte = cnpjCpfContribuinte;
    }

    public OperacaoPagamentoCover cnpjCpfContribuinte(String cnpjCpfContribuinte) {
        this.cnpjCpfContribuinte = cnpjCpfContribuinte;
        return this;
    }

    /**
     * CNPJ/CPF do importador&lt;br&gt;Formato: &#39;NNNNNNNNNNNNNN&#39;
     *
     * @return cnpjCpfImportador
     **/
    @JsonProperty("cnpjCpfImportador")
    public String getCnpjCpfImportador() {
        return cnpjCpfImportador;
    }

    public void setCnpjCpfImportador(String cnpjCpfImportador) {
        this.cnpjCpfImportador = cnpjCpfImportador;
    }

    public OperacaoPagamentoCover cnpjCpfImportador(String cnpjCpfImportador) {
        this.cnpjCpfImportador = cnpjCpfImportador;
        return this;
    }

    /**
     * Get contaBancaria
     *
     * @return contaBancaria
     **/
    @JsonProperty("contaBancaria")
    public ContaBancariaPagamentoCover getContaBancaria() {
        return contaBancaria;
    }

    public void setContaBancaria(ContaBancariaPagamentoCover contaBancaria) {
        this.contaBancaria = contaBancaria;
    }

    public OperacaoPagamentoCover contaBancaria(ContaBancariaPagamentoCover contaBancaria) {
        this.contaBancaria = contaBancaria;
        return this;
    }

    /**
     * CPF do Representante (usuário que realizou o pagamento)&lt;br&gt;Formato: &#39;NNNNNNNNNNN&#39;
     *
     * @return cpfRepresentante
     **/
    @JsonProperty("cpfRepresentante")
    public String getCpfRepresentante() {
        return cpfRepresentante;
    }

    public void setCpfRepresentante(String cpfRepresentante) {
        this.cpfRepresentante = cpfRepresentante;
    }

    public OperacaoPagamentoCover cpfRepresentante(String cpfRepresentante) {
        this.cpfRepresentante = cpfRepresentante;
        return this;
    }

    /**
     * Data e hora da realização do pagamento&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ssZ&#39;
     *
     * @return dataHora
     **/
    @JsonProperty("dataHora")
    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public OperacaoPagamentoCover dataHora(String dataHora) {
        this.dataHora = dataHora;
        return this;
    }

    /**
     * Identificação única da solicitação de pagamento. IDs positivos identificam pagamentos processados pelo sistema DARA. IDs negativos identificam pagamentos processados pela rotina de débito automático Siscomex.
     *
     * @return id
     **/
    @JsonProperty("id")
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OperacaoPagamentoCover id(Long id) {
        this.id = id;
        return this;
    }

    /**
     * Identificador da operação exibido no extrato bancário do importador. Corresponde à Referência de débito do pagamento online ou ao número do protocolo de pagamento/estorno da rotina de débito automático Siscomex.&lt;br&gt;Tamanho máximo: 19 caracteres
     *
     * @return numRefDebito
     **/
    @JsonProperty("numRefDebito")
    public String getNumRefDebito() {
        return numRefDebito;
    }

    public void setNumRefDebito(String numRefDebito) {
        this.numRefDebito = numRefDebito;
    }

    public OperacaoPagamentoCover numRefDebito(String numRefDebito) {
        this.numRefDebito = numRefDebito;
        return this;
    }

    /**
     * Número da operação de origem&lt;br&gt;Tamanho máximo: 15 caracteres
     *
     * @return numeroOperacaoOrigem
     **/
    @JsonProperty("numeroOperacaoOrigem")
    public String getNumeroOperacaoOrigem() {
        return numeroOperacaoOrigem;
    }

    public void setNumeroOperacaoOrigem(String numeroOperacaoOrigem) {
        this.numeroOperacaoOrigem = numeroOperacaoOrigem;
    }

    public OperacaoPagamentoCover numeroOperacaoOrigem(String numeroOperacaoOrigem) {
        this.numeroOperacaoOrigem = numeroOperacaoOrigem;
        return this;
    }

    /**
     * Identificador de situação da operação
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public String getSituacao() {
        if (situacao == null) {
            return null;
        }
        return situacao.value();
    }

    public void setSituacao(SituacaoEnum situacao) {
        this.situacao = situacao;
    }

    public OperacaoPagamentoCover situacao(SituacaoEnum situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Identificador da Operação de Origem
     *
     * @return tipoOperacaoOrigem
     **/
    @JsonProperty("tipoOperacaoOrigem")
    public String getTipoOperacaoOrigem() {
        if (tipoOperacaoOrigem == null) {
            return null;
        }
        return tipoOperacaoOrigem.value();
    }

    public void setTipoOperacaoOrigem(TipoOperacaoOrigemEnum tipoOperacaoOrigem) {
        this.tipoOperacaoOrigem = tipoOperacaoOrigem;
    }

    public OperacaoPagamentoCover tipoOperacaoOrigem(TipoOperacaoOrigemEnum tipoOperacaoOrigem) {
        this.tipoOperacaoOrigem = tipoOperacaoOrigem;
        return this;
    }

    /**
     * Identificador do Tipo de Tributo
     *
     * @return tipoTributo
     **/
    @JsonProperty("tipoTributo")
    public String getTipoTributo() {
        if (tipoTributo == null) {
            return null;
        }
        return tipoTributo.value();
    }

    public void setTipoTributo(TipoTributoEnum tipoTributo) {
        this.tipoTributo = tipoTributo;
    }

    public OperacaoPagamentoCover tipoTributo(TipoTributoEnum tipoTributo) {
        this.tipoTributo = tipoTributo;
        return this;
    }

    /**
     * Valor consolidado do pagamento (soma de todos os valores pagos por código de receita)&lt;br&gt;Formato: Decimal, com 2 casas decimais separadas por ponto.
     *
     * @return valorTotal
     **/
    @JsonProperty("valorTotal")
    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public OperacaoPagamentoCover valorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class OperacaoPagamentoCover {\n" +
                "    cnpjCpfContribuinte: " + toIndentedString(cnpjCpfContribuinte) + "\n" +
                "    cnpjCpfImportador: " + toIndentedString(cnpjCpfImportador) + "\n" +
                "    contaBancaria: " + toIndentedString(contaBancaria) + "\n" +
                "    cpfRepresentante: " + toIndentedString(cpfRepresentante) + "\n" +
                "    dataHora: " + toIndentedString(dataHora) + "\n" +
                "    id: " + toIndentedString(id) + "\n" +
                "    numRefDebito: " + toIndentedString(numRefDebito) + "\n" +
                "    numeroOperacaoOrigem: " + toIndentedString(numeroOperacaoOrigem) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    tipoOperacaoOrigem: " + toIndentedString(tipoOperacaoOrigem) + "\n" +
                "    tipoTributo: " + toIndentedString(tipoTributo) + "\n" +
                "    valorTotal: " + toIndentedString(valorTotal) + "\n" +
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
