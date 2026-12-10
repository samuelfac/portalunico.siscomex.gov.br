package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LpcoUtilizacaoProcessoItemCover", propOrder =
        {"indicadorUsoProcesso", "indicadorDispensaLPCO"
        })

@XmlRootElement(name = "LpcoUtilizacaoProcessoItemCover")
public class LpcoUtilizacaoProcessoItemCover {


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


    @XmlType(name = "IndicadorDispensaLPCOEnum")
    @XmlEnum(String.class)
    public enum IndicadorDispensaLPCOEnum {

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

        IndicadorDispensaLPCOEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorDispensaLPCOEnum fromValue(String v) {
            for (IndicadorDispensaLPCOEnum b : IndicadorDispensaLPCOEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorDispensaLPCOEnum");
        }
    }

    @XmlElement(name = "indicadorDispensaLPCO")
    @ApiModelProperty(example = "SIM", value = "Indicador de LPCO dispensável.<br>Domínio:")
    /**
     * Indicador de LPCO dispensável.<br>Domínio:
     **/
    private IndicadorDispensaLPCOEnum indicadorDispensaLPCO = null;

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

    public LpcoUtilizacaoProcessoItemCover indicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }

    /**
     * Indicador de LPCO dispensável.&lt;br&gt;Domínio:
     *
     * @return indicadorDispensaLPCO
     **/
    @JsonProperty("indicadorDispensaLPCO")
    public String getIndicadorDispensaLPCO() {
        if (indicadorDispensaLPCO == null) {
            return null;
        }
        return indicadorDispensaLPCO.value();
    }

    public void setIndicadorDispensaLPCO(IndicadorDispensaLPCOEnum indicadorDispensaLPCO) {
        this.indicadorDispensaLPCO = indicadorDispensaLPCO;
    }

    public LpcoUtilizacaoProcessoItemCover indicadorDispensaLPCO(IndicadorDispensaLPCOEnum indicadorDispensaLPCO) {
        this.indicadorDispensaLPCO = indicadorDispensaLPCO;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class LpcoUtilizacaoProcessoItemCover {\n" +
                "    indicadorUsoProcesso: " + toIndentedString(indicadorUsoProcesso) + "\n" +
                "    indicadorDispensaLPCO: " + toIndentedString(indicadorDispensaLPCO) + "\n" +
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
