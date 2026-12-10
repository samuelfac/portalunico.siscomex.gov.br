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
@XmlType(name = "SefazSituacaoConferenciaAduaneiraCoverAPI", propOrder =
        {"siglaOrgao", "situacao", "indicadorAutorizacaoEntrega", "indicadorDesembaracoDecisaoJudicial"
        })

@XmlRootElement(name = "SefazSituacaoConferenciaAduaneiraCoverAPI")
/**
 * Situação da conferência aduaneira
 **/
@ApiModel(description = "Situação da conferência aduaneira")
public class SefazSituacaoConferenciaAduaneiraCoverAPI {

    @XmlElement(name = "siglaOrgao")
    @ApiModelProperty(example = "RECEITA", value = "Sigla do órgão")
    /**
     * Sigla do órgão
     **/
    private String siglaOrgao = null;

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "")
    @Valid
    private SituaoDaConfernciaAduaneiraRFBObjetoCompostoPelosAtributosCdigoEDescrio situacao = null;


    @XmlType(name = "IndicadorAutorizacaoEntregaEnum")
    @XmlEnum(String.class)
    public enum IndicadorAutorizacaoEntregaEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorAutorizacaoEntregaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorAutorizacaoEntregaEnum fromValue(String v) {
            for (IndicadorAutorizacaoEntregaEnum b : IndicadorAutorizacaoEntregaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorAutorizacaoEntregaEnum");
        }
    }

    @XmlElement(name = "indicadorAutorizacaoEntrega")
    @ApiModelProperty(example = "N", value = "Indicador de autorização de entrega.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de autorização de entrega.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorAutorizacaoEntregaEnum indicadorAutorizacaoEntrega = null;


    @XmlType(name = "IndicadorDesembaracoDecisaoJudicialEnum")
    @XmlEnum(String.class)
    public enum IndicadorDesembaracoDecisaoJudicialEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorDesembaracoDecisaoJudicialEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorDesembaracoDecisaoJudicialEnum fromValue(String v) {
            for (IndicadorDesembaracoDecisaoJudicialEnum b : IndicadorDesembaracoDecisaoJudicialEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorDesembaracoDecisaoJudicialEnum");
        }
    }

    @XmlElement(name = "indicadorDesembaracoDecisaoJudicial")
    @ApiModelProperty(example = "N", value = "Indicador de desembaraço por decisão judicial.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de desembaraço por decisão judicial.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorDesembaracoDecisaoJudicialEnum indicadorDesembaracoDecisaoJudicial = null;

    /**
     * Sigla do órgão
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

    public SefazSituacaoConferenciaAduaneiraCoverAPI siglaOrgao(String siglaOrgao) {
        this.siglaOrgao = siglaOrgao;
        return this;
    }

    /**
     * Get situacao
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public SituaoDaConfernciaAduaneiraRFBObjetoCompostoPelosAtributosCdigoEDescrio getSituacao() {
        return situacao;
    }

    public void setSituacao(SituaoDaConfernciaAduaneiraRFBObjetoCompostoPelosAtributosCdigoEDescrio situacao) {
        this.situacao = situacao;
    }

    public SefazSituacaoConferenciaAduaneiraCoverAPI situacao(SituaoDaConfernciaAduaneiraRFBObjetoCompostoPelosAtributosCdigoEDescrio situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Indicador de autorização de entrega.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorAutorizacaoEntrega
     **/
    @JsonProperty("indicadorAutorizacaoEntrega")
    public String getIndicadorAutorizacaoEntrega() {
        if (indicadorAutorizacaoEntrega == null) {
            return null;
        }
        return indicadorAutorizacaoEntrega.value();
    }

    public void setIndicadorAutorizacaoEntrega(IndicadorAutorizacaoEntregaEnum indicadorAutorizacaoEntrega) {
        this.indicadorAutorizacaoEntrega = indicadorAutorizacaoEntrega;
    }

    public SefazSituacaoConferenciaAduaneiraCoverAPI indicadorAutorizacaoEntrega(IndicadorAutorizacaoEntregaEnum indicadorAutorizacaoEntrega) {
        this.indicadorAutorizacaoEntrega = indicadorAutorizacaoEntrega;
        return this;
    }

    /**
     * Indicador de desembaraço por decisão judicial.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorDesembaracoDecisaoJudicial
     **/
    @JsonProperty("indicadorDesembaracoDecisaoJudicial")
    public String getIndicadorDesembaracoDecisaoJudicial() {
        if (indicadorDesembaracoDecisaoJudicial == null) {
            return null;
        }
        return indicadorDesembaracoDecisaoJudicial.value();
    }

    public void setIndicadorDesembaracoDecisaoJudicial(IndicadorDesembaracoDecisaoJudicialEnum indicadorDesembaracoDecisaoJudicial) {
        this.indicadorDesembaracoDecisaoJudicial = indicadorDesembaracoDecisaoJudicial;
    }

    public SefazSituacaoConferenciaAduaneiraCoverAPI indicadorDesembaracoDecisaoJudicial(IndicadorDesembaracoDecisaoJudicialEnum indicadorDesembaracoDecisaoJudicial) {
        this.indicadorDesembaracoDecisaoJudicial = indicadorDesembaracoDecisaoJudicial;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazSituacaoConferenciaAduaneiraCoverAPI {\n" +
                "    siglaOrgao: " + toIndentedString(siglaOrgao) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    indicadorAutorizacaoEntrega: " + toIndentedString(indicadorAutorizacaoEntrega) + "\n" +
                "    indicadorDesembaracoDecisaoJudicial: " + toIndentedString(indicadorDesembaracoDecisaoJudicial) + "\n" +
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
