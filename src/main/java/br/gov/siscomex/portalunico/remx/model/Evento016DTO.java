package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Evento016DTO", propOrder =
        {"tipoEvento", "dataHorarioEvento", "sequenciaEvento", "numeroRemessa", "numeroManifesto", "numeroLote", "fiscal", "orgao", "codigoSituacaoRemessa", "codigoDivergencia", "justificativaBaixaDivergencia"
        })

@XmlRootElement(name = "Evento016DTO")
public class Evento016DTO {

    @XmlElement(name = "tipoEvento")
    @ApiModelProperty(example = "016", value = "Tipo do evento")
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
    @ApiModelProperty(example = "123456789012345678", value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "numeroManifesto")
    @ApiModelProperty(example = "123456789012345", value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "numeroLote")
    @ApiModelProperty(example = "1234567890123456", value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "fiscal")
    @ApiModelProperty(example = "João da Silva", value = "Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.")
    /**
     * Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.
     **/
    private String fiscal = null;

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "RFB", value = "Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.")
    /**
     * Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.
     **/
    private String orgao = null;

    @XmlElement(name = "codigoSituacaoRemessa")
    @ApiModelProperty(example = "18", value = "Código da situação da remessa. O código da situação é composto por 2 dígitos.")
    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     **/
    private String codigoSituacaoRemessa = null;

    @XmlElement(name = "codigoDivergencia")
    @ApiModelProperty(example = "01", value = "Código da divergência. O código da divergência é composto por até 2 dígitos.")
    /**
     * Código da divergência. O código da divergência é composto por até 2 dígitos.
     **/
    private String codigoDivergencia = null;

    @XmlElement(name = "justificativaBaixaDivergencia")
    @ApiModelProperty(example = "Divergência resolvida após verificação", value = "Justificativa da divergência. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Justificativa da divergência. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String justificativaBaixaDivergencia = null;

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

    public Evento016DTO tipoEvento(String tipoEvento) {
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

    public Evento016DTO dataHorarioEvento(String dataHorarioEvento) {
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

    public Evento016DTO sequenciaEvento(Integer sequenciaEvento) {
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

    public Evento016DTO numeroRemessa(String numeroRemessa) {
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

    public Evento016DTO numeroManifesto(String numeroManifesto) {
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

    public Evento016DTO numeroLote(String numeroLote) {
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

    public Evento016DTO fiscal(String fiscal) {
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

    public Evento016DTO orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     *
     * @return codigoSituacaoRemessa
     **/
    @JsonProperty("codigoSituacaoRemessa")
    public String getCodigoSituacaoRemessa() {
        return codigoSituacaoRemessa;
    }

    public void setCodigoSituacaoRemessa(String codigoSituacaoRemessa) {
        this.codigoSituacaoRemessa = codigoSituacaoRemessa;
    }

    public Evento016DTO codigoSituacaoRemessa(String codigoSituacaoRemessa) {
        this.codigoSituacaoRemessa = codigoSituacaoRemessa;
        return this;
    }

    /**
     * Código da divergência. O código da divergência é composto por até 2 dígitos.
     *
     * @return codigoDivergencia
     **/
    @JsonProperty("codigoDivergencia")
    public String getCodigoDivergencia() {
        return codigoDivergencia;
    }

    public void setCodigoDivergencia(String codigoDivergencia) {
        this.codigoDivergencia = codigoDivergencia;
    }

    public Evento016DTO codigoDivergencia(String codigoDivergencia) {
        this.codigoDivergencia = codigoDivergencia;
        return this;
    }

    /**
     * Justificativa da divergência. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return justificativaBaixaDivergencia
     **/
    @JsonProperty("justificativaBaixaDivergencia")
    public String getJustificativaBaixaDivergencia() {
        return justificativaBaixaDivergencia;
    }

    public void setJustificativaBaixaDivergencia(String justificativaBaixaDivergencia) {
        this.justificativaBaixaDivergencia = justificativaBaixaDivergencia;
    }

    public Evento016DTO justificativaBaixaDivergencia(String justificativaBaixaDivergencia) {
        this.justificativaBaixaDivergencia = justificativaBaixaDivergencia;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Evento016DTO {\n" +
                "    tipoEvento: " + toIndentedString(tipoEvento) + "\n" +
                "    dataHorarioEvento: " + toIndentedString(dataHorarioEvento) + "\n" +
                "    sequenciaEvento: " + toIndentedString(sequenciaEvento) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    fiscal: " + toIndentedString(fiscal) + "\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    codigoSituacaoRemessa: " + toIndentedString(codigoSituacaoRemessa) + "\n" +
                "    codigoDivergencia: " + toIndentedString(codigoDivergencia) + "\n" +
                "    justificativaBaixaDivergencia: " + toIndentedString(justificativaBaixaDivergencia) + "\n" +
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
