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
@XmlType(name = "SefazDrawbackCover", propOrder =
        {"indicadorUsoProcesso", "justificativaUsoProcesso"
        })

@XmlRootElement(name = "SefazDrawbackCover")
/**
 * Informações relativas a Drawback
 **/
@ApiModel(description = "Informações relativas a Drawback")
public class SefazDrawbackCover {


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
    @ApiModelProperty(example = "S", value = "Indicador de uso de processo judicial para o AC Drawback associado ao item.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de uso de processo judicial para o AC Drawback associado ao item.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorUsoProcessoEnum indicadorUsoProcesso = null;

    @XmlElement(name = "justificativaUsoProcesso")
    @ApiModelProperty(example = "Exemplo de justificativa", value = "Texto com justificativa para utilização do processo judicial para o AC Drawback associado ao item.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250")
    /**
     * Texto com justificativa para utilização do processo judicial para o AC Drawback associado ao item.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250
     **/
    private String justificativaUsoProcesso = null;

    /**
     * Indicador de uso de processo judicial para o AC Drawback associado ao item.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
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

    public SefazDrawbackCover indicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }

    /**
     * Texto com justificativa para utilização do processo judicial para o AC Drawback associado ao item.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 250
     *
     * @return justificativaUsoProcesso
     **/
    @JsonProperty("justificativaUsoProcesso")
    public String getJustificativaUsoProcesso() {
        return justificativaUsoProcesso;
    }

    public void setJustificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
    }

    public SefazDrawbackCover justificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazDrawbackCover {\n" +
                "    indicadorUsoProcesso: " + toIndentedString(indicadorUsoProcesso) + "\n" +
                "    justificativaUsoProcesso: " + toIndentedString(justificativaUsoProcesso) + "\n" +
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
