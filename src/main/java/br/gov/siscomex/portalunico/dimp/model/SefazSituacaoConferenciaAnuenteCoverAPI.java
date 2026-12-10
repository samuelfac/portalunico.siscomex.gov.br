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

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazSituacaoConferenciaAnuenteCoverAPI", propOrder =
        {"siglaOrgao", "situacao", "indicadorAutorizacaoProsseguimentoConferenciaAnuente", "indicadorConclusaoDecisaoJudicial"
        })

@XmlRootElement(name = "SefazSituacaoConferenciaAnuenteCoverAPI")
/**
 * Situação da conferência do anuente
 **/
@ApiModel(description = "Situação da conferência do anuente")
public class SefazSituacaoConferenciaAnuenteCoverAPI {

    @XmlElement(name = "siglaOrgao")
    @ApiModelProperty(example = "ANVISA", value = "Sigla do órgão anuente")
    /**
     * Sigla do órgão anuente
     **/
    private String siglaOrgao = null;

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "")
    @Valid
    private SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio situacao = null;


    @XmlType(name = "IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum")
    @XmlEnum(String.class)
    public enum IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum fromValue(String v) {
            for (IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum b : IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum");
        }
    }

    @XmlElement(name = "indicadorAutorizacaoProsseguimentoConferenciaAnuente")
    @ApiModelProperty(example = "N", value = "Indicador de autorização do prosseguimento da conferência do anuente.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de autorização do prosseguimento da conferência do anuente.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum indicadorAutorizacaoProsseguimentoConferenciaAnuente = null;


    @XmlType(name = "IndicadorConclusaoDecisaoJudicialEnum")
    @XmlEnum(String.class)
    public enum IndicadorConclusaoDecisaoJudicialEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorConclusaoDecisaoJudicialEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorConclusaoDecisaoJudicialEnum fromValue(String v) {
            for (IndicadorConclusaoDecisaoJudicialEnum b : IndicadorConclusaoDecisaoJudicialEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorConclusaoDecisaoJudicialEnum");
        }
    }

    @XmlElement(name = "indicadorConclusaoDecisaoJudicial")
    @ApiModelProperty(example = "N", value = "Indicador de conclusão por decisão judicial.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de conclusão por decisão judicial.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorConclusaoDecisaoJudicialEnum indicadorConclusaoDecisaoJudicial = null;

    /**
     * Sigla do órgão anuente
     *
     * @return siglaOrgao
     **/
    @JsonProperty("siglaOrgao")
    public String getSiglaOrgao() {
        return siglaOrgao;
    }

    public void setSiglaOrgao(String siglaOrgao) {
        this.siglaOrgao = siglaOrgao;
    }

    public SefazSituacaoConferenciaAnuenteCoverAPI siglaOrgao(String siglaOrgao) {
        this.siglaOrgao = siglaOrgao;
        return this;
    }

    /**
     * Get situacao
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio getSituacao() {
        return situacao;
    }

    public void setSituacao(SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio situacao) {
        this.situacao = situacao;
    }

    public SefazSituacaoConferenciaAnuenteCoverAPI situacao(SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Indicador de autorização do prosseguimento da conferência do anuente.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorAutorizacaoProsseguimentoConferenciaAnuente
     **/
    @JsonProperty("indicadorAutorizacaoProsseguimentoConferenciaAnuente")
    public String getIndicadorAutorizacaoProsseguimentoConferenciaAnuente() {
        if (indicadorAutorizacaoProsseguimentoConferenciaAnuente == null) {
            return null;
        }
        return indicadorAutorizacaoProsseguimentoConferenciaAnuente.value();
    }

    public void setIndicadorAutorizacaoProsseguimentoConferenciaAnuente(IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum indicadorAutorizacaoProsseguimentoConferenciaAnuente) {
        this.indicadorAutorizacaoProsseguimentoConferenciaAnuente = indicadorAutorizacaoProsseguimentoConferenciaAnuente;
    }

    public SefazSituacaoConferenciaAnuenteCoverAPI indicadorAutorizacaoProsseguimentoConferenciaAnuente(IndicadorAutorizacaoProsseguimentoConferenciaAnuenteEnum indicadorAutorizacaoProsseguimentoConferenciaAnuente) {
        this.indicadorAutorizacaoProsseguimentoConferenciaAnuente = indicadorAutorizacaoProsseguimentoConferenciaAnuente;
        return this;
    }

    /**
     * Indicador de conclusão por decisão judicial.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorConclusaoDecisaoJudicial
     **/
    @JsonProperty("indicadorConclusaoDecisaoJudicial")
    public String getIndicadorConclusaoDecisaoJudicial() {
        if (indicadorConclusaoDecisaoJudicial == null) {
            return null;
        }
        return indicadorConclusaoDecisaoJudicial.value();
    }

    public void setIndicadorConclusaoDecisaoJudicial(IndicadorConclusaoDecisaoJudicialEnum indicadorConclusaoDecisaoJudicial) {
        this.indicadorConclusaoDecisaoJudicial = indicadorConclusaoDecisaoJudicial;
    }

    public SefazSituacaoConferenciaAnuenteCoverAPI indicadorConclusaoDecisaoJudicial(IndicadorConclusaoDecisaoJudicialEnum indicadorConclusaoDecisaoJudicial) {
        this.indicadorConclusaoDecisaoJudicial = indicadorConclusaoDecisaoJudicial;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazSituacaoConferenciaAnuenteCoverAPI {\n" +
                "    siglaOrgao: " + toIndentedString(siglaOrgao) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    indicadorAutorizacaoProsseguimentoConferenciaAnuente: " + toIndentedString(indicadorAutorizacaoProsseguimentoConferenciaAnuente) + "\n" +
                "    indicadorConclusaoDecisaoJudicial: " + toIndentedString(indicadorConclusaoDecisaoJudicial) + "\n" +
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
