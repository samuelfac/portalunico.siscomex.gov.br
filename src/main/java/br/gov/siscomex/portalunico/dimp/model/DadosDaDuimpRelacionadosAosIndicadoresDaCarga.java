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
@XmlType(name = "DadosDaDuimpRelacionadosAosIndicadoresDaCarga", propOrder =
        {"entregaFracionada", "descargaDireta"
        })

@XmlRootElement(name = "DadosDaDuimpRelacionadosAosIndicadoresDaCarga")
public class DadosDaDuimpRelacionadosAosIndicadoresDaCarga {


    @XmlType(name = "EntregaFracionadaEnum")
    @XmlEnum(String.class)
    public enum EntregaFracionadaEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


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
    @ApiModelProperty(example = "S", value = "Indicador para informar que a carga desta Duimp é uma carga rodoviária com entrega fracionada.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador para informar que a carga desta Duimp é uma carga rodoviária com entrega fracionada.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private EntregaFracionadaEnum entregaFracionada = null;


    @XmlType(name = "DescargaDiretaEnum")
    @XmlEnum(String.class)
    public enum DescargaDiretaEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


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
    @ApiModelProperty(example = "S", value = "Indicador para informar que a carga utiliza descarga direta, ou seja, a transferência da mercadoria importada ocorre diretamente do veículo de transporte internacional para armazenamento em recinto não alfandegado.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador para informar que a carga utiliza descarga direta, ou seja, a transferência da mercadoria importada ocorre diretamente do veículo de transporte internacional para armazenamento em recinto não alfandegado.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private DescargaDiretaEnum descargaDireta = null;

    /**
     * Indicador para informar que a carga desta Duimp é uma carga rodoviária com entrega fracionada.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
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

    public DadosDaDuimpRelacionadosAosIndicadoresDaCarga entregaFracionada(EntregaFracionadaEnum entregaFracionada) {
        this.entregaFracionada = entregaFracionada;
        return this;
    }

    /**
     * Indicador para informar que a carga utiliza descarga direta, ou seja, a transferência da mercadoria importada ocorre diretamente do veículo de transporte internacional para armazenamento em recinto não alfandegado.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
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

    public DadosDaDuimpRelacionadosAosIndicadoresDaCarga descargaDireta(DescargaDiretaEnum descargaDireta) {
        this.descargaDireta = descargaDireta;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosDaDuimpRelacionadosAosIndicadoresDaCarga {\n" +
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
