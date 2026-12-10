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
@XmlType(name = "SefazTributoInformadoCover", propOrder =
        {"imposto", "regimeTributario", "valorBaseCalculo", "valorBaseCalculoEspecifica", "valorBaseCalculoReduzida", "percReducaoBaseCalculo", "tipoAliquota", "valorAliquota", "valorAliquotaEspecifica", "valorAliquotaReduzida", "percReducaoAliquotaReduzida", "valorCalculado", "valorAReduzir", "valorDevido", "valorSuspenso", "impostoARecolher", "percentualProporcionalidadeRegimeATUE", "indicadorTributado"
        })

@XmlRootElement(name = "SefazTributoInformadoCover")
/**
 * Relação de valores informados especificamente para cada tributo.
 **/
@ApiModel(description = "Relação de valores informados especificamente para cada tributo.")
public class SefazTributoInformadoCover {

    @XmlElement(name = "imposto")
    @ApiModelProperty(value = "")
    @Valid
    private TipoDeTributoObjetoCompostoPelosAtributosCdigoEDescrio imposto = null;

    @XmlElement(name = "regimeTributario")
    @ApiModelProperty(value = "")
    @Valid
    private RegimeTributrioObjetoCompostoPelosAtributosCdigoEDescrio regimeTributario = null;

    @XmlElement(name = "valorBaseCalculo")
    @ApiModelProperty(example = "380.65", value = "Valor da base de cálculo em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor da base de cálculo em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorBaseCalculo = null;

    @XmlElement(name = "valorBaseCalculoEspecifica")
    @ApiModelProperty(example = "380.65", value = "Valor da base de cálculo específica em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor da base de cálculo específica em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorBaseCalculoEspecifica = null;

    @XmlElement(name = "valorBaseCalculoReduzida")
    @ApiModelProperty(example = "380.65", value = "Valor da base de cálculo reduzida em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor da base de cálculo reduzida em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorBaseCalculoReduzida = null;

    @XmlElement(name = "percReducaoBaseCalculo")
    @ApiModelProperty(example = "50.0", value = "Percentual de redução da base de cálculo.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Percentual de redução da base de cálculo.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal percReducaoBaseCalculo = null;

    @XmlElement(name = "tipoAliquota")
    @ApiModelProperty(value = "")
    @Valid
    private TipoDeAlquotaDoTributoObjetoCompostoPelosAtributosCdigoEDescrio tipoAliquota = null;

    @XmlElement(name = "valorAliquota")
    @ApiModelProperty(example = "380.65", value = "Valor da alíquota normal (Ad Valorem).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor da alíquota normal (Ad Valorem).<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAliquota = null;

    @XmlElement(name = "valorAliquotaEspecifica")
    @ApiModelProperty(example = "380.65", value = "Valor da alíquota específica.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor da alíquota específica.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAliquotaEspecifica = null;

    @XmlElement(name = "valorAliquotaReduzida")
    @ApiModelProperty(example = "380.65", value = "Valor da alíquota reduzida.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor da alíquota reduzida.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAliquotaReduzida = null;

    @XmlElement(name = "percReducaoAliquotaReduzida")
    @ApiModelProperty(example = "50.0", value = "Percentual de redução da alíquota reduzida.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Percentual de redução da alíquota reduzida.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal percReducaoAliquotaReduzida = null;

    @XmlElement(name = "valorCalculado")
    @ApiModelProperty(example = "380.65", value = "Valor calculado em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor calculado em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorCalculado = null;

    @XmlElement(name = "valorAReduzir")
    @ApiModelProperty(example = "380.65", value = "Valor a reduzir em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor a reduzir em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAReduzir = null;

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(example = "380.65", value = "Valor devido em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor devido em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorDevido = null;

    @XmlElement(name = "valorSuspenso")
    @ApiModelProperty(example = "380.65", value = "Valor suspenso em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor suspenso em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorSuspenso = null;

    @XmlElement(name = "impostoARecolher")
    @ApiModelProperty(example = "380.65", value = "Valor a recolher em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor a recolher em reais.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal impostoARecolher = null;

    @XmlElement(name = "percentualProporcionalidadeRegimeATUE")
    @ApiModelProperty(example = "50.0", value = "Percentual de proporcionalidade no regime ATUE.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Percentual de proporcionalidade no regime ATUE.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal percentualProporcionalidadeRegimeATUE = null;


    @XmlType(name = "IndicadorTributadoEnum")
    @XmlEnum(Integer.class)
    public enum IndicadorTributadoEnum {

        @XmlEnumValue("1")
        @JsonProperty("1")
        NUMBER_1(Integer.valueOf(1)),

        @XmlEnumValue("2")
        @JsonProperty("2")
        NUMBER_2(Integer.valueOf(2));


        private final Integer value;

        IndicadorTributadoEnum(Integer v) {
            value = v;
        }

        public Integer value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorTributadoEnum fromValue(String v) {
            for (IndicadorTributadoEnum b : IndicadorTributadoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorTributadoEnum");
        }
    }

    @XmlElement(name = "indicadorTributado")
    @ApiModelProperty(example = "1", value = "Indicador de tributação<br>Dominio: <br>1 - Sim, <br>2 - Não<br>Tamanho: 1")
    /**
     * Indicador de tributação<br>Dominio: <br>1 - Sim, <br>2 - Não<br>Tamanho: 1
     **/
    private IndicadorTributadoEnum indicadorTributado = null;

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

    public SefazTributoInformadoCover imposto(TipoDeTributoObjetoCompostoPelosAtributosCdigoEDescrio imposto) {
        this.imposto = imposto;
        return this;
    }

    /**
     * Get regimeTributario
     *
     * @return regimeTributario
     **/
    @JsonProperty("regimeTributario")
    public RegimeTributrioObjetoCompostoPelosAtributosCdigoEDescrio getRegimeTributario() {
        return regimeTributario;
    }

    public void setRegimeTributario(RegimeTributrioObjetoCompostoPelosAtributosCdigoEDescrio regimeTributario) {
        this.regimeTributario = regimeTributario;
    }

    public SefazTributoInformadoCover regimeTributario(RegimeTributrioObjetoCompostoPelosAtributosCdigoEDescrio regimeTributario) {
        this.regimeTributario = regimeTributario;
        return this;
    }

    /**
     * Valor da base de cálculo em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorBaseCalculo
     **/
    @JsonProperty("valorBaseCalculo")
    public BigDecimal getValorBaseCalculo() {
        return valorBaseCalculo;
    }

    public void setValorBaseCalculo(BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = valorBaseCalculo;
    }

    public SefazTributoInformadoCover valorBaseCalculo(BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = valorBaseCalculo;
        return this;
    }

    /**
     * Valor da base de cálculo específica em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorBaseCalculoEspecifica
     **/
    @JsonProperty("valorBaseCalculoEspecifica")
    public BigDecimal getValorBaseCalculoEspecifica() {
        return valorBaseCalculoEspecifica;
    }

    public void setValorBaseCalculoEspecifica(BigDecimal valorBaseCalculoEspecifica) {
        this.valorBaseCalculoEspecifica = valorBaseCalculoEspecifica;
    }

    public SefazTributoInformadoCover valorBaseCalculoEspecifica(BigDecimal valorBaseCalculoEspecifica) {
        this.valorBaseCalculoEspecifica = valorBaseCalculoEspecifica;
        return this;
    }

    /**
     * Valor da base de cálculo reduzida em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorBaseCalculoReduzida
     **/
    @JsonProperty("valorBaseCalculoReduzida")
    public BigDecimal getValorBaseCalculoReduzida() {
        return valorBaseCalculoReduzida;
    }

    public void setValorBaseCalculoReduzida(BigDecimal valorBaseCalculoReduzida) {
        this.valorBaseCalculoReduzida = valorBaseCalculoReduzida;
    }

    public SefazTributoInformadoCover valorBaseCalculoReduzida(BigDecimal valorBaseCalculoReduzida) {
        this.valorBaseCalculoReduzida = valorBaseCalculoReduzida;
        return this;
    }

    /**
     * Percentual de redução da base de cálculo.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return percReducaoBaseCalculo
     **/
    @JsonProperty("percReducaoBaseCalculo")
    public BigDecimal getPercReducaoBaseCalculo() {
        return percReducaoBaseCalculo;
    }

    public void setPercReducaoBaseCalculo(BigDecimal percReducaoBaseCalculo) {
        this.percReducaoBaseCalculo = percReducaoBaseCalculo;
    }

    public SefazTributoInformadoCover percReducaoBaseCalculo(BigDecimal percReducaoBaseCalculo) {
        this.percReducaoBaseCalculo = percReducaoBaseCalculo;
        return this;
    }

    /**
     * Get tipoAliquota
     *
     * @return tipoAliquota
     **/
    @JsonProperty("tipoAliquota")
    public TipoDeAlquotaDoTributoObjetoCompostoPelosAtributosCdigoEDescrio getTipoAliquota() {
        return tipoAliquota;
    }

    public void setTipoAliquota(TipoDeAlquotaDoTributoObjetoCompostoPelosAtributosCdigoEDescrio tipoAliquota) {
        this.tipoAliquota = tipoAliquota;
    }

    public SefazTributoInformadoCover tipoAliquota(TipoDeAlquotaDoTributoObjetoCompostoPelosAtributosCdigoEDescrio tipoAliquota) {
        this.tipoAliquota = tipoAliquota;
        return this;
    }

    /**
     * Valor da alíquota normal (Ad Valorem).&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorAliquota
     **/
    @JsonProperty("valorAliquota")
    public BigDecimal getValorAliquota() {
        return valorAliquota;
    }

    public void setValorAliquota(BigDecimal valorAliquota) {
        this.valorAliquota = valorAliquota;
    }

    public SefazTributoInformadoCover valorAliquota(BigDecimal valorAliquota) {
        this.valorAliquota = valorAliquota;
        return this;
    }

    /**
     * Valor da alíquota específica.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorAliquotaEspecifica
     **/
    @JsonProperty("valorAliquotaEspecifica")
    public BigDecimal getValorAliquotaEspecifica() {
        return valorAliquotaEspecifica;
    }

    public void setValorAliquotaEspecifica(BigDecimal valorAliquotaEspecifica) {
        this.valorAliquotaEspecifica = valorAliquotaEspecifica;
    }

    public SefazTributoInformadoCover valorAliquotaEspecifica(BigDecimal valorAliquotaEspecifica) {
        this.valorAliquotaEspecifica = valorAliquotaEspecifica;
        return this;
    }

    /**
     * Valor da alíquota reduzida.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorAliquotaReduzida
     **/
    @JsonProperty("valorAliquotaReduzida")
    public BigDecimal getValorAliquotaReduzida() {
        return valorAliquotaReduzida;
    }

    public void setValorAliquotaReduzida(BigDecimal valorAliquotaReduzida) {
        this.valorAliquotaReduzida = valorAliquotaReduzida;
    }

    public SefazTributoInformadoCover valorAliquotaReduzida(BigDecimal valorAliquotaReduzida) {
        this.valorAliquotaReduzida = valorAliquotaReduzida;
        return this;
    }

    /**
     * Percentual de redução da alíquota reduzida.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return percReducaoAliquotaReduzida
     **/
    @JsonProperty("percReducaoAliquotaReduzida")
    public BigDecimal getPercReducaoAliquotaReduzida() {
        return percReducaoAliquotaReduzida;
    }

    public void setPercReducaoAliquotaReduzida(BigDecimal percReducaoAliquotaReduzida) {
        this.percReducaoAliquotaReduzida = percReducaoAliquotaReduzida;
    }

    public SefazTributoInformadoCover percReducaoAliquotaReduzida(BigDecimal percReducaoAliquotaReduzida) {
        this.percReducaoAliquotaReduzida = percReducaoAliquotaReduzida;
        return this;
    }

    /**
     * Valor calculado em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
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

    public SefazTributoInformadoCover valorCalculado(BigDecimal valorCalculado) {
        this.valorCalculado = valorCalculado;
        return this;
    }

    /**
     * Valor a reduzir em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorAReduzir
     **/
    @JsonProperty("valorAReduzir")
    public BigDecimal getValorAReduzir() {
        return valorAReduzir;
    }

    public void setValorAReduzir(BigDecimal valorAReduzir) {
        this.valorAReduzir = valorAReduzir;
    }

    public SefazTributoInformadoCover valorAReduzir(BigDecimal valorAReduzir) {
        this.valorAReduzir = valorAReduzir;
        return this;
    }

    /**
     * Valor devido em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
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

    public SefazTributoInformadoCover valorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor suspenso em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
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

    public SefazTributoInformadoCover valorSuspenso(BigDecimal valorSuspenso) {
        this.valorSuspenso = valorSuspenso;
        return this;
    }

    /**
     * Valor a recolher em reais.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return impostoARecolher
     **/
    @JsonProperty("impostoARecolher")
    public BigDecimal getImpostoARecolher() {
        return impostoARecolher;
    }

    public void setImpostoARecolher(BigDecimal impostoARecolher) {
        this.impostoARecolher = impostoARecolher;
    }

    public SefazTributoInformadoCover impostoARecolher(BigDecimal impostoARecolher) {
        this.impostoARecolher = impostoARecolher;
        return this;
    }

    /**
     * Percentual de proporcionalidade no regime ATUE.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return percentualProporcionalidadeRegimeATUE
     **/
    @JsonProperty("percentualProporcionalidadeRegimeATUE")
    public BigDecimal getPercentualProporcionalidadeRegimeATUE() {
        return percentualProporcionalidadeRegimeATUE;
    }

    public void setPercentualProporcionalidadeRegimeATUE(BigDecimal percentualProporcionalidadeRegimeATUE) {
        this.percentualProporcionalidadeRegimeATUE = percentualProporcionalidadeRegimeATUE;
    }

    public SefazTributoInformadoCover percentualProporcionalidadeRegimeATUE(BigDecimal percentualProporcionalidadeRegimeATUE) {
        this.percentualProporcionalidadeRegimeATUE = percentualProporcionalidadeRegimeATUE;
        return this;
    }

    /**
     * Indicador de tributação&lt;br&gt;Dominio: &lt;br&gt;1 - Sim, &lt;br&gt;2 - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorTributado
     **/
    @JsonProperty("indicadorTributado")
    public Integer getIndicadorTributado() {
        if (indicadorTributado == null) {
            return null;
        }
        return indicadorTributado.value();
    }

    public void setIndicadorTributado(IndicadorTributadoEnum indicadorTributado) {
        this.indicadorTributado = indicadorTributado;
    }

    public SefazTributoInformadoCover indicadorTributado(IndicadorTributadoEnum indicadorTributado) {
        this.indicadorTributado = indicadorTributado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazTributoInformadoCover {\n" +
                "    imposto: " + toIndentedString(imposto) + "\n" +
                "    regimeTributario: " + toIndentedString(regimeTributario) + "\n" +
                "    valorBaseCalculo: " + toIndentedString(valorBaseCalculo) + "\n" +
                "    valorBaseCalculoEspecifica: " + toIndentedString(valorBaseCalculoEspecifica) + "\n" +
                "    valorBaseCalculoReduzida: " + toIndentedString(valorBaseCalculoReduzida) + "\n" +
                "    percReducaoBaseCalculo: " + toIndentedString(percReducaoBaseCalculo) + "\n" +
                "    tipoAliquota: " + toIndentedString(tipoAliquota) + "\n" +
                "    valorAliquota: " + toIndentedString(valorAliquota) + "\n" +
                "    valorAliquotaEspecifica: " + toIndentedString(valorAliquotaEspecifica) + "\n" +
                "    valorAliquotaReduzida: " + toIndentedString(valorAliquotaReduzida) + "\n" +
                "    percReducaoAliquotaReduzida: " + toIndentedString(percReducaoAliquotaReduzida) + "\n" +
                "    valorCalculado: " + toIndentedString(valorCalculado) + "\n" +
                "    valorAReduzir: " + toIndentedString(valorAReduzir) + "\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorSuspenso: " + toIndentedString(valorSuspenso) + "\n" +
                "    impostoARecolher: " + toIndentedString(impostoARecolher) + "\n" +
                "    percentualProporcionalidadeRegimeATUE: " + toIndentedString(percentualProporcionalidadeRegimeATUE) + "\n" +
                "    indicadorTributado: " + toIndentedString(indicadorTributado) + "\n" +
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
