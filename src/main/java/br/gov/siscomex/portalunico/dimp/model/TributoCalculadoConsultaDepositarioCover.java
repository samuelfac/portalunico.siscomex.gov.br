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
@XmlType(name = "TributoCalculadoConsultaDepositarioCover", propOrder =
        {"tipo", "codigoFundamentoLegalNormal"
        })

@XmlRootElement(name = "TributoCalculadoConsultaDepositarioCover")
/**
 * Valores do cálculo do tributo.
 **/
@ApiModel(description = "Valores do cálculo do tributo.")
public class TributoCalculadoConsultaDepositarioCover {


    @XmlType(name = "TipoEnum")
    @XmlEnum(String.class)
    public enum TipoEnum {

        @XmlEnumValue("II")
        @JsonProperty("II")
        II("II"),

        @XmlEnumValue("SALVAGUARDA")
        @JsonProperty("SALVAGUARDA")
        SALVAGUARDA("SALVAGUARDA"),

        @XmlEnumValue("IPI")
        @JsonProperty("IPI")
        IPI("IPI"),

        @XmlEnumValue("PIS")
        @JsonProperty("PIS")
        PIS("PIS"),

        @XmlEnumValue("COFINS")
        @JsonProperty("COFINS")
        COFINS("COFINS"),

        @XmlEnumValue("CIDE")
        @JsonProperty("CIDE")
        CIDE("CIDE"),

        @XmlEnumValue("ANTIDUMPING")
        @JsonProperty("ANTIDUMPING")
        ANTIDUMPING("ANTIDUMPING"),

        @XmlEnumValue("MEDIDAS_COMPENSATORIAS")
        @JsonProperty("MEDIDAS_COMPENSATORIAS")
        MEDIDAS_COMPENSATORIAS("MEDIDAS_COMPENSATORIAS"),

        @XmlEnumValue("CBS")
        @JsonProperty("CBS")
        CBS("CBS"),

        @XmlEnumValue("IBS_ESTADUAL")
        @JsonProperty("IBS_ESTADUAL")
        IBS_ESTADUAL("IBS_ESTADUAL"),

        @XmlEnumValue("IBS_MUNICIPAL")
        @JsonProperty("IBS_MUNICIPAL")
        IBS_MUNICIPAL("IBS_MUNICIPAL"),

        @XmlEnumValue("TipoTributoItemCover")
        @JsonProperty("TipoTributoItemCover")
        TIPOTRIBUTOITEMCOVER("TipoTributoItemCover");


        private final String value;

        TipoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoEnum fromValue(String v) {
            for (TipoEnum b : TipoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoEnum");
        }
    }

    @XmlElement(name = "tipo")
    @ApiModelProperty(example = "II", value = "Tipo de impostos (códigos de receita principal únicos).<br>Domínio:")
    /**
     * Tipo de impostos (códigos de receita principal únicos).<br>Domínio:
     **/
    private TipoEnum tipo = null;

    @XmlElement(name = "codigoFundamentoLegalNormal")
    @ApiModelProperty(example = "1001", value = "Código do fundamento legal do regime tributário de importação utilizado na declaração.<br>Domínio: Fundamentos legais existentes no sistema Tratamento Tributário.")
    /**
     * Código do fundamento legal do regime tributário de importação utilizado na declaração.<br>Domínio: Fundamentos legais existentes no sistema Tratamento Tributário.
     **/
    private Integer codigoFundamentoLegalNormal = null;

    /**
     * Tipo de impostos (códigos de receita principal únicos).&lt;br&gt;Domínio:
     *
     * @return tipo
     **/
    @JsonProperty("tipo")
    public String getTipo() {
        if (tipo == null) {
            return null;
        }
        return tipo.value();
    }

    public void setTipo(TipoEnum tipo) {
        this.tipo = tipo;
    }

    public TributoCalculadoConsultaDepositarioCover tipo(TipoEnum tipo) {
        this.tipo = tipo;
        return this;
    }

    /**
     * Código do fundamento legal do regime tributário de importação utilizado na declaração.&lt;br&gt;Domínio: Fundamentos legais existentes no sistema Tratamento Tributário.
     *
     * @return codigoFundamentoLegalNormal
     **/
    @JsonProperty("codigoFundamentoLegalNormal")
    public Integer getCodigoFundamentoLegalNormal() {
        return codigoFundamentoLegalNormal;
    }

    public void setCodigoFundamentoLegalNormal(Integer codigoFundamentoLegalNormal) {
        this.codigoFundamentoLegalNormal = codigoFundamentoLegalNormal;
    }

    public TributoCalculadoConsultaDepositarioCover codigoFundamentoLegalNormal(Integer codigoFundamentoLegalNormal) {
        this.codigoFundamentoLegalNormal = codigoFundamentoLegalNormal;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class TributoCalculadoConsultaDepositarioCover {\n" +
                "    tipo: " + toIndentedString(tipo) + "\n" +
                "    codigoFundamentoLegalNormal: " + toIndentedString(codigoFundamentoLegalNormal) + "\n" +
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
