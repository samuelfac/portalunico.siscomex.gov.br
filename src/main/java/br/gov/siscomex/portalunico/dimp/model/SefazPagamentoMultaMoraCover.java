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
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazPagamentoMultaMoraCover", propOrder =
        {"bancoMultaMora", "agenciaMultaMora", "contaMultaMora", "codigoReceita", "descricaoReceita", "valorMultaMora", "dataHoraPagamento"
        })

@XmlRootElement(name = "SefazPagamentoMultaMoraCover")
/**
 * Dados de um pagamento de multa de mora
 **/
@ApiModel(description = "Dados de um pagamento de multa de mora")
public class SefazPagamentoMultaMoraCover {

    @XmlElement(name = "bancoMultaMora")
    @ApiModelProperty(example = "001", value = "Código do Banco<br>Valor mínimo: 1<br>Valor máximo: 999")
    /**
     * Código do Banco<br>Valor mínimo: 1<br>Valor máximo: 999
     **/
    private String bancoMultaMora = null;

    @XmlElement(name = "agenciaMultaMora")
    @ApiModelProperty(example = "3521", value = "Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4")
    /**
     * Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4
     **/
    private String agenciaMultaMora = null;

    @XmlElement(name = "contaMultaMora")
    @ApiModelProperty(example = "707070", value = "Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10")
    /**
     * Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10
     **/
    private String contaMultaMora = null;

    @XmlElement(name = "codigoReceita")
    @ApiModelProperty(example = "4600", value = "Código da receita<br>Tamanho: 4<br>Formato: 'NNNN'")
    /**
     * Código da receita<br>Tamanho: 4<br>Formato: 'NNNN'
     **/
    private String codigoReceita = null;

    @XmlElement(name = "descricaoReceita")
    @ApiModelProperty(example = "Multa de mora do imposto de importação", value = "Descrição da receita<br>Tamanho mínimo: 1<br>Tamanho máximo: 50")
    /**
     * Descrição da receita<br>Tamanho mínimo: 1<br>Tamanho máximo: 50
     **/
    private String descricaoReceita = null;

    @XmlElement(name = "valorMultaMora")
    @ApiModelProperty(example = "10.0", value = "Valor pago<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor pago<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorMultaMora = null;

    @XmlElement(name = "dataHoraPagamento")
    @ApiModelProperty(value = "Data e hora do pagamento<br>Formato: 'yyyy-MM-dd'T'HH:mm:ss.SSSZ'")
    /**
     * Data e hora do pagamento<br>Formato: 'yyyy-MM-dd'T'HH:mm:ss.SSSZ'
     **/
    private OffsetDateTime dataHoraPagamento = null;

    /**
     * Código do Banco&lt;br&gt;Valor mínimo: 1&lt;br&gt;Valor máximo: 999
     *
     * @return bancoMultaMora
     **/
    @JsonProperty("bancoMultaMora")
    public String getBancoMultaMora() {
        return bancoMultaMora;
    }

    public void setBancoMultaMora(String bancoMultaMora) {
        this.bancoMultaMora = bancoMultaMora;
    }

    public SefazPagamentoMultaMoraCover bancoMultaMora(String bancoMultaMora) {
        this.bancoMultaMora = bancoMultaMora;
        return this;
    }

    /**
     * Número da agência&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 4
     *
     * @return agenciaMultaMora
     **/
    @JsonProperty("agenciaMultaMora")
    public String getAgenciaMultaMora() {
        return agenciaMultaMora;
    }

    public void setAgenciaMultaMora(String agenciaMultaMora) {
        this.agenciaMultaMora = agenciaMultaMora;
    }

    public SefazPagamentoMultaMoraCover agenciaMultaMora(String agenciaMultaMora) {
        this.agenciaMultaMora = agenciaMultaMora;
        return this;
    }

    /**
     * Número da conta&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 10
     *
     * @return contaMultaMora
     **/
    @JsonProperty("contaMultaMora")
    public String getContaMultaMora() {
        return contaMultaMora;
    }

    public void setContaMultaMora(String contaMultaMora) {
        this.contaMultaMora = contaMultaMora;
    }

    public SefazPagamentoMultaMoraCover contaMultaMora(String contaMultaMora) {
        this.contaMultaMora = contaMultaMora;
        return this;
    }

    /**
     * Código da receita&lt;br&gt;Tamanho: 4&lt;br&gt;Formato: &#39;NNNN&#39;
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

    public SefazPagamentoMultaMoraCover codigoReceita(String codigoReceita) {
        this.codigoReceita = codigoReceita;
        return this;
    }

    /**
     * Descrição da receita&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 50
     *
     * @return descricaoReceita
     **/
    @JsonProperty("descricaoReceita")
    public String getDescricaoReceita() {
        return descricaoReceita;
    }

    public void setDescricaoReceita(String descricaoReceita) {
        this.descricaoReceita = descricaoReceita;
    }

    public SefazPagamentoMultaMoraCover descricaoReceita(String descricaoReceita) {
        this.descricaoReceita = descricaoReceita;
        return this;
    }

    /**
     * Valor pago&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorMultaMora
     **/
    @JsonProperty("valorMultaMora")
    public BigDecimal getValorMultaMora() {
        return valorMultaMora;
    }

    public void setValorMultaMora(BigDecimal valorMultaMora) {
        this.valorMultaMora = valorMultaMora;
    }

    public SefazPagamentoMultaMoraCover valorMultaMora(BigDecimal valorMultaMora) {
        this.valorMultaMora = valorMultaMora;
        return this;
    }

    /**
     * Data e hora do pagamento&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ&#39;
     *
     * @return dataHoraPagamento
     **/
    @JsonProperty("dataHoraPagamento")
    public OffsetDateTime getDataHoraPagamento() {
        return dataHoraPagamento;
    }

    public void setDataHoraPagamento(OffsetDateTime dataHoraPagamento) {
        this.dataHoraPagamento = dataHoraPagamento;
    }

    public SefazPagamentoMultaMoraCover dataHoraPagamento(OffsetDateTime dataHoraPagamento) {
        this.dataHoraPagamento = dataHoraPagamento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazPagamentoMultaMoraCover {\n" +
                "    bancoMultaMora: " + toIndentedString(bancoMultaMora) + "\n" +
                "    agenciaMultaMora: " + toIndentedString(agenciaMultaMora) + "\n" +
                "    contaMultaMora: " + toIndentedString(contaMultaMora) + "\n" +
                "    codigoReceita: " + toIndentedString(codigoReceita) + "\n" +
                "    descricaoReceita: " + toIndentedString(descricaoReceita) + "\n" +
                "    valorMultaMora: " + toIndentedString(valorMultaMora) + "\n" +
                "    dataHoraPagamento: " + toIndentedString(dataHoraPagamento) + "\n" +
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
