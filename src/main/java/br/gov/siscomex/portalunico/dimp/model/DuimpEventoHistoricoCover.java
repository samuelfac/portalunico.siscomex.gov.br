package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DuimpEventoHistoricoCover", propOrder =
        {"numeroDuimp", "versaoDuimp", "evento", "dataEvento", "orgao", "responsavel", "informacoesAdicionais"
        })

@XmlRootElement(name = "DuimpEventoHistoricoCover")
/**
 * Eventos de histórico da Duimp.
 **/
@ApiModel(description = "Eventos de histórico da Duimp.")
public class DuimpEventoHistoricoCover {

    @XmlElement(name = "numeroDuimp")
    @ApiModelProperty(example = "26BR0000000001", value = "")
    private String numeroDuimp = null;

    @XmlElement(name = "versaoDuimp")
    @ApiModelProperty(example = "1", value = "")
    private Integer versaoDuimp = null;

    @XmlElement(name = "evento")
    @ApiModelProperty(example = "Declaração registrada", value = "")
    private String evento = null;

    @XmlElement(name = "dataEvento")
    @ApiModelProperty(example = "2024-05-10T14:30Z", value = "")
    private OffsetDateTime dataEvento = null;

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "RFB", value = "")
    private String orgao = null;

    @XmlElement(name = "responsavel")
    @ApiModelProperty(example = "Automático", value = "")
    private String responsavel = null;

    @XmlElement(name = "informacoesAdicionais")
    @ApiModelProperty(example = "Informações adicionais do evento", value = "")
    private String informacoesAdicionais = null;

    /**
     * Get numeroDuimp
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

    public DuimpEventoHistoricoCover numeroDuimp(String numeroDuimp) {
        this.numeroDuimp = numeroDuimp;
        return this;
    }

    /**
     * Get versaoDuimp
     *
     * @return versaoDuimp
     **/
    @JsonProperty("versaoDuimp")
    public Integer getVersaoDuimp() {
        return versaoDuimp;
    }

    public void setVersaoDuimp(Integer versaoDuimp) {
        this.versaoDuimp = versaoDuimp;
    }

    public DuimpEventoHistoricoCover versaoDuimp(Integer versaoDuimp) {
        this.versaoDuimp = versaoDuimp;
        return this;
    }

    /**
     * Get evento
     *
     * @return evento
     **/
    @JsonProperty("evento")
    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public DuimpEventoHistoricoCover evento(String evento) {
        this.evento = evento;
        return this;
    }

    /**
     * Get dataEvento
     *
     * @return dataEvento
     **/
    @JsonProperty("dataEvento")
    public OffsetDateTime getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(OffsetDateTime dataEvento) {
        this.dataEvento = dataEvento;
    }

    public DuimpEventoHistoricoCover dataEvento(OffsetDateTime dataEvento) {
        this.dataEvento = dataEvento;
        return this;
    }

    /**
     * Get orgao
     *
     * @return orgao
     **/
    @JsonProperty("orgao")
    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public DuimpEventoHistoricoCover orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Get responsavel
     *
     * @return responsavel
     **/
    @JsonProperty("responsavel")
    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public DuimpEventoHistoricoCover responsavel(String responsavel) {
        this.responsavel = responsavel;
        return this;
    }

    /**
     * Get informacoesAdicionais
     *
     * @return informacoesAdicionais
     **/
    @JsonProperty("informacoesAdicionais")
    public String getInformacoesAdicionais() {
        return informacoesAdicionais;
    }

    public void setInformacoesAdicionais(String informacoesAdicionais) {
        this.informacoesAdicionais = informacoesAdicionais;
    }

    public DuimpEventoHistoricoCover informacoesAdicionais(String informacoesAdicionais) {
        this.informacoesAdicionais = informacoesAdicionais;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DuimpEventoHistoricoCover {\n" +
                "    numeroDuimp: " + toIndentedString(numeroDuimp) + "\n" +
                "    versaoDuimp: " + toIndentedString(versaoDuimp) + "\n" +
                "    evento: " + toIndentedString(evento) + "\n" +
                "    dataEvento: " + toIndentedString(dataEvento) + "\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    responsavel: " + toIndentedString(responsavel) + "\n" +
                "    informacoesAdicionais: " + toIndentedString(informacoesAdicionais) + "\n" +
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
