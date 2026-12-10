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
@XmlType(name = "UtilizacaoProcessoValorCalculadoCover", propOrder =
        {"tributosProcesso", "indicadorUsoProcesso"
        })

@XmlRootElement(name = "UtilizacaoProcessoValorCalculadoCover")
/**
 * Utilização de processo nos valores calculados
 **/
@ApiModel(description = "Utilização de processo nos valores calculados")
public class UtilizacaoProcessoValorCalculadoCover {

    @XmlElement(name = "tributosProcesso")
    @ApiModelProperty(value = "")
    @Valid
    private List<InformaesSobreAUtilizaoDeProcessoNoTributo> tributosProcesso = null;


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

    /**
     * Get tributosProcesso
     *
     * @return tributosProcesso
     **/
    @JsonProperty("tributosProcesso")
    public List<InformaesSobreAUtilizaoDeProcessoNoTributo> getTributosProcesso() {
        return tributosProcesso;
    }

    public void setTributosProcesso(List<InformaesSobreAUtilizaoDeProcessoNoTributo> tributosProcesso) {
        this.tributosProcesso = tributosProcesso;
    }

    public UtilizacaoProcessoValorCalculadoCover tributosProcesso(List<InformaesSobreAUtilizaoDeProcessoNoTributo> tributosProcesso) {
        this.tributosProcesso = tributosProcesso;
        return this;
    }

    public UtilizacaoProcessoValorCalculadoCover addTributosProcessoItem(InformaesSobreAUtilizaoDeProcessoNoTributo tributosProcessoItem) {
        this.tributosProcesso.add(tributosProcessoItem);
        return this;
    }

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

    public UtilizacaoProcessoValorCalculadoCover indicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class UtilizacaoProcessoValorCalculadoCover {\n" +
                "    tributosProcesso: " + toIndentedString(tributosProcesso) + "\n" +
                "    indicadorUsoProcesso: " + toIndentedString(indicadorUsoProcesso) + "\n" +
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
