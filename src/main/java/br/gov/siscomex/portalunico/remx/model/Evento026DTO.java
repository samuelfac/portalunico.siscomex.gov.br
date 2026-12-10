package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Evento026DTO", propOrder =
        {"tipoEvento", "dataHorarioEvento", "sequenciaEvento", "numeroRemessa", "numeroManifesto", "codigoBarrasDarf", "dataArrecadacao", "valorArrecadacao", "codigoSituacaoRemessa", "motivoRejeicaoDARF"
        })

@XmlRootElement(name = "Evento026DTO")
public class Evento026DTO {

    @XmlElement(name = "tipoEvento")
    @ApiModelProperty(example = "026", value = "Tipo do evento")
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

    @XmlElement(name = "codigoBarrasDarf")
    @ApiModelProperty(example = "12345678901234567890123456789012345678901234", value = "O número do código de barras completo é composto por 44 caracteres numéricos, ou seja, sem os DV dos quatro campos da barra.")
    /**
     * O número do código de barras completo é composto por 44 caracteres numéricos, ou seja, sem os DV dos quatro campos da barra.
     **/
    private String codigoBarrasDarf = null;

    @XmlElement(name = "dataArrecadacao")
    @ApiModelProperty(example = "2023-01-15T10:30:00.000", value = "Data da arrecadação do DARF.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data da arrecadação do DARF.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private String dataArrecadacao = null;

    @XmlElement(name = "valorArrecadacao")
    @ApiModelProperty(example = "1500.0", value = "Valor arrecadado do DARF. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor arrecadado do DARF. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorArrecadacao = null;

    @XmlElement(name = "codigoSituacaoRemessa")
    @ApiModelProperty(example = "18", value = "Código da situação da remessa. O código da situação é composto por 2 dígitos.")
    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     **/
    private String codigoSituacaoRemessa = null;

    @XmlElement(name = "motivoRejeicaoDARF")
    @ApiModelProperty(example = "DARF com valor divergente", value = "Motivo da rejeição do DARF. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Motivo da rejeição do DARF. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String motivoRejeicaoDARF = null;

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

    public Evento026DTO tipoEvento(String tipoEvento) {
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

    public Evento026DTO dataHorarioEvento(String dataHorarioEvento) {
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

    public Evento026DTO sequenciaEvento(Integer sequenciaEvento) {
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

    public Evento026DTO numeroRemessa(String numeroRemessa) {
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

    public Evento026DTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
        return this;
    }

    /**
     * O número do código de barras completo é composto por 44 caracteres numéricos, ou seja, sem os DV dos quatro campos da barra.
     *
     * @return codigoBarrasDarf
     **/
    @JsonProperty("codigoBarrasDarf")
    public String getCodigoBarrasDarf() {
        return codigoBarrasDarf;
    }

    public void setCodigoBarrasDarf(String codigoBarrasDarf) {
        this.codigoBarrasDarf = codigoBarrasDarf;
    }

    public Evento026DTO codigoBarrasDarf(String codigoBarrasDarf) {
        this.codigoBarrasDarf = codigoBarrasDarf;
        return this;
    }

    /**
     * Data da arrecadação do DARF.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataArrecadacao
     **/
    @JsonProperty("dataArrecadacao")
    public String getDataArrecadacao() {
        return dataArrecadacao;
    }

    public void setDataArrecadacao(String dataArrecadacao) {
        this.dataArrecadacao = dataArrecadacao;
    }

    public Evento026DTO dataArrecadacao(String dataArrecadacao) {
        this.dataArrecadacao = dataArrecadacao;
        return this;
    }

    /**
     * Valor arrecadado do DARF. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorArrecadacao
     **/
    @JsonProperty("valorArrecadacao")
    public BigDecimal getValorArrecadacao() {
        return valorArrecadacao;
    }

    public void setValorArrecadacao(BigDecimal valorArrecadacao) {
        this.valorArrecadacao = valorArrecadacao;
    }

    public Evento026DTO valorArrecadacao(BigDecimal valorArrecadacao) {
        this.valorArrecadacao = valorArrecadacao;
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

    public Evento026DTO codigoSituacaoRemessa(String codigoSituacaoRemessa) {
        this.codigoSituacaoRemessa = codigoSituacaoRemessa;
        return this;
    }

    /**
     * Motivo da rejeição do DARF. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return motivoRejeicaoDARF
     **/
    @JsonProperty("motivoRejeicaoDARF")
    public String getMotivoRejeicaoDARF() {
        return motivoRejeicaoDARF;
    }

    public void setMotivoRejeicaoDARF(String motivoRejeicaoDARF) {
        this.motivoRejeicaoDARF = motivoRejeicaoDARF;
    }

    public Evento026DTO motivoRejeicaoDARF(String motivoRejeicaoDARF) {
        this.motivoRejeicaoDARF = motivoRejeicaoDARF;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Evento026DTO {\n" +
                "    tipoEvento: " + toIndentedString(tipoEvento) + "\n" +
                "    dataHorarioEvento: " + toIndentedString(dataHorarioEvento) + "\n" +
                "    sequenciaEvento: " + toIndentedString(sequenciaEvento) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    codigoBarrasDarf: " + toIndentedString(codigoBarrasDarf) + "\n" +
                "    dataArrecadacao: " + toIndentedString(dataArrecadacao) + "\n" +
                "    valorArrecadacao: " + toIndentedString(valorArrecadacao) + "\n" +
                "    codigoSituacaoRemessa: " + toIndentedString(codigoSituacaoRemessa) + "\n" +
                "    motivoRejeicaoDARF: " + toIndentedString(motivoRejeicaoDARF) + "\n" +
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
