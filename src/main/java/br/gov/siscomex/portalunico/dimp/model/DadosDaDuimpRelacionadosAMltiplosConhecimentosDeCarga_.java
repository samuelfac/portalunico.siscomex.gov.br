package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@XmlType(name = "DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_", propOrder =
        {"indicadorUsoMultiplosConhecimentosCarga", "cargasReferenciadas"
        })

@XmlRootElement(name = "DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_")
public class DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ {


    @XmlType(name = "IndicadorUsoMultiplosConhecimentosCargaEnum")
    @XmlEnum(String.class)
    public enum IndicadorUsoMultiplosConhecimentosCargaEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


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
    @ApiModelProperty(example = "S", value = "Indicador de uso de múltiplos conhecimentos de carga na declaração.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de uso de múltiplos conhecimentos de carga na declaração.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorUsoMultiplosConhecimentosCargaEnum indicadorUsoMultiplosConhecimentosCarga = null;

    @XmlElement(name = "cargasReferenciadas")
    @ApiModelProperty(value = "Lista de cargas referenciadas associadas à carga com múltiplos conhecimentos.")
    @Valid
    /**
     * Lista de cargas referenciadas associadas à carga com múltiplos conhecimentos.
     **/
    private List<DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_> cargasReferenciadas = null;

    /**
     * Indicador de uso de múltiplos conhecimentos de carga na declaração.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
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

    public DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ indicadorUsoMultiplosConhecimentosCarga(IndicadorUsoMultiplosConhecimentosCargaEnum indicadorUsoMultiplosConhecimentosCarga) {
        this.indicadorUsoMultiplosConhecimentosCarga = indicadorUsoMultiplosConhecimentosCarga;
        return this;
    }

    /**
     * Lista de cargas referenciadas associadas à carga com múltiplos conhecimentos.
     *
     * @return cargasReferenciadas
     **/
    @JsonProperty("cargasReferenciadas")
    public List<DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_> getCargasReferenciadas() {
        return cargasReferenciadas;
    }

    public void setCargasReferenciadas(List<DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_> cargasReferenciadas) {
        this.cargasReferenciadas = cargasReferenciadas;
    }

    public DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ cargasReferenciadas(List<DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_> cargasReferenciadas) {
        this.cargasReferenciadas = cargasReferenciadas;
        return this;
    }

    public DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ addCargasReferenciadasItem(DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ cargasReferenciadasItem) {
        this.cargasReferenciadas.add(cargasReferenciadasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosDaDuimpRelacionadosAMltiplosConhecimentosDeCarga_ {\n" +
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
