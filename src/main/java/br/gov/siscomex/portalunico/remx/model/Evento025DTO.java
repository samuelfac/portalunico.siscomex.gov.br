package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Evento025DTO", propOrder =
        {"tipoEvento", "dataHorarioEvento", "sequenciaEvento", "numeroManifesto", "numeroRemessa", "numeroDIR", "numeroDossie", "documentoAnexado", "dataUltimaAnexacao"
        })

@XmlRootElement(name = "Evento025DTO")
public class Evento025DTO {

    @XmlElement(name = "tipoEvento")
    @ApiModelProperty(example = "025", value = "Tipo do evento")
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

    @XmlElement(name = "numeroRemessa")
    @ApiModelProperty(example = "123456789012345678", value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "numeroDIR")
    @ApiModelProperty(example = "123456789012", value = "Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.")
    /**
     * Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.
     **/
    private String numeroDIR = null;

    @XmlElement(name = "numeroDossie")
    @ApiModelProperty(example = "123456", value = "Número do dossiê digital associado à remessa.")
    /**
     * Número do dossiê digital associado à remessa.
     **/
    private String numeroDossie = null;

    @XmlElement(name = "documentoAnexado")
    @ApiModelProperty(example = "S", value = "Indica se a remessa tem documento anexado ou não.")
    /**
     * Indica se a remessa tem documento anexado ou não.
     **/
    private String documentoAnexado = null;

    @XmlElement(name = "dataUltimaAnexacao")
    @ApiModelProperty(example = "2023-01-15T10:30:00.000", value = "Data da última atualização do Dossiê.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data da última atualização do Dossiê.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private String dataUltimaAnexacao = null;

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

    public Evento025DTO tipoEvento(String tipoEvento) {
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

    public Evento025DTO dataHorarioEvento(String dataHorarioEvento) {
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

    public Evento025DTO sequenciaEvento(Integer sequenciaEvento) {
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

    public Evento025DTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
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

    public Evento025DTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.
     *
     * @return numeroDIR
     **/
    @JsonProperty("numeroDIR")
    public String getNumeroDIR() {
        return numeroDIR;
    }

    public void setNumeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
    }

    public Evento025DTO numeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
        return this;
    }

    /**
     * Número do dossiê digital associado à remessa.
     *
     * @return numeroDossie
     **/
    @JsonProperty("numeroDossie")
    public String getNumeroDossie() {
        return numeroDossie;
    }

    public void setNumeroDossie(String numeroDossie) {
        this.numeroDossie = numeroDossie;
    }

    public Evento025DTO numeroDossie(String numeroDossie) {
        this.numeroDossie = numeroDossie;
        return this;
    }

    /**
     * Indica se a remessa tem documento anexado ou não.
     *
     * @return documentoAnexado
     **/
    @JsonProperty("documentoAnexado")
    public String getDocumentoAnexado() {
        return documentoAnexado;
    }

    public void setDocumentoAnexado(String documentoAnexado) {
        this.documentoAnexado = documentoAnexado;
    }

    public Evento025DTO documentoAnexado(String documentoAnexado) {
        this.documentoAnexado = documentoAnexado;
        return this;
    }

    /**
     * Data da última atualização do Dossiê.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataUltimaAnexacao
     **/
    @JsonProperty("dataUltimaAnexacao")
    public String getDataUltimaAnexacao() {
        return dataUltimaAnexacao;
    }

    public void setDataUltimaAnexacao(String dataUltimaAnexacao) {
        this.dataUltimaAnexacao = dataUltimaAnexacao;
    }

    public Evento025DTO dataUltimaAnexacao(String dataUltimaAnexacao) {
        this.dataUltimaAnexacao = dataUltimaAnexacao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Evento025DTO {\n" +
                "    tipoEvento: " + toIndentedString(tipoEvento) + "\n" +
                "    dataHorarioEvento: " + toIndentedString(dataHorarioEvento) + "\n" +
                "    sequenciaEvento: " + toIndentedString(sequenciaEvento) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroDIR: " + toIndentedString(numeroDIR) + "\n" +
                "    numeroDossie: " + toIndentedString(numeroDossie) + "\n" +
                "    documentoAnexado: " + toIndentedString(documentoAnexado) + "\n" +
                "    dataUltimaAnexacao: " + toIndentedString(dataUltimaAnexacao) + "\n" +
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
