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
@XmlType(name = "DadosAutorizacaoEntregaAntecipadaCover", propOrder =
        {"indicadorEntregaAntecipadaAutorizada", "dataEntregaAntecipadaAutorizada"
        })

@XmlRootElement(name = "DadosAutorizacaoEntregaAntecipadaCover")
/**
 * Dados da Duimp relacionados a autorizacao de entrega antecipada
 **/
@ApiModel(description = "Dados da Duimp relacionados a autorizacao de entrega antecipada")
public class DadosAutorizacaoEntregaAntecipadaCover {


    @XmlType(name = "IndicadorEntregaAntecipadaAutorizadaEnum")
    @XmlEnum(String.class)
    public enum IndicadorEntregaAntecipadaAutorizadaEnum {

        @XmlEnumValue("SIM")
        @JsonProperty("SIM")
        SIM("SIM"),

        @XmlEnumValue("NAO")
        @JsonProperty("NAO")
        NAO("NAO");


        private final String value;

        IndicadorEntregaAntecipadaAutorizadaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorEntregaAntecipadaAutorizadaEnum fromValue(String v) {
            for (IndicadorEntregaAntecipadaAutorizadaEnum b : IndicadorEntregaAntecipadaAutorizadaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorEntregaAntecipadaAutorizadaEnum");
        }
    }

    @XmlElement(name = "indicadorEntregaAntecipadaAutorizada")
    @ApiModelProperty(example = "SIM", value = "Indicador de autorizacao de entrega antecipada para todos os orgaos envolvidos.")
    /**
     * Indicador de autorizacao de entrega antecipada para todos os orgaos envolvidos.
     **/
    private IndicadorEntregaAntecipadaAutorizadaEnum indicadorEntregaAntecipadaAutorizada = null;

    @XmlElement(name = "dataEntregaAntecipadaAutorizada")
    @ApiModelProperty(example = "2026-01-31", value = "Data da autorizacao de entrega antecipada registrada pelo ultimo orgao envolvido.")
    /**
     * Data da autorizacao de entrega antecipada registrada pelo ultimo orgao envolvido.
     **/
    private String dataEntregaAntecipadaAutorizada = null;

    /**
     * Indicador de autorizacao de entrega antecipada para todos os orgaos envolvidos.
     *
     * @return indicadorEntregaAntecipadaAutorizada
     **/
    @JsonProperty("indicadorEntregaAntecipadaAutorizada")
    public String getIndicadorEntregaAntecipadaAutorizada() {
        if (indicadorEntregaAntecipadaAutorizada == null) {
            return null;
        }
        return indicadorEntregaAntecipadaAutorizada.value();
    }

    public void setIndicadorEntregaAntecipadaAutorizada(IndicadorEntregaAntecipadaAutorizadaEnum indicadorEntregaAntecipadaAutorizada) {
        this.indicadorEntregaAntecipadaAutorizada = indicadorEntregaAntecipadaAutorizada;
    }

    public DadosAutorizacaoEntregaAntecipadaCover indicadorEntregaAntecipadaAutorizada(IndicadorEntregaAntecipadaAutorizadaEnum indicadorEntregaAntecipadaAutorizada) {
        this.indicadorEntregaAntecipadaAutorizada = indicadorEntregaAntecipadaAutorizada;
        return this;
    }

    /**
     * Data da autorizacao de entrega antecipada registrada pelo ultimo orgao envolvido.
     *
     * @return dataEntregaAntecipadaAutorizada
     **/
    @JsonProperty("dataEntregaAntecipadaAutorizada")
    public String getDataEntregaAntecipadaAutorizada() {
        return dataEntregaAntecipadaAutorizada;
    }

    public void setDataEntregaAntecipadaAutorizada(String dataEntregaAntecipadaAutorizada) {
        this.dataEntregaAntecipadaAutorizada = dataEntregaAntecipadaAutorizada;
    }

    public DadosAutorizacaoEntregaAntecipadaCover dataEntregaAntecipadaAutorizada(String dataEntregaAntecipadaAutorizada) {
        this.dataEntregaAntecipadaAutorizada = dataEntregaAntecipadaAutorizada;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosAutorizacaoEntregaAntecipadaCover {\n" +
                "    indicadorEntregaAntecipadaAutorizada: " + toIndentedString(indicadorEntregaAntecipadaAutorizada) + "\n" +
                "    dataEntregaAntecipadaAutorizada: " + toIndentedString(dataEntregaAntecipadaAutorizada) + "\n" +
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
