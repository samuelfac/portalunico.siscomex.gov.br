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
@XmlType(name = "SefazLPCOCover", propOrder =
        {"indicadorUsoProcesso", "indicadorDispensaLPCO"
        })

@XmlRootElement(name = "SefazLPCOCover")
/**
 * Dados do LPCO
 **/
@ApiModel(description = "Dados do LPCO")
public class SefazLPCOCover {


    @XmlType(name = "IndicadorUsoProcessoEnum")
    @XmlEnum(String.class)
    public enum IndicadorUsoProcessoEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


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
    @ApiModelProperty(example = "S", value = "Indicador de uso de processo judicial para LPCO.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de uso de processo judicial para LPCO.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorUsoProcessoEnum indicadorUsoProcesso = null;


    @XmlType(name = "IndicadorDispensaLPCOEnum")
    @XmlEnum(String.class)
    public enum IndicadorDispensaLPCOEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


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
    @ApiModelProperty(example = "S", value = "Indicador de uso de processo judicial para haver a dispensa do LPCO.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de uso de processo judicial para haver a dispensa do LPCO.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorDispensaLPCOEnum indicadorDispensaLPCO = null;

    /**
     * Indicador de uso de processo judicial para LPCO.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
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

    public SefazLPCOCover indicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }

    /**
     * Indicador de uso de processo judicial para haver a dispensa do LPCO.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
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

    public SefazLPCOCover indicadorDispensaLPCO(IndicadorDispensaLPCOEnum indicadorDispensaLPCO) {
        this.indicadorDispensaLPCO = indicadorDispensaLPCO;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazLPCOCover {\n" +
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
