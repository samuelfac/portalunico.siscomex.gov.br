package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TributoValoresUtilizacaoProcessoItemCover", propOrder =
        {"tributo", "regimeTributario", "baseCalculo", "baseCalculoEspecifica", "baseCalculoReduzida", "percentualReducaoBaseCalculo", "tipoAliquota", "aliquotaAdValorem", "aliquotaEspecifica", "aliquotaReduzida", "percentualReducaoAliquotaReduzida", "valorCalculado", "valorReduzir", "valorDevido", "valorSuspenso", "valorRecolher", "percentualProporcionalidadeRegimeATUE", "indicadorTributavel"
        })

@XmlRootElement(name = "TributoValoresUtilizacaoProcessoItemCover")
/**
 * Dados sobre tributos na utilização de processos, só pode ser informado se houver uso de processo
 **/
@ApiModel(description = "Dados sobre tributos na utilização de processos, só pode ser informado se houver uso de processo")
public class TributoValoresUtilizacaoProcessoItemCover {


    @XmlType(name = "TributoEnum")
    @XmlEnum(String.class)
    public enum TributoEnum {

        @XmlEnumValue("II")
        @JsonProperty("II")
        II("II"),

        @XmlEnumValue("SALVAGUARDA")
        @JsonProperty("SALVAGUARDA")
        SALVAGUARDA("SALVAGUARDA"),

        @XmlEnumValue("IPI")
        @JsonProperty("IPI")
        IPI("IPI"),

        @XmlEnumValue("PIS")
        @JsonProperty("PIS")
        PIS("PIS"),

        @XmlEnumValue("COFINS")
        @JsonProperty("COFINS")
        COFINS("COFINS"),

        @XmlEnumValue("CIDE")
        @JsonProperty("CIDE")
        CIDE("CIDE"),

        @XmlEnumValue("ANTIDUMPING")
        @JsonProperty("ANTIDUMPING")
        ANTIDUMPING("ANTIDUMPING"),

        @XmlEnumValue("MEDIDAS_COMPENSATORIAS")
        @JsonProperty("MEDIDAS_COMPENSATORIAS")
        MEDIDAS_COMPENSATORIAS("MEDIDAS_COMPENSATORIAS"),

        @XmlEnumValue("CBS")
        @JsonProperty("CBS")
        CBS("CBS"),

        @XmlEnumValue("IBS_ESTADUAL")
        @JsonProperty("IBS_ESTADUAL")
        IBS_ESTADUAL("IBS_ESTADUAL"),

        @XmlEnumValue("IBS_MUNICIPAL")
        @JsonProperty("IBS_MUNICIPAL")
        IBS_MUNICIPAL("IBS_MUNICIPAL"),

        @XmlEnumValue("TipoTributoItemCover")
        @JsonProperty("TipoTributoItemCover")
        TIPOTRIBUTOITEMCOVER("TipoTributoItemCover");


        private final String value;

        TributoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TributoEnum fromValue(String v) {
            for (TributoEnum b : TributoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TributoEnum");
        }
    }

    @XmlElement(name = "tributo", required = true)
    @ApiModelProperty(example = "IPI", required = true, value = "Código do regime tributário.<br>Domínio:")
    /**
     * Código do regime tributário.<br>Domínio:
     **/
    private TributoEnum tributo = null;

    @XmlElement(name = "regimeTributario")
    @ApiModelProperty(example = "1", value = "Código do regime tributário.<br>Dominio: Regimes tributários existentes no sistema Tratamento Tributário.")
    /**
     * Código do regime tributário.<br>Dominio: Regimes tributários existentes no sistema Tratamento Tributário.
     **/
    private Integer regimeTributario = null;

    @XmlElement(name = "baseCalculo")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor da base de cálculo em Reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor da base de cálculo em Reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String baseCalculo = null;

    @XmlElement(name = "baseCalculoEspecifica")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor da base de cálculo específica.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor da base de cálculo específica.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String baseCalculoEspecifica = null;

    @XmlElement(name = "baseCalculoReduzida")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor da base de cálculo reduzida em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor da base de cálculo reduzida em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String baseCalculoReduzida = null;

    @XmlElement(name = "percentualReducaoBaseCalculo")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Percentual de redução da base de cálculo (%).<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    /**
     * Percentual de redução da base de cálculo (%).<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private String percentualReducaoBaseCalculo = null;


    @XmlType(name = "TipoAliquotaEnum")
    @XmlEnum(String.class)
    public enum TipoAliquotaEnum {

        @XmlEnumValue("AD_VALOREM")
        @JsonProperty("AD_VALOREM")
        AD_VALOREM("AD_VALOREM"),

        @XmlEnumValue("ESPECIFICA")
        @JsonProperty("ESPECIFICA")
        ESPECIFICA("ESPECIFICA");


        private final String value;

        TipoAliquotaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoAliquotaEnum fromValue(String v) {
            for (TipoAliquotaEnum b : TipoAliquotaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoAliquotaEnum");
        }
    }

    @XmlElement(name = "tipoAliquota")
    @ApiModelProperty(example = "AD_VALOREM", value = "Tipo aliquota.<br>Domínio:")
    /**
     * Tipo aliquota.<br>Domínio:
     **/
    private TipoAliquotaEnum tipoAliquota = null;

    @XmlElement(name = "aliquotaAdValorem")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor da alíquota normal (Ad Valorem).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor da alíquota normal (Ad Valorem).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String aliquotaAdValorem = null;

    @XmlElement(name = "aliquotaEspecifica")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor da alíquota específica.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor da alíquota específica.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String aliquotaEspecifica = null;

    @XmlElement(name = "aliquotaReduzida")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor da alíquota reduzida.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor da alíquota reduzida.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String aliquotaReduzida = null;

    @XmlElement(name = "percentualReducaoAliquotaReduzida")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Percentual de redução da alíquota reduzida.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    /**
     * Percentual de redução da alíquota reduzida.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private String percentualReducaoAliquotaReduzida = null;

    @XmlElement(name = "valorCalculado")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor calculado em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor calculado em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String valorCalculado = null;

    @XmlElement(name = "valorReduzir")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor a reduzir em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor a reduzir em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String valorReduzir = null;

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor devido em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor devido em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String valorDevido = null;

    @XmlElement(name = "valorSuspenso")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor suspenso em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor suspenso em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String valorSuspenso = null;

    @XmlElement(name = "valorRecolher")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Valor a recolher em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor a recolher em reais.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private String valorRecolher = null;

    @XmlElement(name = "percentualProporcionalidadeRegimeATUE")
    @ApiModelProperty(example = "1234567890123456.1234567", value = "Percentual de proporcionalidade no regime ATUE.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    /**
     * Percentual de proporcionalidade no regime ATUE.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private String percentualProporcionalidadeRegimeATUE = null;


    @XmlType(name = "IndicadorTributavelEnum")
    @XmlEnum(String.class)
    public enum IndicadorTributavelEnum {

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

        IndicadorTributavelEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorTributavelEnum fromValue(String v) {
            for (IndicadorTributavelEnum b : IndicadorTributavelEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorTributavelEnum");
        }
    }

    @XmlElement(name = "indicadorTributavel")
    @ApiModelProperty(example = "SIM", value = "Indicador se é tributavel.<br>Domínio:")
    /**
     * Indicador se é tributavel.<br>Domínio:
     **/
    private IndicadorTributavelEnum indicadorTributavel = null;

    /**
     * Código do regime tributário.&lt;br&gt;Domínio:
     *
     * @return tributo
     **/
    @JsonProperty("tributo")
    @NotNull
    public String getTributo() {
        if (tributo == null) {
            return null;
        }
        return tributo.value();
    }

    public void setTributo(TributoEnum tributo) {
        this.tributo = tributo;
    }

    public TributoValoresUtilizacaoProcessoItemCover tributo(TributoEnum tributo) {
        this.tributo = tributo;
        return this;
    }

    /**
     * Código do regime tributário.&lt;br&gt;Dominio: Regimes tributários existentes no sistema Tratamento Tributário.
     *
     * @return regimeTributario
     **/
    @JsonProperty("regimeTributario")
    public Integer getRegimeTributario() {
        return regimeTributario;
    }

    public void setRegimeTributario(Integer regimeTributario) {
        this.regimeTributario = regimeTributario;
    }

    public TributoValoresUtilizacaoProcessoItemCover regimeTributario(Integer regimeTributario) {
        this.regimeTributario = regimeTributario;
        return this;
    }

    /**
     * Valor da base de cálculo em Reais.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return baseCalculo
     **/
    @JsonProperty("baseCalculo")
    public String getBaseCalculo() {
        return baseCalculo;
    }

    public void setBaseCalculo(String baseCalculo) {
        this.baseCalculo = baseCalculo;
    }

    public TributoValoresUtilizacaoProcessoItemCover baseCalculo(String baseCalculo) {
        this.baseCalculo = baseCalculo;
        return this;
    }

    /**
     * Valor da base de cálculo específica.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return baseCalculoEspecifica
     **/
    @JsonProperty("baseCalculoEspecifica")
    public String getBaseCalculoEspecifica() {
        return baseCalculoEspecifica;
    }

    public void setBaseCalculoEspecifica(String baseCalculoEspecifica) {
        this.baseCalculoEspecifica = baseCalculoEspecifica;
    }

    public TributoValoresUtilizacaoProcessoItemCover baseCalculoEspecifica(String baseCalculoEspecifica) {
        this.baseCalculoEspecifica = baseCalculoEspecifica;
        return this;
    }

    /**
     * Valor da base de cálculo reduzida em reais.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return baseCalculoReduzida
     **/
    @JsonProperty("baseCalculoReduzida")
    public String getBaseCalculoReduzida() {
        return baseCalculoReduzida;
    }

    public void setBaseCalculoReduzida(String baseCalculoReduzida) {
        this.baseCalculoReduzida = baseCalculoReduzida;
    }

    public TributoValoresUtilizacaoProcessoItemCover baseCalculoReduzida(String baseCalculoReduzida) {
        this.baseCalculoReduzida = baseCalculoReduzida;
        return this;
    }

    /**
     * Percentual de redução da base de cálculo (%).&lt;br&gt;Tamanho: 16,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return percentualReducaoBaseCalculo
     **/
    @JsonProperty("percentualReducaoBaseCalculo")
    public String getPercentualReducaoBaseCalculo() {
        return percentualReducaoBaseCalculo;
    }

    public void setPercentualReducaoBaseCalculo(String percentualReducaoBaseCalculo) {
        this.percentualReducaoBaseCalculo = percentualReducaoBaseCalculo;
    }

    public TributoValoresUtilizacaoProcessoItemCover percentualReducaoBaseCalculo(String percentualReducaoBaseCalculo) {
        this.percentualReducaoBaseCalculo = percentualReducaoBaseCalculo;
        return this;
    }

    /**
     * Tipo aliquota.&lt;br&gt;Domínio:
     *
     * @return tipoAliquota
     **/
    @JsonProperty("tipoAliquota")
    public String getTipoAliquota() {
        if (tipoAliquota == null) {
            return null;
        }
        return tipoAliquota.value();
    }

    public void setTipoAliquota(TipoAliquotaEnum tipoAliquota) {
        this.tipoAliquota = tipoAliquota;
    }

    public TributoValoresUtilizacaoProcessoItemCover tipoAliquota(TipoAliquotaEnum tipoAliquota) {
        this.tipoAliquota = tipoAliquota;
        return this;
    }

    /**
     * Valor da alíquota normal (Ad Valorem).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return aliquotaAdValorem
     **/
    @JsonProperty("aliquotaAdValorem")
    public String getAliquotaAdValorem() {
        return aliquotaAdValorem;
    }

    public void setAliquotaAdValorem(String aliquotaAdValorem) {
        this.aliquotaAdValorem = aliquotaAdValorem;
    }

    public TributoValoresUtilizacaoProcessoItemCover aliquotaAdValorem(String aliquotaAdValorem) {
        this.aliquotaAdValorem = aliquotaAdValorem;
        return this;
    }

    /**
     * Valor da alíquota específica.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return aliquotaEspecifica
     **/
    @JsonProperty("aliquotaEspecifica")
    public String getAliquotaEspecifica() {
        return aliquotaEspecifica;
    }

    public void setAliquotaEspecifica(String aliquotaEspecifica) {
        this.aliquotaEspecifica = aliquotaEspecifica;
    }

    public TributoValoresUtilizacaoProcessoItemCover aliquotaEspecifica(String aliquotaEspecifica) {
        this.aliquotaEspecifica = aliquotaEspecifica;
        return this;
    }

    /**
     * Valor da alíquota reduzida.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return aliquotaReduzida
     **/
    @JsonProperty("aliquotaReduzida")
    public String getAliquotaReduzida() {
        return aliquotaReduzida;
    }

    public void setAliquotaReduzida(String aliquotaReduzida) {
        this.aliquotaReduzida = aliquotaReduzida;
    }

    public TributoValoresUtilizacaoProcessoItemCover aliquotaReduzida(String aliquotaReduzida) {
        this.aliquotaReduzida = aliquotaReduzida;
        return this;
    }

    /**
     * Percentual de redução da alíquota reduzida.&lt;br&gt;Tamanho: 16,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return percentualReducaoAliquotaReduzida
     **/
    @JsonProperty("percentualReducaoAliquotaReduzida")
    public String getPercentualReducaoAliquotaReduzida() {
        return percentualReducaoAliquotaReduzida;
    }

    public void setPercentualReducaoAliquotaReduzida(String percentualReducaoAliquotaReduzida) {
        this.percentualReducaoAliquotaReduzida = percentualReducaoAliquotaReduzida;
    }

    public TributoValoresUtilizacaoProcessoItemCover percentualReducaoAliquotaReduzida(String percentualReducaoAliquotaReduzida) {
        this.percentualReducaoAliquotaReduzida = percentualReducaoAliquotaReduzida;
        return this;
    }

    /**
     * Valor calculado em reais.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorCalculado
     **/
    @JsonProperty("valorCalculado")
    public String getValorCalculado() {
        return valorCalculado;
    }

    public void setValorCalculado(String valorCalculado) {
        this.valorCalculado = valorCalculado;
    }

    public TributoValoresUtilizacaoProcessoItemCover valorCalculado(String valorCalculado) {
        this.valorCalculado = valorCalculado;
        return this;
    }

    /**
     * Valor a reduzir em reais.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorReduzir
     **/
    @JsonProperty("valorReduzir")
    public String getValorReduzir() {
        return valorReduzir;
    }

    public void setValorReduzir(String valorReduzir) {
        this.valorReduzir = valorReduzir;
    }

    public TributoValoresUtilizacaoProcessoItemCover valorReduzir(String valorReduzir) {
        this.valorReduzir = valorReduzir;
        return this;
    }

    /**
     * Valor devido em reais.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorDevido
     **/
    @JsonProperty("valorDevido")
    public String getValorDevido() {
        return valorDevido;
    }

    public void setValorDevido(String valorDevido) {
        this.valorDevido = valorDevido;
    }

    public TributoValoresUtilizacaoProcessoItemCover valorDevido(String valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor suspenso em reais.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorSuspenso
     **/
    @JsonProperty("valorSuspenso")
    public String getValorSuspenso() {
        return valorSuspenso;
    }

    public void setValorSuspenso(String valorSuspenso) {
        this.valorSuspenso = valorSuspenso;
    }

    public TributoValoresUtilizacaoProcessoItemCover valorSuspenso(String valorSuspenso) {
        this.valorSuspenso = valorSuspenso;
        return this;
    }

    /**
     * Valor a recolher em reais.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorRecolher
     **/
    @JsonProperty("valorRecolher")
    public String getValorRecolher() {
        return valorRecolher;
    }

    public void setValorRecolher(String valorRecolher) {
        this.valorRecolher = valorRecolher;
    }

    public TributoValoresUtilizacaoProcessoItemCover valorRecolher(String valorRecolher) {
        this.valorRecolher = valorRecolher;
        return this;
    }

    /**
     * Percentual de proporcionalidade no regime ATUE.&lt;br&gt;Tamanho: 16,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return percentualProporcionalidadeRegimeATUE
     **/
    @JsonProperty("percentualProporcionalidadeRegimeATUE")
    public String getPercentualProporcionalidadeRegimeATUE() {
        return percentualProporcionalidadeRegimeATUE;
    }

    public void setPercentualProporcionalidadeRegimeATUE(String percentualProporcionalidadeRegimeATUE) {
        this.percentualProporcionalidadeRegimeATUE = percentualProporcionalidadeRegimeATUE;
    }

    public TributoValoresUtilizacaoProcessoItemCover percentualProporcionalidadeRegimeATUE(String percentualProporcionalidadeRegimeATUE) {
        this.percentualProporcionalidadeRegimeATUE = percentualProporcionalidadeRegimeATUE;
        return this;
    }

    /**
     * Indicador se é tributavel.&lt;br&gt;Domínio:
     *
     * @return indicadorTributavel
     **/
    @JsonProperty("indicadorTributavel")
    public String getIndicadorTributavel() {
        if (indicadorTributavel == null) {
            return null;
        }
        return indicadorTributavel.value();
    }

    public void setIndicadorTributavel(IndicadorTributavelEnum indicadorTributavel) {
        this.indicadorTributavel = indicadorTributavel;
    }

    public TributoValoresUtilizacaoProcessoItemCover indicadorTributavel(IndicadorTributavelEnum indicadorTributavel) {
        this.indicadorTributavel = indicadorTributavel;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class TributoValoresUtilizacaoProcessoItemCover {\n" +
                "    tributo: " + toIndentedString(tributo) + "\n" +
                "    regimeTributario: " + toIndentedString(regimeTributario) + "\n" +
                "    baseCalculo: " + toIndentedString(baseCalculo) + "\n" +
                "    baseCalculoEspecifica: " + toIndentedString(baseCalculoEspecifica) + "\n" +
                "    baseCalculoReduzida: " + toIndentedString(baseCalculoReduzida) + "\n" +
                "    percentualReducaoBaseCalculo: " + toIndentedString(percentualReducaoBaseCalculo) + "\n" +
                "    tipoAliquota: " + toIndentedString(tipoAliquota) + "\n" +
                "    aliquotaAdValorem: " + toIndentedString(aliquotaAdValorem) + "\n" +
                "    aliquotaEspecifica: " + toIndentedString(aliquotaEspecifica) + "\n" +
                "    aliquotaReduzida: " + toIndentedString(aliquotaReduzida) + "\n" +
                "    percentualReducaoAliquotaReduzida: " + toIndentedString(percentualReducaoAliquotaReduzida) + "\n" +
                "    valorCalculado: " + toIndentedString(valorCalculado) + "\n" +
                "    valorReduzir: " + toIndentedString(valorReduzir) + "\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorSuspenso: " + toIndentedString(valorSuspenso) + "\n" +
                "    valorRecolher: " + toIndentedString(valorRecolher) + "\n" +
                "    percentualProporcionalidadeRegimeATUE: " + toIndentedString(percentualProporcionalidadeRegimeATUE) + "\n" +
                "    indicadorTributavel: " + toIndentedString(indicadorTributavel) + "\n" +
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
