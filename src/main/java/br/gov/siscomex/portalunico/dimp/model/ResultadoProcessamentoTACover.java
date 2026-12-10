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
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoProcessamentoTACover", propOrder =
        {"dataProcessamento", "resultadoConsolidadoTA"
        })

@XmlRootElement(name = "ResultadoProcessamentoTACover")
/**
 * Resultados do tratamento administrativo.
 **/
@ApiModel(description = "Resultados do tratamento administrativo.")
public class ResultadoProcessamentoTACover {

    @XmlElement(name = "dataProcessamento")
    @ApiModelProperty(value = "Data do diagnóstico que gerou o resultado.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'")
    /**
     * Data do diagnóstico que gerou o resultado.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'
     **/
    private OffsetDateTime dataProcessamento = null;


    @XmlType(name = "ResultadoConsolidadoTAEnum")
    @XmlEnum(String.class)
    public enum ResultadoConsolidadoTAEnum {

        @XmlEnumValue("DISPENSADO")
        @JsonProperty("DISPENSADO")
        DISPENSADO("DISPENSADO"),

        @XmlEnumValue("DEFERIDO")
        @JsonProperty("DEFERIDO")
        DEFERIDO("DEFERIDO"),

        @XmlEnumValue("ALERTA")
        @JsonProperty("ALERTA")
        ALERTA("ALERTA"),

        @XmlEnumValue("PENDENTE")
        @JsonProperty("PENDENTE")
        PENDENTE("PENDENTE"),

        @XmlEnumValue("IMPEDIDO")
        @JsonProperty("IMPEDIDO")
        IMPEDIDO("IMPEDIDO");


        private final String value;

        ResultadoConsolidadoTAEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static ResultadoConsolidadoTAEnum fromValue(String v) {
            for (ResultadoConsolidadoTAEnum b : ResultadoConsolidadoTAEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to ResultadoConsolidadoTAEnum");
        }
    }

    @XmlElement(name = "resultadoConsolidadoTA")
    @ApiModelProperty(example = "DEFERIDO", value = "Resultado, dos itens, consolidado dos tratamentos administrativos.<br>Domínio:")
    /**
     * Resultado, dos itens, consolidado dos tratamentos administrativos.<br>Domínio:
     **/
    private ResultadoConsolidadoTAEnum resultadoConsolidadoTA = null;

    /**
     * Data do diagnóstico que gerou o resultado.&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ssZ&#39;
     *
     * @return dataProcessamento
     **/
    @JsonProperty("dataProcessamento")
    public OffsetDateTime getDataProcessamento() {
        return dataProcessamento;
    }

    public void setDataProcessamento(OffsetDateTime dataProcessamento) {
        this.dataProcessamento = dataProcessamento;
    }

    public ResultadoProcessamentoTACover dataProcessamento(OffsetDateTime dataProcessamento) {
        this.dataProcessamento = dataProcessamento;
        return this;
    }

    /**
     * Resultado, dos itens, consolidado dos tratamentos administrativos.&lt;br&gt;Domínio:
     *
     * @return resultadoConsolidadoTA
     **/
    @JsonProperty("resultadoConsolidadoTA")
    public String getResultadoConsolidadoTA() {
        if (resultadoConsolidadoTA == null) {
            return null;
        }
        return resultadoConsolidadoTA.value();
    }

    public void setResultadoConsolidadoTA(ResultadoConsolidadoTAEnum resultadoConsolidadoTA) {
        this.resultadoConsolidadoTA = resultadoConsolidadoTA;
    }

    public ResultadoProcessamentoTACover resultadoConsolidadoTA(ResultadoConsolidadoTAEnum resultadoConsolidadoTA) {
        this.resultadoConsolidadoTA = resultadoConsolidadoTA;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoProcessamentoTACover {\n" +
                "    dataProcessamento: " + toIndentedString(dataProcessamento) + "\n" +
                "    resultadoConsolidadoTA: " + toIndentedString(resultadoConsolidadoTA) + "\n" +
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
