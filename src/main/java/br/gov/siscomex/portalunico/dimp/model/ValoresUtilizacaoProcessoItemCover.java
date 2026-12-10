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
@XmlType(name = "ValoresUtilizacaoProcessoItemCover", propOrder =
        {"indicadorUsoProcesso", "justificativaUsoProcesso", "valorAduaneiroInformado", "tributosInformados"
        })

@XmlRootElement(name = "ValoresUtilizacaoProcessoItemCover")
/**
 * Dados de valores na utilização de processo do item da Duimp.
 **/
@ApiModel(description = "Dados de valores na utilização de processo do item da Duimp.")
public class ValoresUtilizacaoProcessoItemCover {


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

    @XmlElement(name = "justificativaUsoProcesso")
    @ApiModelProperty(value = "Justificativa do uso de processo, só pode ser informado se houver uso de processo")
    /**
     * Justificativa do uso de processo, só pode ser informado se houver uso de processo
     **/
    private String justificativaUsoProcesso = null;

    @XmlElement(name = "valorAduaneiroInformado")
    @ApiModelProperty(example = "30.12", value = "Valor informado da utilização de processo do item, só pode ser informado se houver uso de processo")
    /**
     * Valor informado da utilização de processo do item, só pode ser informado se houver uso de processo
     **/
    private Double valorAduaneiroInformado = null;

    @XmlElement(name = "tributosInformados")
    @ApiModelProperty(value = "")
    @Valid
    private List<TributoValoresUtilizacaoProcessoItemCover> tributosInformados = null;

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

    public ValoresUtilizacaoProcessoItemCover indicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }

    /**
     * Justificativa do uso de processo, só pode ser informado se houver uso de processo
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

    public ValoresUtilizacaoProcessoItemCover justificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
        return this;
    }

    /**
     * Valor informado da utilização de processo do item, só pode ser informado se houver uso de processo
     *
     * @return valorAduaneiroInformado
     **/
    @JsonProperty("valorAduaneiroInformado")
    public Double getValorAduaneiroInformado() {
        return valorAduaneiroInformado;
    }

    public void setValorAduaneiroInformado(Double valorAduaneiroInformado) {
        this.valorAduaneiroInformado = valorAduaneiroInformado;
    }

    public ValoresUtilizacaoProcessoItemCover valorAduaneiroInformado(Double valorAduaneiroInformado) {
        this.valorAduaneiroInformado = valorAduaneiroInformado;
        return this;
    }

    /**
     * Get tributosInformados
     *
     * @return tributosInformados
     **/
    @JsonProperty("tributosInformados")
    public List<TributoValoresUtilizacaoProcessoItemCover> getTributosInformados() {
        return tributosInformados;
    }

    public void setTributosInformados(List<TributoValoresUtilizacaoProcessoItemCover> tributosInformados) {
        this.tributosInformados = tributosInformados;
    }

    public ValoresUtilizacaoProcessoItemCover tributosInformados(List<TributoValoresUtilizacaoProcessoItemCover> tributosInformados) {
        this.tributosInformados = tributosInformados;
        return this;
    }

    public ValoresUtilizacaoProcessoItemCover addTributosInformadosItem(TributoValoresUtilizacaoProcessoItemCover tributosInformadosItem) {
        this.tributosInformados.add(tributosInformadosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ValoresUtilizacaoProcessoItemCover {\n" +
                "    indicadorUsoProcesso: " + toIndentedString(indicadorUsoProcesso) + "\n" +
                "    justificativaUsoProcesso: " + toIndentedString(justificativaUsoProcesso) + "\n" +
                "    valorAduaneiroInformado: " + toIndentedString(valorAduaneiroInformado) + "\n" +
                "    tributosInformados: " + toIndentedString(tributosInformados) + "\n" +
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
