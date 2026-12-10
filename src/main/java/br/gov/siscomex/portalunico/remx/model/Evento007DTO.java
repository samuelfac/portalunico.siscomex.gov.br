package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Evento007DTO", propOrder =
        {"tipoEvento", "dataHorarioEvento", "sequenciaEvento", "numeroRemessa", "numeroManifesto", "numeroLote", "fiscal", "orgao", "multa"
        })

@XmlRootElement(name = "Evento007DTO")
public class Evento007DTO {

    @XmlElement(name = "tipoEvento")
    @ApiModelProperty(example = "007", value = "Tipo do evento")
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

    @XmlElement(name = "numeroRemessa")
    @ApiModelProperty(example = "123456789", value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "numeroManifesto")
    @ApiModelProperty(example = "987654321", value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "numeroLote")
    @ApiModelProperty(example = "1", value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "fiscal")
    @ApiModelProperty(example = "12345678901", value = "Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.")
    /**
     * Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.
     **/
    private String fiscal = null;

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "ANC", value = "Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.")
    /**
     * Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.
     **/
    private String orgao = null;

    @XmlElement(name = "multa")
    @ApiModelProperty(value = "")
    @Valid
    private Multa multa = null;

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

    public Evento007DTO tipoEvento(String tipoEvento) {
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

    public Evento007DTO dataHorarioEvento(String dataHorarioEvento) {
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

    public Evento007DTO sequenciaEvento(Integer sequenciaEvento) {
        this.sequenciaEvento = sequenciaEvento;
        return this;
    }

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public Evento007DTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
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

    public Evento007DTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
        return this;
    }

    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     *
     * @return numeroLote
     **/
    @JsonProperty("numeroLote")
    public String getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
    }

    public Evento007DTO numeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
        return this;
    }

    /**
     * Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.
     *
     * @return fiscal
     **/
    @JsonProperty("fiscal")
    public String getFiscal() {
        return fiscal;
    }

    public void setFiscal(String fiscal) {
        this.fiscal = fiscal;
    }

    public Evento007DTO fiscal(String fiscal) {
        this.fiscal = fiscal;
        return this;
    }

    /**
     * Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.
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

    public Evento007DTO orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Get multa
     *
     * @return multa
     **/
    @JsonProperty("multa")
    public Multa getMulta() {
        return multa;
    }

    public void setMulta(Multa multa) {
        this.multa = multa;
    }

    public Evento007DTO multa(Multa multa) {
        this.multa = multa;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Evento007DTO {\n" +
                "    tipoEvento: " + toIndentedString(tipoEvento) + "\n" +
                "    dataHorarioEvento: " + toIndentedString(dataHorarioEvento) + "\n" +
                "    sequenciaEvento: " + toIndentedString(sequenciaEvento) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    fiscal: " + toIndentedString(fiscal) + "\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    multa: " + toIndentedString(multa) + "\n" +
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
