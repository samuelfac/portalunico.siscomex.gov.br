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
@XmlType(name = "ResultadoConsultaInformacaoEntregaDTO", propOrder =
        {"dataHoraEntrega", "motivoCancelamento", "obsCancelamento", "municipioCancelamento", "ufCancelamento"
        })

@XmlRootElement(name = "ResultadoConsultaInformacaoEntregaDTO")
public class ResultadoConsultaInformacaoEntregaDTO {

    @XmlElement(name = "dataHoraEntrega")
    @ApiModelProperty(value = "Data e hora da entrega")
    /**
     * Data e hora da entrega
     **/
    private OffsetDateTime dataHoraEntrega = null;

    @XmlElement(name = "motivoCancelamento")
    @ApiModelProperty(value = "Motivo do cancelamento")
    /**
     * Motivo do cancelamento
     **/
    private String motivoCancelamento = null;

    @XmlElement(name = "obsCancelamento")
    @ApiModelProperty(value = "Observação do cancelamento")
    /**
     * Observação do cancelamento
     **/
    private String obsCancelamento = null;

    @XmlElement(name = "municipioCancelamento")
    @ApiModelProperty(value = "Código do município do local onde ficou caracterizado o extravio da remessa")
    /**
     * Código do município do local onde ficou caracterizado o extravio da remessa
     **/
    private Integer municipioCancelamento = null;

    @XmlElement(name = "ufCancelamento")
    @ApiModelProperty(value = "Código da UF do local onde ficou caracterizado o extravio da remessa")
    /**
     * Código da UF do local onde ficou caracterizado o extravio da remessa
     **/
    private String ufCancelamento = null;

    /**
     * Data e hora da entrega
     *
     * @return dataHoraEntrega
     **/
    @JsonProperty("dataHoraEntrega")
    public OffsetDateTime getDataHoraEntrega() {
        return dataHoraEntrega;
    }

    public void setDataHoraEntrega(OffsetDateTime dataHoraEntrega) {
        this.dataHoraEntrega = dataHoraEntrega;
    }

    public ResultadoConsultaInformacaoEntregaDTO dataHoraEntrega(OffsetDateTime dataHoraEntrega) {
        this.dataHoraEntrega = dataHoraEntrega;
        return this;
    }

    /**
     * Motivo do cancelamento
     *
     * @return motivoCancelamento
     **/
    @JsonProperty("motivoCancelamento")
    public String getMotivoCancelamento() {
        return motivoCancelamento;
    }

    public void setMotivoCancelamento(String motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
    }

    public ResultadoConsultaInformacaoEntregaDTO motivoCancelamento(String motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
        return this;
    }

    /**
     * Observação do cancelamento
     *
     * @return obsCancelamento
     **/
    @JsonProperty("obsCancelamento")
    public String getObsCancelamento() {
        return obsCancelamento;
    }

    public void setObsCancelamento(String obsCancelamento) {
        this.obsCancelamento = obsCancelamento;
    }

    public ResultadoConsultaInformacaoEntregaDTO obsCancelamento(String obsCancelamento) {
        this.obsCancelamento = obsCancelamento;
        return this;
    }

    /**
     * Código do município do local onde ficou caracterizado o extravio da remessa
     *
     * @return municipioCancelamento
     **/
    @JsonProperty("municipioCancelamento")
    public Integer getMunicipioCancelamento() {
        return municipioCancelamento;
    }

    public void setMunicipioCancelamento(Integer municipioCancelamento) {
        this.municipioCancelamento = municipioCancelamento;
    }

    public ResultadoConsultaInformacaoEntregaDTO municipioCancelamento(Integer municipioCancelamento) {
        this.municipioCancelamento = municipioCancelamento;
        return this;
    }

    /**
     * Código da UF do local onde ficou caracterizado o extravio da remessa
     *
     * @return ufCancelamento
     **/
    @JsonProperty("ufCancelamento")
    public String getUfCancelamento() {
        return ufCancelamento;
    }

    public void setUfCancelamento(String ufCancelamento) {
        this.ufCancelamento = ufCancelamento;
    }

    public ResultadoConsultaInformacaoEntregaDTO ufCancelamento(String ufCancelamento) {
        this.ufCancelamento = ufCancelamento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaInformacaoEntregaDTO {\n" +
                "    dataHoraEntrega: " + toIndentedString(dataHoraEntrega) + "\n" +
                "    motivoCancelamento: " + toIndentedString(motivoCancelamento) + "\n" +
                "    obsCancelamento: " + toIndentedString(obsCancelamento) + "\n" +
                "    municipioCancelamento: " + toIndentedString(municipioCancelamento) + "\n" +
                "    ufCancelamento: " + toIndentedString(ufCancelamento) + "\n" +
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
