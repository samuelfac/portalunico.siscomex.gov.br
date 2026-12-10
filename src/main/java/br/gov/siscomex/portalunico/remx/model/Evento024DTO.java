package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Evento024DTO", propOrder =
        {"tipoEvento", "dataHorarioEvento", "sequenciaEvento", "numeroManifesto", "remessas"
        })

@XmlRootElement(name = "Evento024DTO")
public class Evento024DTO {

    @XmlElement(name = "tipoEvento")
    @ApiModelProperty(example = "024", value = "Tipo do evento")
    /**
     * Tipo do evento
     **/
    private String tipoEvento = null;

    @XmlElement(name = "dataHorarioEvento")
    @ApiModelProperty(example = "2023-01-15T10:30:00.000", value = "Data e horário do evento. Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do evento. Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private String dataHorarioEvento = null;

    @XmlElement(name = "sequenciaEvento")
    @ApiModelProperty(example = "1", value = "Número sequencial do evento")
    /**
     * Número sequencial do evento
     **/
    private Integer sequenciaEvento = null;

    @XmlElement(name = "numeroManifesto")
    @ApiModelProperty(example = "123456789012345", value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "remessas")
    @ApiModelProperty(value = "Lista de remessas.")
    @Valid
    /**
     * Lista de remessas.
     **/
    private List<Remessa> remessas = null;

    /**
     * Tipo do evento
     *
     * @return tipoEvento
     **/
    @JsonProperty("tipoEvento")
    public String getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public Evento024DTO tipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
        return this;
    }

    /**
     * Data e horário do evento. Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHorarioEvento
     **/
    @JsonProperty("dataHorarioEvento")
    public String getDataHorarioEvento() {
        return dataHorarioEvento;
    }

    public void setDataHorarioEvento(String dataHorarioEvento) {
        this.dataHorarioEvento = dataHorarioEvento;
    }

    public Evento024DTO dataHorarioEvento(String dataHorarioEvento) {
        this.dataHorarioEvento = dataHorarioEvento;
        return this;
    }

    /**
     * Número sequencial do evento
     *
     * @return sequenciaEvento
     **/
    @JsonProperty("sequenciaEvento")
    public Integer getSequenciaEvento() {
        return sequenciaEvento;
    }

    public void setSequenciaEvento(Integer sequenciaEvento) {
        this.sequenciaEvento = sequenciaEvento;
    }

    public Evento024DTO sequenciaEvento(Integer sequenciaEvento) {
        this.sequenciaEvento = sequenciaEvento;
        return this;
    }

    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     *
     * @return numeroManifesto
     **/
    @JsonProperty("numeroManifesto")
    public String getNumeroManifesto() {
        return numeroManifesto;
    }

    public void setNumeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
    }

    public Evento024DTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
        return this;
    }

    /**
     * Lista de remessas.
     *
     * @return remessas
     **/
    @JsonProperty("remessas")
    public List<Remessa> getRemessas() {
        return remessas;
    }

    public void setRemessas(List<Remessa> remessas) {
        this.remessas = remessas;
    }

    public Evento024DTO remessas(List<Remessa> remessas) {
        this.remessas = remessas;
        return this;
    }

    public Evento024DTO addRemessasItem(Remessa remessasItem) {
        this.remessas.add(remessasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Evento024DTO {\n" +
                "    tipoEvento: " + toIndentedString(tipoEvento) + "\n" +
                "    dataHorarioEvento: " + toIndentedString(dataHorarioEvento) + "\n" +
                "    sequenciaEvento: " + toIndentedString(sequenciaEvento) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    remessas: " + toIndentedString(remessas) + "\n" +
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
