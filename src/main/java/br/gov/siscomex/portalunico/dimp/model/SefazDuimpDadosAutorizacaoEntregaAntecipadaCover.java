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
@XmlType(name = "SefazDuimpDadosAutorizacaoEntregaAntecipadaCover", propOrder =
        {"indicadorEntregaAntecipadaAutorizada", "dataEntregaAntecipadaAutorizada"
        })

@XmlRootElement(name = "SefazDuimpDadosAutorizacaoEntregaAntecipadaCover")
/**
 * Dados da Duimp relacionados à autorização de entrega antecipada
 **/
@ApiModel(description = "Dados da Duimp relacionados à autorização de entrega antecipada")
public class SefazDuimpDadosAutorizacaoEntregaAntecipadaCover {


    @XmlType(name = "IndicadorEntregaAntecipadaAutorizadaEnum")
    @XmlEnum(String.class)
    public enum IndicadorEntregaAntecipadaAutorizadaEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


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
    @ApiModelProperty(example = "S", value = "Indicador de Duimp com entrega antecipada autorizada.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de Duimp com entrega antecipada autorizada.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorEntregaAntecipadaAutorizadaEnum indicadorEntregaAntecipadaAutorizada = null;

    @XmlElement(name = "dataEntregaAntecipadaAutorizada")
    @ApiModelProperty(example = "2019-01-30", value = "Data em que o último órgão indicou a entrega antecipada autorizada.<br>Formato: 'yyyy-MM-dd'")
    /**
     * Data em que o último órgão indicou a entrega antecipada autorizada.<br>Formato: 'yyyy-MM-dd'
     **/
    private String dataEntregaAntecipadaAutorizada = null;

    /**
     * Indicador de Duimp com entrega antecipada autorizada.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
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

    public SefazDuimpDadosAutorizacaoEntregaAntecipadaCover indicadorEntregaAntecipadaAutorizada(IndicadorEntregaAntecipadaAutorizadaEnum indicadorEntregaAntecipadaAutorizada) {
        this.indicadorEntregaAntecipadaAutorizada = indicadorEntregaAntecipadaAutorizada;
        return this;
    }

    /**
     * Data em que o último órgão indicou a entrega antecipada autorizada.&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;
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

    public SefazDuimpDadosAutorizacaoEntregaAntecipadaCover dataEntregaAntecipadaAutorizada(String dataEntregaAntecipadaAutorizada) {
        this.dataEntregaAntecipadaAutorizada = dataEntregaAntecipadaAutorizada;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazDuimpDadosAutorizacaoEntregaAntecipadaCover {\n" +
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
