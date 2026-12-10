package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoAnaliseRiscoItemCover", propOrder =
        {"orgao", "resultado"
        })

@XmlRootElement(name = "ResultadoAnaliseRiscoItemCover")
/**
 * Resultado da análise de risco para uma Duimp.
 **/
@ApiModel(description = "Resultado da análise de risco para uma Duimp.")
public class ResultadoAnaliseRiscoItemCover {

    @XmlElement(name = "orgao")
    @ApiModelProperty(value = "Sigla do órgão da administração pública.<br>Tamanho mínimo: 1<br>Tamanho máximo: 30")
    /**
     * Sigla do órgão da administração pública.<br>Tamanho mínimo: 1<br>Tamanho máximo: 30
     **/
    private String orgao = null;


    @XmlType(name = "ResultadoEnum")
    @XmlEnum(String.class)
    public enum ResultadoEnum {

        @XmlEnumValue("VERDE")
        @JsonProperty("VERDE")
        VERDE("VERDE"),

        @XmlEnumValue("LARANJA")
        @JsonProperty("LARANJA")
        LARANJA("LARANJA"),

        @XmlEnumValue("VERMELHO")
        @JsonProperty("VERMELHO")
        VERMELHO("VERMELHO"),

        @XmlEnumValue("EMBARQUE_ANTECIPADO_DEFERIDO")
        @JsonProperty("EMBARQUE_ANTECIPADO_DEFERIDO")
        EMBARQUE_ANTECIPADO_DEFERIDO("EMBARQUE_ANTECIPADO_DEFERIDO"),

        @XmlEnumValue("EMBARQUE_ANTECIPADO_ENCAMINHADO_CA")
        @JsonProperty("EMBARQUE_ANTECIPADO_ENCAMINHADO_CA")
        EMBARQUE_ANTECIPADO_ENCAMINHADO_CA("EMBARQUE_ANTECIPADO_ENCAMINHADO_CA"),

        @XmlEnumValue("RETIFICACAO_DEFERIDA")
        @JsonProperty("RETIFICACAO_DEFERIDA")
        RETIFICACAO_DEFERIDA("RETIFICACAO_DEFERIDA"),

        @XmlEnumValue("RETIFICACAO_ENCAMINHADA_CA")
        @JsonProperty("RETIFICACAO_ENCAMINHADA_CA")
        RETIFICACAO_ENCAMINHADA_CA("RETIFICACAO_ENCAMINHADA_CA"),

        @XmlEnumValue("CONCESSAO_TRANSITO_DEFERIDA")
        @JsonProperty("CONCESSAO_TRANSITO_DEFERIDA")
        CONCESSAO_TRANSITO_DEFERIDA("CONCESSAO_TRANSITO_DEFERIDA"),

        @XmlEnumValue("CONCESSAO_TRANSITO_ENCAMINHADA_CA")
        @JsonProperty("CONCESSAO_TRANSITO_ENCAMINHADA_CA")
        CONCESSAO_TRANSITO_ENCAMINHADA_CA("CONCESSAO_TRANSITO_ENCAMINHADA_CA"),

        @XmlEnumValue("CONCLUSAO_TRANSITO_DEFERIDA")
        @JsonProperty("CONCLUSAO_TRANSITO_DEFERIDA")
        CONCLUSAO_TRANSITO_DEFERIDA("CONCLUSAO_TRANSITO_DEFERIDA"),

        @XmlEnumValue("CONCLUSAO_TRANSITO_ENCAMINHADA_CA")
        @JsonProperty("CONCLUSAO_TRANSITO_ENCAMINHADA_CA")
        CONCLUSAO_TRANSITO_ENCAMINHADA_CA("CONCLUSAO_TRANSITO_ENCAMINHADA_CA"),

        @XmlEnumValue("AMARELO")
        @JsonProperty("AMARELO")
        AMARELO("AMARELO"),

        @XmlEnumValue("SIM")
        @JsonProperty("SIM")
        SIM("SIM"),

        @XmlEnumValue("NAO")
        @JsonProperty("NAO")
        NAO("NAO"),

        @XmlEnumValue("CINZA")
        @JsonProperty("CINZA")
        CINZA("CINZA"),

        @XmlEnumValue("SEM_RESULTADO")
        @JsonProperty("SEM_RESULTADO")
        SEM_RESULTADO("SEM_RESULTADO"),

        @XmlEnumValue("POSSUI_INCIDENCIAS")
        @JsonProperty("POSSUI_INCIDENCIAS")
        POSSUI_INCIDENCIAS("POSSUI_INCIDENCIAS"),

        @XmlEnumValue("ENCAMINHADA_ANALISE_FISCAL_SEM_INCIDENCIAS")
        @JsonProperty("ENCAMINHADA_ANALISE_FISCAL_SEM_INCIDENCIAS")
        ENCAMINHADA_ANALISE_FISCAL_SEM_INCIDENCIAS("ENCAMINHADA_ANALISE_FISCAL_SEM_INCIDENCIAS"),

        @XmlEnumValue("ENCAMINHADA_ANALISE_FISCAL_COM_INCIDENCIAS")
        @JsonProperty("ENCAMINHADA_ANALISE_FISCAL_COM_INCIDENCIAS")
        ENCAMINHADA_ANALISE_FISCAL_COM_INCIDENCIAS("ENCAMINHADA_ANALISE_FISCAL_COM_INCIDENCIAS"),

        @XmlEnumValue("DEFERIDA_AUTOMATICAMENTE")
        @JsonProperty("DEFERIDA_AUTOMATICAMENTE")
        DEFERIDA_AUTOMATICAMENTE("DEFERIDA_AUTOMATICAMENTE"),

        @XmlEnumValue("ENCAMINHADA_ANALISE_FISCAL")
        @JsonProperty("ENCAMINHADA_ANALISE_FISCAL")
        ENCAMINHADA_ANALISE_FISCAL("ENCAMINHADA_ANALISE_FISCAL"),

        @XmlEnumValue("POSSUI_INCIDENCIAS_DE_AR_NIVEL_1")
        @JsonProperty("POSSUI_INCIDENCIAS_DE_AR_NIVEL_1")
        POSSUI_INCIDENCIAS_DE_AR_NIVEL_1("POSSUI_INCIDENCIAS_DE_AR_NIVEL_1"),

        @XmlEnumValue("POSSUI_INCIDENCIAS_DE_AR_NIVEL_2")
        @JsonProperty("POSSUI_INCIDENCIAS_DE_AR_NIVEL_2")
        POSSUI_INCIDENCIAS_DE_AR_NIVEL_2("POSSUI_INCIDENCIAS_DE_AR_NIVEL_2"),

        @XmlEnumValue("POSSUI_INCIDENCIAS_DE_AR_NIVEL_3")
        @JsonProperty("POSSUI_INCIDENCIAS_DE_AR_NIVEL_3")
        POSSUI_INCIDENCIAS_DE_AR_NIVEL_3("POSSUI_INCIDENCIAS_DE_AR_NIVEL_3"),

        @XmlEnumValue("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_1")
        @JsonProperty("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_1")
        ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_1("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_1"),

        @XmlEnumValue("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_2")
        @JsonProperty("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_2")
        ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_2("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_2"),

        @XmlEnumValue("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_3")
        @JsonProperty("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_3")
        ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_3("ENCAMINHADA_PARA_ANALISE_FISCAL_COM_INCIDENCIAS_NIVEL_3"),

        @XmlEnumValue("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_1")
        @JsonProperty("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_1")
        EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_1("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_1"),

        @XmlEnumValue("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_2")
        @JsonProperty("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_2")
        EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_2("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_2"),

        @XmlEnumValue("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_3")
        @JsonProperty("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_3")
        EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_3("EXECUTADA_ANALISE_DE_RISCO_COM_INCIDENCIAS_NIVEL_3"),

        @XmlEnumValue("NAO_SE_APLICA")
        @JsonProperty("NAO_SE_APLICA")
        NAO_SE_APLICA("NAO_SE_APLICA"),

        @XmlEnumValue("SEM_APONTAMENTO")
        @JsonProperty("SEM_APONTAMENTO")
        SEM_APONTAMENTO("SEM_APONTAMENTO"),

        @XmlEnumValue("APONTAMENTO_NAO_IMPEDITIVO")
        @JsonProperty("APONTAMENTO_NAO_IMPEDITIVO")
        APONTAMENTO_NAO_IMPEDITIVO("APONTAMENTO_NAO_IMPEDITIVO"),

        @XmlEnumValue("APONTAMENTO_IMPEDITIVO")
        @JsonProperty("APONTAMENTO_IMPEDITIVO")
        APONTAMENTO_IMPEDITIVO("APONTAMENTO_IMPEDITIVO"),

        @XmlEnumValue("COM_APONTAMENTO")
        @JsonProperty("COM_APONTAMENTO")
        COM_APONTAMENTO("COM_APONTAMENTO");


        private final String value;

        ResultadoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static ResultadoEnum fromValue(String v) {
            for (ResultadoEnum b : ResultadoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to ResultadoEnum");
        }
    }

    @XmlElement(name = "resultado")
    @ApiModelProperty(example = "VERDE", value = "")
    private ResultadoEnum resultado = null;

    /**
     * Sigla do órgão da administração pública.&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 30
     *
     * @return orgao
     **/
    @JsonProperty("orgao")
    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public ResultadoAnaliseRiscoItemCover orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Get resultado
     *
     * @return resultado
     **/
    @JsonProperty("resultado")
    public String getResultado() {
        if (resultado == null) {
            return null;
        }
        return resultado.value();
    }

    public void setResultado(ResultadoEnum resultado) {
        this.resultado = resultado;
    }

    public ResultadoAnaliseRiscoItemCover resultado(ResultadoEnum resultado) {
        this.resultado = resultado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoAnaliseRiscoItemCover {\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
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
