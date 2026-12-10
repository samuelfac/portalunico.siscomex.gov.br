package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Ocorrencia", propOrder =
        {"idOcorrencia", "acao", "codigoOcorrencia", "dataHorarioOcorrencia", "observacaoOcorrencia", "indicadorDeResolucao", "fiscal"
        })

@XmlRootElement(name = "Ocorrencia")
public class Ocorrencia {

    @XmlElement(name = "idOcorrencia")
    @ApiModelProperty(value = "Identificador da ocorrência. Utilizado para identificar qual ocorrência está sendo alterada ou resolvida. Máximo de 10 caracteres numéricos.")
    /**
     * Identificador da ocorrência. Utilizado para identificar qual ocorrência está sendo alterada ou resolvida. Máximo de 10 caracteres numéricos.
     **/
    private Long idOcorrencia = null;

    @XmlElement(name = "acao")
    @ApiModelProperty(value = "Ação a ser realizada na ocorrência")
    /**
     * Ação a ser realizada na ocorrência
     **/
    private String acao = null;

    @XmlElement(name = "codigoOcorrencia")
    @ApiModelProperty(value = "Código da ocorrência. O código da ocorrência é composto por 3 caracteres numéricos.")
    /**
     * Código da ocorrência. O código da ocorrência é composto por 3 caracteres numéricos.
     **/
    private String codigoOcorrencia = null;

    @XmlElement(name = "dataHorarioOcorrencia")
    @ApiModelProperty(example = "2020-04-01T10:50:30.150-0300", value = "Contém a data e horário em que a ocorrência foi incluída no sistema. Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Contém a data e horário em que a ocorrência foi incluída no sistema. Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private String dataHorarioOcorrencia = null;

    @XmlElement(name = "observacaoOcorrencia")
    @ApiModelProperty(value = "Observação relacionada à ocorrência. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Observação relacionada à ocorrência. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String observacaoOcorrencia = null;

    @XmlElement(name = "indicadorDeResolucao")
    @ApiModelProperty(value = "Indicador de resolução da ocorrência.<br/>Valores pré-definidos:<br/>0 - Ocorrência não resolvida<br/>1 - Ocorrência resolvida<br/>2 - Interrompida RFB")
    /**
     * Indicador de resolução da ocorrência.<br/>Valores pré-definidos:<br/>0 - Ocorrência não resolvida<br/>1 - Ocorrência resolvida<br/>2 - Interrompida RFB
     **/
    private String indicadorDeResolucao = null;

    @XmlElement(name = "fiscal")
    @ApiModelProperty(value = "Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.")
    /**
     * Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.
     **/
    private String fiscal = null;

    /**
     * Identificador da ocorrência. Utilizado para identificar qual ocorrência está sendo alterada ou resolvida. Máximo de 10 caracteres numéricos.
     *
     * @return idOcorrencia
     **/
    @JsonProperty("idOcorrencia")
    public Long getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
    }

    public Ocorrencia idOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
        return this;
    }

    /**
     * Ação a ser realizada na ocorrência
     *
     * @return acao
     **/
    @JsonProperty("acao")
    public String getAcao() {
        return acao;
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }

    public Ocorrencia acao(String acao) {
        this.acao = acao;
        return this;
    }

    /**
     * Código da ocorrência. O código da ocorrência é composto por 3 caracteres numéricos.
     *
     * @return codigoOcorrencia
     **/
    @JsonProperty("codigoOcorrencia")
    public String getCodigoOcorrencia() {
        return codigoOcorrencia;
    }

    public void setCodigoOcorrencia(String codigoOcorrencia) {
        this.codigoOcorrencia = codigoOcorrencia;
    }

    public Ocorrencia codigoOcorrencia(String codigoOcorrencia) {
        this.codigoOcorrencia = codigoOcorrencia;
        return this;
    }

    /**
     * Contém a data e horário em que a ocorrência foi incluída no sistema. Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHorarioOcorrencia
     **/
    @JsonProperty("dataHorarioOcorrencia")
    public String getDataHorarioOcorrencia() {
        return dataHorarioOcorrencia;
    }

    public void setDataHorarioOcorrencia(String dataHorarioOcorrencia) {
        this.dataHorarioOcorrencia = dataHorarioOcorrencia;
    }

    public Ocorrencia dataHorarioOcorrencia(String dataHorarioOcorrencia) {
        this.dataHorarioOcorrencia = dataHorarioOcorrencia;
        return this;
    }

    /**
     * Observação relacionada à ocorrência. Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return observacaoOcorrencia
     **/
    @JsonProperty("observacaoOcorrencia")
    public String getObservacaoOcorrencia() {
        return observacaoOcorrencia;
    }

    public void setObservacaoOcorrencia(String observacaoOcorrencia) {
        this.observacaoOcorrencia = observacaoOcorrencia;
    }

    public Ocorrencia observacaoOcorrencia(String observacaoOcorrencia) {
        this.observacaoOcorrencia = observacaoOcorrencia;
        return this;
    }

    /**
     * Indicador de resolução da ocorrência.&lt;br/&gt;Valores pré-definidos:&lt;br/&gt;0 - Ocorrência não resolvida&lt;br/&gt;1 - Ocorrência resolvida&lt;br/&gt;2 - Interrompida RFB
     *
     * @return indicadorDeResolucao
     **/
    @JsonProperty("indicadorDeResolucao")
    public String getIndicadorDeResolucao() {
        return indicadorDeResolucao;
    }

    public void setIndicadorDeResolucao(String indicadorDeResolucao) {
        this.indicadorDeResolucao = indicadorDeResolucao;
    }

    public Ocorrencia indicadorDeResolucao(String indicadorDeResolucao) {
        this.indicadorDeResolucao = indicadorDeResolucao;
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

    public Ocorrencia fiscal(String fiscal) {
        this.fiscal = fiscal;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Ocorrencia {\n" +
                "    idOcorrencia: " + toIndentedString(idOcorrencia) + "\n" +
                "    acao: " + toIndentedString(acao) + "\n" +
                "    codigoOcorrencia: " + toIndentedString(codigoOcorrencia) + "\n" +
                "    dataHorarioOcorrencia: " + toIndentedString(dataHorarioOcorrencia) + "\n" +
                "    observacaoOcorrencia: " + toIndentedString(observacaoOcorrencia) + "\n" +
                "    indicadorDeResolucao: " + toIndentedString(indicadorDeResolucao) + "\n" +
                "    fiscal: " + toIndentedString(fiscal) + "\n" +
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
