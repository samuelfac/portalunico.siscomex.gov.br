package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CargaIndicadoresCover", propOrder =
        {"entregaFracionada", "descargaDireta"
        })

@XmlRootElement(name = "CargaIndicadoresCover")
public class CargaIndicadoresCover {


    @XmlType(name = "EntregaFracionadaEnum")
    @XmlEnum(String.class)
    public enum EntregaFracionadaEnum {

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

        EntregaFracionadaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static EntregaFracionadaEnum fromValue(String v) {
            for (EntregaFracionadaEnum b : EntregaFracionadaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to EntregaFracionadaEnum");
        }
    }

    @XmlElement(name = "entregaFracionada")
    @ApiModelProperty(example = "SIM", value = "Indicador de uso de carga fracionada. Caso não informado será considerado como NAO. Esse campo somente poderá ser informado como SIM para cargas rodoviárias fracionadas em que não haja chegada de nenhum caminhão.<br>Domínio:")
    /**
     * Indicador de uso de carga fracionada. Caso não informado será considerado como NAO. Esse campo somente poderá ser informado como SIM para cargas rodoviárias fracionadas em que não haja chegada de nenhum caminhão.<br>Domínio:
     **/
    private EntregaFracionadaEnum entregaFracionada = null;


    @XmlType(name = "DescargaDiretaEnum")
    @XmlEnum(String.class)
    public enum DescargaDiretaEnum {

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

        DescargaDiretaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static DescargaDiretaEnum fromValue(String v) {
            for (DescargaDiretaEnum b : DescargaDiretaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to DescargaDiretaEnum");
        }
    }

    @XmlElement(name = "descargaDireta")
    @ApiModelProperty(example = "SIM", value = "Indicador de descarga direta. Caso não informado será considerado como NAO. Esse campo somente poderá ser informado como SIM para cargas aquaviárias do tipo de item granel.<br>Domínio:")
    /**
     * Indicador de descarga direta. Caso não informado será considerado como NAO. Esse campo somente poderá ser informado como SIM para cargas aquaviárias do tipo de item granel.<br>Domínio:
     **/
    private DescargaDiretaEnum descargaDireta = null;

    /**
     * Indicador de uso de carga fracionada. Caso não informado será considerado como NAO. Esse campo somente poderá ser informado como SIM para cargas rodoviárias fracionadas em que não haja chegada de nenhum caminhão.&lt;br&gt;Domínio:
     *
     * @return entregaFracionada
     **/
    @JsonProperty("entregaFracionada")
    public String getEntregaFracionada() {
        if (entregaFracionada == null) {
            return null;
        }
        return entregaFracionada.value();
    }

    public void setEntregaFracionada(EntregaFracionadaEnum entregaFracionada) {
        this.entregaFracionada = entregaFracionada;
    }

    public CargaIndicadoresCover entregaFracionada(EntregaFracionadaEnum entregaFracionada) {
        this.entregaFracionada = entregaFracionada;
        return this;
    }

    /**
     * Indicador de descarga direta. Caso não informado será considerado como NAO. Esse campo somente poderá ser informado como SIM para cargas aquaviárias do tipo de item granel.&lt;br&gt;Domínio:
     *
     * @return descargaDireta
     **/
    @JsonProperty("descargaDireta")
    public String getDescargaDireta() {
        if (descargaDireta == null) {
            return null;
        }
        return descargaDireta.value();
    }

    public void setDescargaDireta(DescargaDiretaEnum descargaDireta) {
        this.descargaDireta = descargaDireta;
    }

    public CargaIndicadoresCover descargaDireta(DescargaDiretaEnum descargaDireta) {
        this.descargaDireta = descargaDireta;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CargaIndicadoresCover {\n" +
                "    entregaFracionada: " + toIndentedString(entregaFracionada) + "\n" +
                "    descargaDireta: " + toIndentedString(descargaDireta) + "\n" +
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
