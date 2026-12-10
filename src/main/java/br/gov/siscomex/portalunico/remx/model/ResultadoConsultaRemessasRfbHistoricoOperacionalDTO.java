package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoConsultaRemessasRfbHistoricoOperacionalDTO", propOrder =
        {"operacao", "dataHistoricoOperacional"
        })

@XmlRootElement(name = "ResultadoConsultaRemessasRfbHistoricoOperacionalDTO")
public class ResultadoConsultaRemessasRfbHistoricoOperacionalDTO {

    @XmlElement(name = "operacao")
    @ApiModelProperty(value = "Descrição da operação executada para o histórico operacional")
    /**
     * Descrição da operação executada para o histórico operacional
     **/
    private String operacao = null;

    @XmlElement(name = "dataHistoricoOperacional")
    @ApiModelProperty(value = "Data e hora da operação no histórico operacional.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e hora da operação no histórico operacional.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHistoricoOperacional = null;

    /**
     * Descrição da operação executada para o histórico operacional
     *
     * @return operacao
     **/
    @JsonProperty("operacao")
    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    public ResultadoConsultaRemessasRfbHistoricoOperacionalDTO operacao(String operacao) {
        this.operacao = operacao;
        return this;
    }

    /**
     * Data e hora da operação no histórico operacional.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHistoricoOperacional
     **/
    @JsonProperty("dataHistoricoOperacional")
    public OffsetDateTime getDataHistoricoOperacional() {
        return dataHistoricoOperacional;
    }

    public void setDataHistoricoOperacional(OffsetDateTime dataHistoricoOperacional) {
        this.dataHistoricoOperacional = dataHistoricoOperacional;
    }

    public ResultadoConsultaRemessasRfbHistoricoOperacionalDTO dataHistoricoOperacional(OffsetDateTime dataHistoricoOperacional) {
        this.dataHistoricoOperacional = dataHistoricoOperacional;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaRemessasRfbHistoricoOperacionalDTO {\n" +
                "    operacao: " + toIndentedString(operacao) + "\n" +
                "    dataHistoricoOperacional: " + toIndentedString(dataHistoricoOperacional) + "\n" +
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
