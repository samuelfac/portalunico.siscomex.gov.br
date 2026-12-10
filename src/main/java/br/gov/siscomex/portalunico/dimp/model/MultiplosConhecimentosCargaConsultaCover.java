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
@XmlType(name = "MultiplosConhecimentosCargaConsultaCover", propOrder =
        {"indicadorUsoMultiplosConhecimentosCarga", "cargasReferenciadas"
        })

@XmlRootElement(name = "MultiplosConhecimentosCargaConsultaCover")
/**
 * Múltiplos conhecimentos de carga
 **/
@ApiModel(description = "Múltiplos conhecimentos de carga")
public class MultiplosConhecimentosCargaConsultaCover {


    @XmlType(name = "IndicadorUsoMultiplosConhecimentosCargaEnum")
    @XmlEnum(String.class)
    public enum IndicadorUsoMultiplosConhecimentosCargaEnum {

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

        IndicadorUsoMultiplosConhecimentosCargaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorUsoMultiplosConhecimentosCargaEnum fromValue(String v) {
            for (IndicadorUsoMultiplosConhecimentosCargaEnum b : IndicadorUsoMultiplosConhecimentosCargaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorUsoMultiplosConhecimentosCargaEnum");
        }
    }

    @XmlElement(name = "indicadorUsoMultiplosConhecimentosCarga")
    @ApiModelProperty(example = "SIM", value = "Indicador de uso de múltiplos conhecimentos de carga.<br>Domínio:")
    /**
     * Indicador de uso de múltiplos conhecimentos de carga.<br>Domínio:
     **/
    private IndicadorUsoMultiplosConhecimentosCargaEnum indicadorUsoMultiplosConhecimentosCarga = null;

    @XmlElement(name = "cargasReferenciadas")
    @ApiModelProperty(value = "")
    @Valid
    private List<MultiplosConhecimentosCargaReferenciadaConsultaCover> cargasReferenciadas = null;

    /**
     * Indicador de uso de múltiplos conhecimentos de carga.&lt;br&gt;Domínio:
     *
     * @return indicadorUsoMultiplosConhecimentosCarga
     **/
    @JsonProperty("indicadorUsoMultiplosConhecimentosCarga")
    public String getIndicadorUsoMultiplosConhecimentosCarga() {
        if (indicadorUsoMultiplosConhecimentosCarga == null) {
            return null;
        }
        return indicadorUsoMultiplosConhecimentosCarga.value();
    }

    public void setIndicadorUsoMultiplosConhecimentosCarga(IndicadorUsoMultiplosConhecimentosCargaEnum indicadorUsoMultiplosConhecimentosCarga) {
        this.indicadorUsoMultiplosConhecimentosCarga = indicadorUsoMultiplosConhecimentosCarga;
    }

    public MultiplosConhecimentosCargaConsultaCover indicadorUsoMultiplosConhecimentosCarga(IndicadorUsoMultiplosConhecimentosCargaEnum indicadorUsoMultiplosConhecimentosCarga) {
        this.indicadorUsoMultiplosConhecimentosCarga = indicadorUsoMultiplosConhecimentosCarga;
        return this;
    }

    /**
     * Get cargasReferenciadas
     *
     * @return cargasReferenciadas
     **/
    @JsonProperty("cargasReferenciadas")
    public List<MultiplosConhecimentosCargaReferenciadaConsultaCover> getCargasReferenciadas() {
        return cargasReferenciadas;
    }

    public void setCargasReferenciadas(List<MultiplosConhecimentosCargaReferenciadaConsultaCover> cargasReferenciadas) {
        this.cargasReferenciadas = cargasReferenciadas;
    }

    public MultiplosConhecimentosCargaConsultaCover cargasReferenciadas(List<MultiplosConhecimentosCargaReferenciadaConsultaCover> cargasReferenciadas) {
        this.cargasReferenciadas = cargasReferenciadas;
        return this;
    }

    public MultiplosConhecimentosCargaConsultaCover addCargasReferenciadasItem(MultiplosConhecimentosCargaReferenciadaConsultaCover cargasReferenciadasItem) {
        this.cargasReferenciadas.add(cargasReferenciadasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class MultiplosConhecimentosCargaConsultaCover {\n" +
                "    indicadorUsoMultiplosConhecimentosCarga: " + toIndentedString(indicadorUsoMultiplosConhecimentosCarga) + "\n" +
                "    cargasReferenciadas: " + toIndentedString(cargasReferenciadas) + "\n" +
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
