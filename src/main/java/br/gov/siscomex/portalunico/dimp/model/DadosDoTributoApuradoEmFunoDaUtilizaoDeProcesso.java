package br.gov.siscomex.portalunico.dimp.model;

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
@XmlType(name = "DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso", propOrder =
        {"imposto", "valorCalculado", "valorReduzir", "valorDevido", "valorSuspenso", "valorARecolher"
        })

@XmlRootElement(name = "DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso")
public class DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso {

    @XmlElement(name = "imposto")
    @ApiModelProperty(value = "")
    @Valid
    private TipoDeTributoObjetoCompostoPelosAtributosCdigoEDescrio imposto = null;

    @XmlElement(name = "valorCalculado")
    @ApiModelProperty(example = "1000.0", value = "Valor calculado do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.")
    @Valid
    /**
     * Valor calculado do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.
     **/
    private BigDecimal valorCalculado = null;

    @XmlElement(name = "valorReduzir")
    @ApiModelProperty(example = "0.0", value = "Valor a reduzir do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.")
    @Valid
    /**
     * Valor a reduzir do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.
     **/
    private BigDecimal valorReduzir = null;

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(example = "1000.0", value = "Valor devido do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.")
    @Valid
    /**
     * Valor devido do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.
     **/
    private BigDecimal valorDevido = null;

    @XmlElement(name = "valorSuspenso")
    @ApiModelProperty(example = "0.0", value = "Valor suspenso do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.")
    @Valid
    /**
     * Valor suspenso do tributo<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.
     **/
    private BigDecimal valorSuspenso = null;

    @XmlElement(name = "valorARecolher")
    @ApiModelProperty(example = "200.0", value = "Valor do tributo a recolher<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.")
    @Valid
    /**
     * Valor do tributo a recolher<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.<br>Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor 'S' e é opcional.
     **/
    private BigDecimal valorARecolher = null;

    /**
     * Get imposto
     *
     * @return imposto
     **/
    @JsonProperty("imposto")
    public TipoDeTributoObjetoCompostoPelosAtributosCdigoEDescrio getImposto() {
        return imposto;
    }

    public void setImposto(TipoDeTributoObjetoCompostoPelosAtributosCdigoEDescrio imposto) {
        this.imposto = imposto;
    }

    public DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso imposto(TipoDeTributoObjetoCompostoPelosAtributosCdigoEDescrio imposto) {
        this.imposto = imposto;
        return this;
    }

    /**
     * Valor calculado do tributo&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.&lt;br&gt;Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor &#39;S&#39; e é opcional.
     *
     * @return valorCalculado
     **/
    @JsonProperty("valorCalculado")
    public BigDecimal getValorCalculado() {
        return valorCalculado;
    }

    public void setValorCalculado(BigDecimal valorCalculado) {
        this.valorCalculado = valorCalculado;
    }

    public DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso valorCalculado(BigDecimal valorCalculado) {
        this.valorCalculado = valorCalculado;
        return this;
    }

    /**
     * Valor a reduzir do tributo&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.&lt;br&gt;Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor &#39;S&#39; e é opcional.
     *
     * @return valorReduzir
     **/
    @JsonProperty("valorReduzir")
    public BigDecimal getValorReduzir() {
        return valorReduzir;
    }

    public void setValorReduzir(BigDecimal valorReduzir) {
        this.valorReduzir = valorReduzir;
    }

    public DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso valorReduzir(BigDecimal valorReduzir) {
        this.valorReduzir = valorReduzir;
        return this;
    }

    /**
     * Valor devido do tributo&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.&lt;br&gt;Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor &#39;S&#39; e é opcional.
     *
     * @return valorDevido
     **/
    @JsonProperty("valorDevido")
    public BigDecimal getValorDevido() {
        return valorDevido;
    }

    public void setValorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
    }

    public DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso valorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor suspenso do tributo&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.&lt;br&gt;Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor &#39;S&#39; e é opcional.
     *
     * @return valorSuspenso
     **/
    @JsonProperty("valorSuspenso")
    public BigDecimal getValorSuspenso() {
        return valorSuspenso;
    }

    public void setValorSuspenso(BigDecimal valorSuspenso) {
        this.valorSuspenso = valorSuspenso;
    }

    public DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso valorSuspenso(BigDecimal valorSuspenso) {
        this.valorSuspenso = valorSuspenso;
        return this;
    }

    /**
     * Valor do tributo a recolher&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.&lt;br&gt;Coerência: este atributo só pode ser informado se o indicador de uso de processo para valores estiver com o valor &#39;S&#39; e é opcional.
     *
     * @return valorARecolher
     **/
    @JsonProperty("valorARecolher")
    public BigDecimal getValorARecolher() {
        return valorARecolher;
    }

    public void setValorARecolher(BigDecimal valorARecolher) {
        this.valorARecolher = valorARecolher;
    }

    public DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso valorARecolher(BigDecimal valorARecolher) {
        this.valorARecolher = valorARecolher;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso {\n" +
                "    imposto: " + toIndentedString(imposto) + "\n" +
                "    valorCalculado: " + toIndentedString(valorCalculado) + "\n" +
                "    valorReduzir: " + toIndentedString(valorReduzir) + "\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorSuspenso: " + toIndentedString(valorSuspenso) + "\n" +
                "    valorARecolher: " + toIndentedString(valorARecolher) + "\n" +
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
