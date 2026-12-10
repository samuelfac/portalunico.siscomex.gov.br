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
@XmlType(name = "SituacaoDuimpConsultaDepositarioCover", propOrder =
        {"situacaoDuimp", "canal", "dataDesembaraco"
        })

@XmlRootElement(name = "SituacaoDuimpConsultaDepositarioCover")
/**
 * Tipos de situações e controles da declaração única de importação para a API do depositário.
 **/
@ApiModel(description = "Tipos de situações e controles da declaração única de importação para a API do depositário.")
public class SituacaoDuimpConsultaDepositarioCover {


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


    @XmlType(name = "CanalEnum")
    @XmlEnum(String.class)
    public enum CanalEnum {

        @XmlEnumValue("VERDE")
        @JsonProperty("VERDE")
        VERDE("VERDE"),

        @XmlEnumValue("AMARELO")
        @JsonProperty("AMARELO")
        AMARELO("AMARELO"),

        @XmlEnumValue("VERMELHO")
        @JsonProperty("VERMELHO")
        VERMELHO("VERMELHO"),

        @XmlEnumValue("CINZA")
        @JsonProperty("CINZA")
        CINZA("CINZA");


        private final String value;

        CanalEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static CanalEnum fromValue(String v) {
            for (CanalEnum b : CanalEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to CanalEnum");
        }
    }

    @XmlElement(name = "canal")
    @ApiModelProperty(example = "VERDE", value = "Canais da análise de risco.<br>Domínio:")
    /**
     * Canais da análise de risco.<br>Domínio:
     **/
    private CanalEnum canal = null;

    @XmlElement(name = "dataDesembaraco")
    @ApiModelProperty(example = "2021-05-25T15:53:18-0300", value = "Data e hora do desembaraço da duimp.")
    /**
     * Data e hora do desembaraço da duimp.
     **/
    private String dataDesembaraco = null;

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

    public SituacaoDuimpConsultaDepositarioCover situacaoDuimp(SituacaoDuimpEnum situacaoDuimp) {
        this.situacaoDuimp = situacaoDuimp;
        return this;
    }

    /**
     * Canais da análise de risco.&lt;br&gt;Domínio:
     *
     * @return canal
     **/
    @JsonProperty("canal")
    public String getCanal() {
        if (canal == null) {
            return null;
        }
        return canal.value();
    }

    public void setCanal(CanalEnum canal) {
        this.canal = canal;
    }

    public SituacaoDuimpConsultaDepositarioCover canal(CanalEnum canal) {
        this.canal = canal;
        return this;
    }

    /**
     * Data e hora do desembaraço da duimp.
     *
     * @return dataDesembaraco
     **/
    @JsonProperty("dataDesembaraco")
    public String getDataDesembaraco() {
        return dataDesembaraco;
    }

    public void setDataDesembaraco(String dataDesembaraco) {
        this.dataDesembaraco = dataDesembaraco;
    }

    public SituacaoDuimpConsultaDepositarioCover dataDesembaraco(String dataDesembaraco) {
        this.dataDesembaraco = dataDesembaraco;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SituacaoDuimpConsultaDepositarioCover {\n" +
                "    situacaoDuimp: " + toIndentedString(situacaoDuimp) + "\n" +
                "    canal: " + toIndentedString(canal) + "\n" +
                "    dataDesembaraco: " + toIndentedString(dataDesembaraco) + "\n" +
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
