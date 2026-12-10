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
@XmlType(name = "UtilizacaoProcessoCover", propOrder =
        {"indicadorUsoProcessoValoresCalculados", "frete"
        })

@XmlRootElement(name = "UtilizacaoProcessoCover")
/**
 * Dados sobre a utilização de procesos.
 **/
@ApiModel(description = "Dados sobre a utilização de procesos.")
public class UtilizacaoProcessoCover {


    @XmlType(name = "IndicadorUsoProcessoValoresCalculadosEnum")
    @XmlEnum(String.class)
    public enum IndicadorUsoProcessoValoresCalculadosEnum {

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

        IndicadorUsoProcessoValoresCalculadosEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorUsoProcessoValoresCalculadosEnum fromValue(String v) {
            for (IndicadorUsoProcessoValoresCalculadosEnum b : IndicadorUsoProcessoValoresCalculadosEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorUsoProcessoValoresCalculadosEnum");
        }
    }

    @XmlElement(name = "indicadorUsoProcessoValoresCalculados")
    @ApiModelProperty(example = "SIM", value = "Indicador de uso de processo. Atributo descontinuado, para indicar o uso de processo para valores utilize as funcionalidades associadas a Itens da Duimp. <br>O valor informando neste atributo será ignorado pelo sistema até sua exclusão definitiva da API. <br>Domínio:")
    /**
     * Indicador de uso de processo. Atributo descontinuado, para indicar o uso de processo para valores utilize as funcionalidades associadas a Itens da Duimp. <br>O valor informando neste atributo será ignorado pelo sistema até sua exclusão definitiva da API. <br>Domínio:
     **/
    private IndicadorUsoProcessoValoresCalculadosEnum indicadorUsoProcessoValoresCalculados = null;

    @XmlElement(name = "frete")
    @ApiModelProperty(value = "")
    @Valid
    private UtilizacaoProcessoFreteCover frete = null;

    /**
     * Indicador de uso de processo. Atributo descontinuado, para indicar o uso de processo para valores utilize as funcionalidades associadas a Itens da Duimp. &lt;br&gt;O valor informando neste atributo será ignorado pelo sistema até sua exclusão definitiva da API. &lt;br&gt;Domínio:
     *
     * @return indicadorUsoProcessoValoresCalculados
     **/
    @JsonProperty("indicadorUsoProcessoValoresCalculados")
    public String getIndicadorUsoProcessoValoresCalculados() {
        if (indicadorUsoProcessoValoresCalculados == null) {
            return null;
        }
        return indicadorUsoProcessoValoresCalculados.value();
    }

    public void setIndicadorUsoProcessoValoresCalculados(IndicadorUsoProcessoValoresCalculadosEnum indicadorUsoProcessoValoresCalculados) {
        this.indicadorUsoProcessoValoresCalculados = indicadorUsoProcessoValoresCalculados;
    }

    public UtilizacaoProcessoCover indicadorUsoProcessoValoresCalculados(IndicadorUsoProcessoValoresCalculadosEnum indicadorUsoProcessoValoresCalculados) {
        this.indicadorUsoProcessoValoresCalculados = indicadorUsoProcessoValoresCalculados;
        return this;
    }

    /**
     * Get frete
     *
     * @return frete
     **/
    @JsonProperty("frete")
    public UtilizacaoProcessoFreteCover getFrete() {
        return frete;
    }

    public void setFrete(UtilizacaoProcessoFreteCover frete) {
        this.frete = frete;
    }

    public UtilizacaoProcessoCover frete(UtilizacaoProcessoFreteCover frete) {
        this.frete = frete;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class UtilizacaoProcessoCover {\n" +
                "    indicadorUsoProcessoValoresCalculados: " + toIndentedString(indicadorUsoProcessoValoresCalculados) + "\n" +
                "    frete: " + toIndentedString(frete) + "\n" +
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
