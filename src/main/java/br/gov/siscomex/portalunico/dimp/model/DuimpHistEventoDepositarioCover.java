package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DuimpHistEventoDepositarioCover", propOrder =
        {"numeroDuimp", "versaoDuimp", "evento", "dataHora"
        })

@XmlRootElement(name = "DuimpHistEventoDepositarioCover")
/**
 * Dados de um evento no histórico de operações da Duimp
 **/
@ApiModel(description = "Dados de um evento no histórico de operações da Duimp")
public class DuimpHistEventoDepositarioCover {

    @XmlElement(name = "numeroDuimp")
    @ApiModelProperty(example = "19BR00000004677", value = "Número da Duimp")
    /**
     * Número da Duimp
     **/
    private String numeroDuimp = null;

    @XmlElement(name = "versaoDuimp")
    @ApiModelProperty(example = "0001", value = "Versão da Duimp em que ocorreu o evento")
    /**
     * Versão da Duimp em que ocorreu o evento
     **/
    private String versaoDuimp = null;

    @XmlElement(name = "evento")
    @ApiModelProperty(value = "")
    @Valid
    private TipoEventoDepositarioCover evento = null;

    @XmlElement(name = "dataHora")
    @ApiModelProperty(value = "Data e hora em que o evento ocorreu.")
    /**
     * Data e hora em que o evento ocorreu.
     **/
    private OffsetDateTime dataHora = null;

    /**
     * Número da Duimp
     *
     * @return numeroDuimp
     **/
    @JsonProperty("numeroDuimp")
    public String getNumeroDuimp() {
        return numeroDuimp;
    }

    public void setNumeroDuimp(String numeroDuimp) {
        this.numeroDuimp = numeroDuimp;
    }

    public DuimpHistEventoDepositarioCover numeroDuimp(String numeroDuimp) {
        this.numeroDuimp = numeroDuimp;
        return this;
    }

    /**
     * Versão da Duimp em que ocorreu o evento
     *
     * @return versaoDuimp
     **/
    @JsonProperty("versaoDuimp")
    public String getVersaoDuimp() {
        return versaoDuimp;
    }

    public void setVersaoDuimp(String versaoDuimp) {
        this.versaoDuimp = versaoDuimp;
    }

    public DuimpHistEventoDepositarioCover versaoDuimp(String versaoDuimp) {
        this.versaoDuimp = versaoDuimp;
        return this;
    }

    /**
     * Get evento
     *
     * @return evento
     **/
    @JsonProperty("evento")
    public TipoEventoDepositarioCover getEvento() {
        return evento;
    }

    public void setEvento(TipoEventoDepositarioCover evento) {
        this.evento = evento;
    }

    public DuimpHistEventoDepositarioCover evento(TipoEventoDepositarioCover evento) {
        this.evento = evento;
        return this;
    }

    /**
     * Data e hora em que o evento ocorreu.
     *
     * @return dataHora
     **/
    @JsonProperty("dataHora")
    public OffsetDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(OffsetDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public DuimpHistEventoDepositarioCover dataHora(OffsetDateTime dataHora) {
        this.dataHora = dataHora;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DuimpHistEventoDepositarioCover {\n" +
                "    numeroDuimp: " + toIndentedString(numeroDuimp) + "\n" +
                "    versaoDuimp: " + toIndentedString(versaoDuimp) + "\n" +
                "    evento: " + toIndentedString(evento) + "\n" +
                "    dataHora: " + toIndentedString(dataHora) + "\n" +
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
