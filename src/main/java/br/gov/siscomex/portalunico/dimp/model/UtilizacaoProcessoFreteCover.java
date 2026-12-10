package br.gov.siscomex.portalunico.dimp.model;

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
@XmlType(name = "UtilizacaoProcessoFreteCover", propOrder =
        {"indicadorUsoProcesso", "justificativaUsoProcesso", "valorFrete", "valorAfrmm", "valorTum"
        })

@XmlRootElement(name = "UtilizacaoProcessoFreteCover")
/**
 * Utilização de processo no frete
 **/
@ApiModel(description = "Utilização de processo no frete")
public class UtilizacaoProcessoFreteCover {


    @XmlType(name = "IndicadorUsoProcessoEnum")
    @XmlEnum(String.class)
    public enum IndicadorUsoProcessoEnum {

        @XmlEnumValue("SIM")
        @JsonProperty("SIM")
        SIM("SIM"),

        @XmlEnumValue("NAO")
        @JsonProperty("NAO")
        NAO("NAO"),

        @XmlEnumValue("NA")
        @JsonProperty("NA")
        NA("NA");


        private final String value;

        IndicadorUsoProcessoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorUsoProcessoEnum fromValue(String v) {
            for (IndicadorUsoProcessoEnum b : IndicadorUsoProcessoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorUsoProcessoEnum");
        }
    }

    @XmlElement(name = "indicadorUsoProcesso")
    @ApiModelProperty(example = "SIM", value = "Indicador de uso de processo.<br>Domínio:")
    /**
     * Indicador de uso de processo.<br>Domínio:
     **/
    private IndicadorUsoProcessoEnum indicadorUsoProcesso = null;

    @XmlElement(name = "justificativaUsoProcesso")
    @ApiModelProperty(value = "Justificativa para frete por processo.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250")
    /**
     * Justificativa para frete por processo.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250
     **/
    private String justificativaUsoProcesso = null;

    @XmlElement(name = "valorFrete")
    @ApiModelProperty(example = "1234567890123456", value = "Valor do frete aplicável por processo em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor do frete aplicável por processo em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorFrete = null;

    @XmlElement(name = "valorAfrmm")
    @ApiModelProperty(example = "1234567890123456", value = "Valor AFRMM proporcional ao frete informado em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor AFRMM proporcional ao frete informado em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAfrmm = null;

    @XmlElement(name = "valorTum")
    @ApiModelProperty(example = "1234567890123456", value = "Valor TUM proporcional ao frete informado em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor TUM proporcional ao frete informado em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorTum = null;

    /**
     * Indicador de uso de processo.&lt;br&gt;Domínio:
     *
     * @return indicadorUsoProcesso
     **/
    @JsonProperty("indicadorUsoProcesso")
    public String getIndicadorUsoProcesso() {
        if (indicadorUsoProcesso == null) {
            return null;
        }
        return indicadorUsoProcesso.value();
    }

    public void setIndicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
    }

    public UtilizacaoProcessoFreteCover indicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }

    /**
     * Justificativa para frete por processo.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 250
     *
     * @return justificativaUsoProcesso
     **/
    @JsonProperty("justificativaUsoProcesso")
    public String getJustificativaUsoProcesso() {
        return justificativaUsoProcesso;
    }

    public void setJustificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
    }

    public UtilizacaoProcessoFreteCover justificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
        return this;
    }

    /**
     * Valor do frete aplicável por processo em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorFrete
     **/
    @JsonProperty("valorFrete")
    public BigDecimal getValorFrete() {
        return valorFrete;
    }

    public void setValorFrete(BigDecimal valorFrete) {
        this.valorFrete = valorFrete;
    }

    public UtilizacaoProcessoFreteCover valorFrete(BigDecimal valorFrete) {
        this.valorFrete = valorFrete;
        return this;
    }

    /**
     * Valor AFRMM proporcional ao frete informado em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorAfrmm
     **/
    @JsonProperty("valorAfrmm")
    public BigDecimal getValorAfrmm() {
        return valorAfrmm;
    }

    public void setValorAfrmm(BigDecimal valorAfrmm) {
        this.valorAfrmm = valorAfrmm;
    }

    public UtilizacaoProcessoFreteCover valorAfrmm(BigDecimal valorAfrmm) {
        this.valorAfrmm = valorAfrmm;
        return this;
    }

    /**
     * Valor TUM proporcional ao frete informado em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorTum
     **/
    @JsonProperty("valorTum")
    public BigDecimal getValorTum() {
        return valorTum;
    }

    public void setValorTum(BigDecimal valorTum) {
        this.valorTum = valorTum;
    }

    public UtilizacaoProcessoFreteCover valorTum(BigDecimal valorTum) {
        this.valorTum = valorTum;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class UtilizacaoProcessoFreteCover {\n" +
                "    indicadorUsoProcesso: " + toIndentedString(indicadorUsoProcesso) + "\n" +
                "    justificativaUsoProcesso: " + toIndentedString(justificativaUsoProcesso) + "\n" +
                "    valorFrete: " + toIndentedString(valorFrete) + "\n" +
                "    valorAfrmm: " + toIndentedString(valorAfrmm) + "\n" +
                "    valorTum: " + toIndentedString(valorTum) + "\n" +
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
