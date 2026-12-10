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
@XmlType(name = "SefazPagamentoMultaOficioCover", propOrder =
        {"bancoMultaOficio", "agenciaMultaOficio", "contaMultaOficio", "codigoReceita", "descricaoReceita", "valorMultaOficio", "dataHoraPagamento"
        })

@XmlRootElement(name = "SefazPagamentoMultaOficioCover")
/**
 * Dados de um pagamento de multa de ofício
 **/
@ApiModel(description = "Dados de um pagamento de multa de ofício")
public class SefazPagamentoMultaOficioCover {

    @XmlElement(name = "bancoMultaOficio")
    @ApiModelProperty(example = "001", value = "Código do Banco<br>Valor mínimo: 1<br>Valor máximo: 999")
    /**
     * Código do Banco<br>Valor mínimo: 1<br>Valor máximo: 999
     **/
    private String bancoMultaOficio = null;

    @XmlElement(name = "agenciaMultaOficio")
    @ApiModelProperty(example = "3521", value = "Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4")
    /**
     * Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4
     **/
    private String agenciaMultaOficio = null;

    @XmlElement(name = "contaMultaOficio")
    @ApiModelProperty(example = "707070", value = "Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10")
    /**
     * Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10
     **/
    private String contaMultaOficio = null;

    @XmlElement(name = "codigoReceita")
    @ApiModelProperty(example = "5602", value = "Código da receita<br>Tamanho: 4<br>Formato: 'NNNN'")
    /**
     * Código da receita<br>Tamanho: 4<br>Formato: 'NNNN'
     **/
    private String codigoReceita = null;

    @XmlElement(name = "descricaoReceita")
    @ApiModelProperty(example = "Multa de ofício do imposto de importação", value = "Descrição da receita<br>Tamanho mínimo: 1<br>Tamanho máximo: 50")
    /**
     * Descrição da receita<br>Tamanho mínimo: 1<br>Tamanho máximo: 50
     **/
    private String descricaoReceita = null;

    @XmlElement(name = "valorMultaOficio")
    @ApiModelProperty(example = "10.0", value = "Valor pago<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor pago<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorMultaOficio = null;

    @XmlElement(name = "dataHoraPagamento")
    @ApiModelProperty(value = "Data e hora do pagamento<br>Formato: 'yyyy-MM-dd'T'HH:mm:ss.SSSZ'")
    /**
     * Data e hora do pagamento<br>Formato: 'yyyy-MM-dd'T'HH:mm:ss.SSSZ'
     **/
    private OffsetDateTime dataHoraPagamento = null;

    /**
     * Código do Banco&lt;br&gt;Valor mínimo: 1&lt;br&gt;Valor máximo: 999
     *
     * @return bancoMultaOficio
     **/
    @JsonProperty("bancoMultaOficio")
    public String getBancoMultaOficio() {
        return bancoMultaOficio;
    }

    public void setBancoMultaOficio(String bancoMultaOficio) {
        this.bancoMultaOficio = bancoMultaOficio;
    }

    public SefazPagamentoMultaOficioCover bancoMultaOficio(String bancoMultaOficio) {
        this.bancoMultaOficio = bancoMultaOficio;
        return this;
    }

    /**
     * Número da agência&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 4
     *
     * @return agenciaMultaOficio
     **/
    @JsonProperty("agenciaMultaOficio")
    public String getAgenciaMultaOficio() {
        return agenciaMultaOficio;
    }

    public void setAgenciaMultaOficio(String agenciaMultaOficio) {
        this.agenciaMultaOficio = agenciaMultaOficio;
    }

    public SefazPagamentoMultaOficioCover agenciaMultaOficio(String agenciaMultaOficio) {
        this.agenciaMultaOficio = agenciaMultaOficio;
        return this;
    }

    /**
     * Número da conta&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 10
     *
     * @return contaMultaOficio
     **/
    @JsonProperty("contaMultaOficio")
    public String getContaMultaOficio() {
        return contaMultaOficio;
    }

    public void setContaMultaOficio(String contaMultaOficio) {
        this.contaMultaOficio = contaMultaOficio;
    }

    public SefazPagamentoMultaOficioCover contaMultaOficio(String contaMultaOficio) {
        this.contaMultaOficio = contaMultaOficio;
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

    public SefazPagamentoMultaOficioCover codigoReceita(String codigoReceita) {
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

    public SefazPagamentoMultaOficioCover descricaoReceita(String descricaoReceita) {
        this.descricaoReceita = descricaoReceita;
        return this;
    }

    /**
     * Valor pago&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorMultaOficio
     **/
    @JsonProperty("valorMultaOficio")
    public BigDecimal getValorMultaOficio() {
        return valorMultaOficio;
    }

    public void setValorMultaOficio(BigDecimal valorMultaOficio) {
        this.valorMultaOficio = valorMultaOficio;
    }

    public SefazPagamentoMultaOficioCover valorMultaOficio(BigDecimal valorMultaOficio) {
        this.valorMultaOficio = valorMultaOficio;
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

    public SefazPagamentoMultaOficioCover dataHoraPagamento(OffsetDateTime dataHoraPagamento) {
        this.dataHoraPagamento = dataHoraPagamento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazPagamentoMultaOficioCover {\n" +
                "    bancoMultaOficio: " + toIndentedString(bancoMultaOficio) + "\n" +
                "    agenciaMultaOficio: " + toIndentedString(agenciaMultaOficio) + "\n" +
                "    contaMultaOficio: " + toIndentedString(contaMultaOficio) + "\n" +
                "    codigoReceita: " + toIndentedString(codigoReceita) + "\n" +
                "    descricaoReceita: " + toIndentedString(descricaoReceita) + "\n" +
                "    valorMultaOficio: " + toIndentedString(valorMultaOficio) + "\n" +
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
