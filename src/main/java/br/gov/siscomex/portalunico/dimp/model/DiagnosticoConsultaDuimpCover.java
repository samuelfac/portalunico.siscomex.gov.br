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
@XmlType(name = "DiagnosticoConsultaDuimpCover", propOrder =
        {"identificacao", "situacaoDuimp", "diagnostico"
        })

@XmlRootElement(name = "DiagnosticoConsultaDuimpCover")
/**
 * Dados de diagnóstico da Declaração Única de Importação.
 **/
@ApiModel(description = "Dados de diagnóstico da Declaração Única de Importação.")
public class DiagnosticoConsultaDuimpCover {

    @XmlElement(name = "identificacao")
    @ApiModelProperty(value = "")
    @Valid
    private IdentificadorDuimpCover identificacao = null;


    @XmlType(name = "SituacaoDuimpEnum")
    @XmlEnum(String.class)
    public enum SituacaoDuimpEnum {

        @XmlEnumValue("REGISTRADA_AGUARDANDO_CANAL")
        @JsonProperty("REGISTRADA_AGUARDANDO_CANAL")
        REGISTRADA_AGUARDANDO_CANAL("REGISTRADA_AGUARDANDO_CANAL"),

        @XmlEnumValue("EM_CONFERENCIA_SELECIONADA")
        @JsonProperty("EM_CONFERENCIA_SELECIONADA")
        EM_CONFERENCIA_SELECIONADA("EM_CONFERENCIA_SELECIONADA"),

        @XmlEnumValue("DESEMBARACADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS")
        @JsonProperty("DESEMBARACADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS")
        DESEMBARACADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS("DESEMBARACADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS"),

        @XmlEnumValue("DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA")
        @JsonProperty("DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA")
        DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA("DESEMBARACADA_AGUARDANDO_ENTREGA_CARGA"),

        @XmlEnumValue("DESEMBARACADA_CARGA_ENTREGUE")
        @JsonProperty("DESEMBARACADA_CARGA_ENTREGUE")
        DESEMBARACADA_CARGA_ENTREGUE("DESEMBARACADA_CARGA_ENTREGUE"),

        @XmlEnumValue("ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS")
        @JsonProperty("ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS")
        ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS("ENTREGA_ANTECIPADA_AGUARDANDO_PENDENCIA_TRIBUTOS_ESTADUAIS"),

        @XmlEnumValue("ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA")
        @JsonProperty("ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA")
        ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA("ENTREGA_ANTECIPADA_AGUARDANDO_ENTREGA_CARGA"),

        @XmlEnumValue("ENTREGA_ANTECIPADA_CARGA_ENTREGUE")
        @JsonProperty("ENTREGA_ANTECIPADA_CARGA_ENTREGUE")
        ENTREGA_ANTECIPADA_CARGA_ENTREGUE("ENTREGA_ANTECIPADA_CARGA_ENTREGUE"),

        @XmlEnumValue("CANCELADA_PELA_ADUANA")
        @JsonProperty("CANCELADA_PELA_ADUANA")
        CANCELADA_PELA_ADUANA("CANCELADA_PELA_ADUANA"),

        @XmlEnumValue("CANCELADA_POR_APURACAO")
        @JsonProperty("CANCELADA_POR_APURACAO")
        CANCELADA_POR_APURACAO("CANCELADA_POR_APURACAO");


        private final String value;

        SituacaoDuimpEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SituacaoDuimpEnum fromValue(String v) {
            for (SituacaoDuimpEnum b : SituacaoDuimpEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SituacaoDuimpEnum");
        }
    }

    @XmlElement(name = "situacaoDuimp")
    @ApiModelProperty(example = "REGISTRADA_AGUARDANDO_CANAL", value = "Situação da versão vigente da Duimp.<br>Domínio:")
    /**
     * Situação da versão vigente da Duimp.<br>Domínio:
     **/
    private SituacaoDuimpEnum situacaoDuimp = null;

    @XmlElement(name = "diagnostico")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadosDiagnosticoDTO diagnostico = null;

    /**
     * Get identificacao
     *
     * @return identificacao
     **/
    @JsonProperty("identificacao")
    public IdentificadorDuimpCover getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(IdentificadorDuimpCover identificacao) {
        this.identificacao = identificacao;
    }

    public DiagnosticoConsultaDuimpCover identificacao(IdentificadorDuimpCover identificacao) {
        this.identificacao = identificacao;
        return this;
    }

    /**
     * Situação da versão vigente da Duimp.&lt;br&gt;Domínio:
     *
     * @return situacaoDuimp
     **/
    @JsonProperty("situacaoDuimp")
    public String getSituacaoDuimp() {
        if (situacaoDuimp == null) {
            return null;
        }
        return situacaoDuimp.value();
    }

    public void setSituacaoDuimp(SituacaoDuimpEnum situacaoDuimp) {
        this.situacaoDuimp = situacaoDuimp;
    }

    public DiagnosticoConsultaDuimpCover situacaoDuimp(SituacaoDuimpEnum situacaoDuimp) {
        this.situacaoDuimp = situacaoDuimp;
        return this;
    }

    /**
     * Get diagnostico
     *
     * @return diagnostico
     **/
    @JsonProperty("diagnostico")
    public ResultadosDiagnosticoDTO getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(ResultadosDiagnosticoDTO diagnostico) {
        this.diagnostico = diagnostico;
    }

    public DiagnosticoConsultaDuimpCover diagnostico(ResultadosDiagnosticoDTO diagnostico) {
        this.diagnostico = diagnostico;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DiagnosticoConsultaDuimpCover {\n" +
                "    identificacao: " + toIndentedString(identificacao) + "\n" +
                "    situacaoDuimp: " + toIndentedString(situacaoDuimp) + "\n" +
                "    diagnostico: " + toIndentedString(diagnostico) + "\n" +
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
