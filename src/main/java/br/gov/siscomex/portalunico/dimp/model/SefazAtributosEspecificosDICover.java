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
@XmlType(name = "SefazAtributosEspecificosDICover", propOrder =
        {"freteInternacional", "seguroInternacional", "fundamentoLegal", "tipoCoberturaCambial", "recintoArmazenamento", "valorAfrmm", "valorTum"
        })

@XmlRootElement(name = "SefazAtributosEspecificosDICover")
/**
 * Conjunto de atributos exclusivos de uma declaração vinculada do tipo DI.<br>Observação:<br>Apenas quando a declaração vinculada for uma DI.
 **/
@ApiModel(description = "Conjunto de atributos exclusivos de uma declaração vinculada do tipo DI.<br>Observação:<br>Apenas quando a declaração vinculada for uma DI.")
public class SefazAtributosEspecificosDICover {

    @XmlElement(name = "freteInternacional")
    @ApiModelProperty(example = "380.65", value = "Valor rateado do frete internacional em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor rateado do frete internacional em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal freteInternacional = null;

    @XmlElement(name = "seguroInternacional")
    @ApiModelProperty(example = "380.65", value = "Valor rateado do seguro internacional em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor rateado do seguro internacional em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal seguroInternacional = null;

    @XmlElement(name = "fundamentoLegal")
    @ApiModelProperty(value = "")
    @Valid
    private FundamentoLegalDoRegimeTributrioDeImportaoObjetoCompostoPelosAtributosCdigoEDescrio fundamentoLegal = null;


    @XmlType(name = "TipoCoberturaCambialEnum")
    @XmlEnum(Integer.class)
    public enum TipoCoberturaCambialEnum {

        @XmlEnumValue("1")
        @JsonProperty("1")
        NUMBER_1(Integer.valueOf(1)),

        @XmlEnumValue("2")
        @JsonProperty("2")
        NUMBER_2(Integer.valueOf(2)),

        @XmlEnumValue("3")
        @JsonProperty("3")
        NUMBER_3(Integer.valueOf(3)),

        @XmlEnumValue("4")
        @JsonProperty("4")
        NUMBER_4(Integer.valueOf(4));


        private final Integer value;

        TipoCoberturaCambialEnum(Integer v) {
            value = v;
        }

        public Integer value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoCoberturaCambialEnum fromValue(String v) {
            for (TipoCoberturaCambialEnum b : TipoCoberturaCambialEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoCoberturaCambialEnum");
        }
    }

    @XmlElement(name = "tipoCoberturaCambial")
    @ApiModelProperty(example = "1", value = "Tipo de cobertura cambial utilizado na DI.<br>Dominio:<br>1 - Até 180 dias,<br>2 - De 181 até 360 dias,<br>3 - Acima de 360 dias,<br>4 - Sem cobertura<br>Tamanho: 1")
    /**
     * Tipo de cobertura cambial utilizado na DI.<br>Dominio:<br>1 - Até 180 dias,<br>2 - De 181 até 360 dias,<br>3 - Acima de 360 dias,<br>4 - Sem cobertura<br>Tamanho: 1
     **/
    private TipoCoberturaCambialEnum tipoCoberturaCambial = null;

    @XmlElement(name = "recintoArmazenamento")
    @ApiModelProperty(example = "1234567", value = "Código do Recinto de armazenamento de carga da DI.<br>Tamanho: 7<br>Formato: 'NNNNNNN'")
    /**
     * Código do Recinto de armazenamento de carga da DI.<br>Tamanho: 7<br>Formato: 'NNNNNNN'
     **/
    private Integer recintoArmazenamento = null;

    @XmlElement(name = "valorAfrmm")
    @ApiModelProperty(example = "150.75", value = "Valor rateado do AFRMM em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor rateado do AFRMM em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAfrmm = null;

    @XmlElement(name = "valorTum")
    @ApiModelProperty(example = "85.3", value = "Valor rateado da TUM em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor rateado da TUM em real proporcional a UME do item da Duimp.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorTum = null;

    /**
     * Valor rateado do frete internacional em real proporcional a UME do item da Duimp.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return freteInternacional
     **/
    @JsonProperty("freteInternacional")
    public BigDecimal getFreteInternacional() {
        return freteInternacional;
    }

    public void setFreteInternacional(BigDecimal freteInternacional) {
        this.freteInternacional = freteInternacional;
    }

    public SefazAtributosEspecificosDICover freteInternacional(BigDecimal freteInternacional) {
        this.freteInternacional = freteInternacional;
        return this;
    }

    /**
     * Valor rateado do seguro internacional em real proporcional a UME do item da Duimp.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return seguroInternacional
     **/
    @JsonProperty("seguroInternacional")
    public BigDecimal getSeguroInternacional() {
        return seguroInternacional;
    }

    public void setSeguroInternacional(BigDecimal seguroInternacional) {
        this.seguroInternacional = seguroInternacional;
    }

    public SefazAtributosEspecificosDICover seguroInternacional(BigDecimal seguroInternacional) {
        this.seguroInternacional = seguroInternacional;
        return this;
    }

    /**
     * Get fundamentoLegal
     *
     * @return fundamentoLegal
     **/
    @JsonProperty("fundamentoLegal")
    public FundamentoLegalDoRegimeTributrioDeImportaoObjetoCompostoPelosAtributosCdigoEDescrio getFundamentoLegal() {
        return fundamentoLegal;
    }

    public void setFundamentoLegal(FundamentoLegalDoRegimeTributrioDeImportaoObjetoCompostoPelosAtributosCdigoEDescrio fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
    }

    public SefazAtributosEspecificosDICover fundamentoLegal(FundamentoLegalDoRegimeTributrioDeImportaoObjetoCompostoPelosAtributosCdigoEDescrio fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
        return this;
    }

    /**
     * Tipo de cobertura cambial utilizado na DI.&lt;br&gt;Dominio:&lt;br&gt;1 - Até 180 dias,&lt;br&gt;2 - De 181 até 360 dias,&lt;br&gt;3 - Acima de 360 dias,&lt;br&gt;4 - Sem cobertura&lt;br&gt;Tamanho: 1
     *
     * @return tipoCoberturaCambial
     **/
    @JsonProperty("tipoCoberturaCambial")
    public Integer getTipoCoberturaCambial() {
        if (tipoCoberturaCambial == null) {
            return null;
        }
        return tipoCoberturaCambial.value();
    }

    public void setTipoCoberturaCambial(TipoCoberturaCambialEnum tipoCoberturaCambial) {
        this.tipoCoberturaCambial = tipoCoberturaCambial;
    }

    public SefazAtributosEspecificosDICover tipoCoberturaCambial(TipoCoberturaCambialEnum tipoCoberturaCambial) {
        this.tipoCoberturaCambial = tipoCoberturaCambial;
        return this;
    }

    /**
     * Código do Recinto de armazenamento de carga da DI.&lt;br&gt;Tamanho: 7&lt;br&gt;Formato: &#39;NNNNNNN&#39;
     *
     * @return recintoArmazenamento
     **/
    @JsonProperty("recintoArmazenamento")
    public Integer getRecintoArmazenamento() {
        return recintoArmazenamento;
    }

    public void setRecintoArmazenamento(Integer recintoArmazenamento) {
        this.recintoArmazenamento = recintoArmazenamento;
    }

    public SefazAtributosEspecificosDICover recintoArmazenamento(Integer recintoArmazenamento) {
        this.recintoArmazenamento = recintoArmazenamento;
        return this;
    }

    /**
     * Valor rateado do AFRMM em real proporcional a UME do item da Duimp.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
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

    public SefazAtributosEspecificosDICover valorAfrmm(BigDecimal valorAfrmm) {
        this.valorAfrmm = valorAfrmm;
        return this;
    }

    /**
     * Valor rateado da TUM em real proporcional a UME do item da Duimp.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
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

    public SefazAtributosEspecificosDICover valorTum(BigDecimal valorTum) {
        this.valorTum = valorTum;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazAtributosEspecificosDICover {\n" +
                "    freteInternacional: " + toIndentedString(freteInternacional) + "\n" +
                "    seguroInternacional: " + toIndentedString(seguroInternacional) + "\n" +
                "    fundamentoLegal: " + toIndentedString(fundamentoLegal) + "\n" +
                "    tipoCoberturaCambial: " + toIndentedString(tipoCoberturaCambial) + "\n" +
                "    recintoArmazenamento: " + toIndentedString(recintoArmazenamento) + "\n" +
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
