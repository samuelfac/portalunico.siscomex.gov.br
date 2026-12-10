package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoProcessamentoEventosDTO", propOrder =
        {"numeroProtocolo", "situacao", "cnpj", "dataHoraProcessamento", "eventos"
        })

@XmlRootElement(name = "ResultadoProcessamentoEventosDTO")
public class ResultadoProcessamentoEventosDTO {

    @XmlElement(name = "numeroProtocolo")
    @ApiModelProperty(value = "")
    private String numeroProtocolo = null;

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "")
    private Integer situacao = null;

    @XmlElement(name = "cnpj")
    @ApiModelProperty(value = "")
    private String cnpj = null;

    @XmlElement(name = "dataHoraProcessamento")
    @ApiModelProperty(value = "")
    private OffsetDateTime dataHoraProcessamento = null;

    @XmlElement(name = "eventos")
    @ApiModelProperty(value = "")
    @Valid
    private EventosContainer eventos = null;

    /**
     * Get numeroProtocolo
     *
     * @return numeroProtocolo
     **/
    @JsonProperty("numeroProtocolo")
    public String getNumeroProtocolo() {
        return numeroProtocolo;
    }

    public void setNumeroProtocolo(String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
    }

    public ResultadoProcessamentoEventosDTO numeroProtocolo(String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
        return this;
    }

    /**
     * Get situacao
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public Integer getSituacao() {
        return situacao;
    }

    public void setSituacao(Integer situacao) {
        this.situacao = situacao;
    }

    public ResultadoProcessamentoEventosDTO situacao(Integer situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Get cnpj
     *
     * @return cnpj
     **/
    @JsonProperty("cnpj")
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public ResultadoProcessamentoEventosDTO cnpj(String cnpj) {
        this.cnpj = cnpj;
        return this;
    }

    /**
     * Get dataHoraProcessamento
     *
     * @return dataHoraProcessamento
     **/
    @JsonProperty("dataHoraProcessamento")
    public OffsetDateTime getDataHoraProcessamento() {
        return dataHoraProcessamento;
    }

    public void setDataHoraProcessamento(OffsetDateTime dataHoraProcessamento) {
        this.dataHoraProcessamento = dataHoraProcessamento;
    }

    public ResultadoProcessamentoEventosDTO dataHoraProcessamento(OffsetDateTime dataHoraProcessamento) {
        this.dataHoraProcessamento = dataHoraProcessamento;
        return this;
    }

    /**
     * Get eventos
     *
     * @return eventos
     **/
    @JsonProperty("eventos")
    public EventosContainer getEventos() {
        return eventos;
    }

    public void setEventos(EventosContainer eventos) {
        this.eventos = eventos;
    }

    public ResultadoProcessamentoEventosDTO eventos(EventosContainer eventos) {
        this.eventos = eventos;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoProcessamentoEventosDTO {\n" +
                "    numeroProtocolo: " + toIndentedString(numeroProtocolo) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    cnpj: " + toIndentedString(cnpj) + "\n" +
                "    dataHoraProcessamento: " + toIndentedString(dataHoraProcessamento) + "\n" +
                "    eventos: " + toIndentedString(eventos) + "\n" +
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
