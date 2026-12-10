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
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadosDiagnosticoDTO", propOrder =
        {"situacao", "dataGeracao", "resultado"
        })

@XmlRootElement(name = "ResultadosDiagnosticoDTO")
/**
 * Dados de diagnostico da declaração única de importação.
 **/
@ApiModel(description = "Dados de diagnostico da declaração única de importação.")
public class ResultadosDiagnosticoDTO {


    @XmlType(name = "SituacaoEnum")
    @XmlEnum(String.class)
    public enum SituacaoEnum {

        @XmlEnumValue("NAO_SOLICITADO")
        @JsonProperty("NAO_SOLICITADO")
        NAO_SOLICITADO("NAO_SOLICITADO"),

        @XmlEnumValue("EM_PROCESSAMENTO")
        @JsonProperty("EM_PROCESSAMENTO")
        EM_PROCESSAMENTO("EM_PROCESSAMENTO"),

        @XmlEnumValue("EM_PROCESSAMENTO_AGUARDANDO_DWBK")
        @JsonProperty("EM_PROCESSAMENTO_AGUARDANDO_DWBK")
        EM_PROCESSAMENTO_AGUARDANDO_DWBK("EM_PROCESSAMENTO_AGUARDANDO_DWBK"),

        @XmlEnumValue("EM_PROCESSAMENTO_AGUARDANDO_GR")
        @JsonProperty("EM_PROCESSAMENTO_AGUARDANDO_GR")
        EM_PROCESSAMENTO_AGUARDANDO_GR("EM_PROCESSAMENTO_AGUARDANDO_GR"),

        @XmlEnumValue("PROCESSADO_OK")
        @JsonProperty("PROCESSADO_OK")
        PROCESSADO_OK("PROCESSADO_OK"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO")
        PROCESSADO_ERRO_IMPEDITIVO("PROCESSADO_ERRO_IMPEDITIVO"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO_AGUARDANDO_USUARIO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO_AGUARDANDO_USUARIO")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO_AGUARDANDO_USUARIO("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_OU_ADMINISTRATIVO_AGUARDANDO_USUARIO"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_AGUARDANDO_USUARIO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_AGUARDANDO_USUARIO")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_AGUARDANDO_USUARIO("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_AGUARDANDO_USUARIO"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO_AGUARDANDO_USUARIO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO_AGUARDANDO_USUARIO")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO_AGUARDANDO_USUARIO("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_ADMINISTRATIVO_AGUARDANDO_USUARIO"),

        @XmlEnumValue("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO_AGUARDANDO_USUARIO")
        @JsonProperty("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO_AGUARDANDO_USUARIO")
        PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO_AGUARDANDO_USUARIO("PROCESSADO_ERRO_IMPEDITIVO_EXCETO_PROCESSO_JUDICIAL_E_ADMINISTRATIVO_AGUARDANDO_USUARIO"),

        @XmlEnumValue("PROCESSADO_ERRO_NAO_IMPEDITIVO")
        @JsonProperty("PROCESSADO_ERRO_NAO_IMPEDITIVO")
        PROCESSADO_ERRO_NAO_IMPEDITIVO("PROCESSADO_ERRO_NAO_IMPEDITIVO"),

        @XmlEnumValue("PROCESSADO_ERRO_NAO_IMPEDITIVO_AGUARDANDO_USUARIO")
        @JsonProperty("PROCESSADO_ERRO_NAO_IMPEDITIVO_AGUARDANDO_USUARIO")
        PROCESSADO_ERRO_NAO_IMPEDITIVO_AGUARDANDO_USUARIO("PROCESSADO_ERRO_NAO_IMPEDITIVO_AGUARDANDO_USUARIO"),

        @XmlEnumValue("PROCESSADO_ALERTA_NAO_IMPEDITIVO")
        @JsonProperty("PROCESSADO_ALERTA_NAO_IMPEDITIVO")
        PROCESSADO_ALERTA_NAO_IMPEDITIVO("PROCESSADO_ALERTA_NAO_IMPEDITIVO"),

        @XmlEnumValue("PROCESSADO_ALERTA_NAO_IMPEDITIVO_AGUARDANDO_USUARIO")
        @JsonProperty("PROCESSADO_ALERTA_NAO_IMPEDITIVO_AGUARDANDO_USUARIO")
        PROCESSADO_ALERTA_NAO_IMPEDITIVO_AGUARDANDO_USUARIO("PROCESSADO_ALERTA_NAO_IMPEDITIVO_AGUARDANDO_USUARIO"),

        @XmlEnumValue("NAO_CONCLUIDO_FALHA_PROCESSAMENTO")
        @JsonProperty("NAO_CONCLUIDO_FALHA_PROCESSAMENTO")
        NAO_CONCLUIDO_FALHA_PROCESSAMENTO("NAO_CONCLUIDO_FALHA_PROCESSAMENTO");


        private final String value;

        SituacaoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SituacaoEnum fromValue(String v) {
            for (SituacaoEnum b : SituacaoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SituacaoEnum");
        }
    }

    @XmlElement(name = "situacao")
    @ApiModelProperty(example = "PROCESSADO_OK", value = "Situação do diagnóstico.<br>Domínio:")
    /**
     * Situação do diagnóstico.<br>Domínio:
     **/
    private SituacaoEnum situacao = null;

    @XmlElement(name = "dataGeracao")
    @ApiModelProperty(example = "2021-05-25T15:53:18-0300", value = "Data e hora em que o diagnóstico da Duimp foi gerado.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'")
    /**
     * Data e hora em que o diagnóstico da Duimp foi gerado.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'
     **/
    private String dataGeracao = null;

    @XmlElement(name = "resultado")
    @ApiModelProperty(value = "")
    @Valid
    private List<ResultadoDiagnosticoDTO> resultado = null;

    /**
     * Situação do diagnóstico.&lt;br&gt;Domínio:
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public String getSituacao() {
        if (situacao == null) {
            return null;
        }
        return situacao.value();
    }

    public void setSituacao(SituacaoEnum situacao) {
        this.situacao = situacao;
    }

    public ResultadosDiagnosticoDTO situacao(SituacaoEnum situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Data e hora em que o diagnóstico da Duimp foi gerado.&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ssZ&#39;
     *
     * @return dataGeracao
     **/
    @JsonProperty("dataGeracao")
    public String getDataGeracao() {
        return dataGeracao;
    }

    public void setDataGeracao(String dataGeracao) {
        this.dataGeracao = dataGeracao;
    }

    public ResultadosDiagnosticoDTO dataGeracao(String dataGeracao) {
        this.dataGeracao = dataGeracao;
        return this;
    }

    /**
     * Get resultado
     *
     * @return resultado
     **/
    @JsonProperty("resultado")
    public List<ResultadoDiagnosticoDTO> getResultado() {
        return resultado;
    }

    public void setResultado(List<ResultadoDiagnosticoDTO> resultado) {
        this.resultado = resultado;
    }

    public ResultadosDiagnosticoDTO resultado(List<ResultadoDiagnosticoDTO> resultado) {
        this.resultado = resultado;
        return this;
    }

    public ResultadosDiagnosticoDTO addResultadoItem(ResultadoDiagnosticoDTO resultadoItem) {
        this.resultado.add(resultadoItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadosDiagnosticoDTO {\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    dataGeracao: " + toIndentedString(dataGeracao) + "\n" +
                "    resultado: " + toIndentedString(resultado) + "\n" +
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
