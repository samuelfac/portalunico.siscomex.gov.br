package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RetornoProcessamentoSelecaoRemessaRfbDTO", propOrder =
        {"numeroProtocolo", "situacao", "dataHorarioEnvio", "dataHoraProcessamento", "numeroLote", "situacaoLote", "numeroManifesto", "remessas", "erros"
        })

@XmlRootElement(name = "RetornoProcessamentoSelecaoRemessaRfbDTO")
public class RetornoProcessamentoSelecaoRemessaRfbDTO {

    @XmlElement(name = "numeroProtocolo", required = true)
    @ApiModelProperty(required = true, value = "Número do protocolo composto por 36 caracteres alfanuméricos. Este campo é criado pelo sistema e deve ser usado para consulta do resultado.")
    /**
     * Número do protocolo composto por 36 caracteres alfanuméricos. Este campo é criado pelo sistema e deve ser usado para consulta do resultado.
     **/
    private String numeroProtocolo = null;

    @XmlElement(name = "situacao", required = true)
    @ApiModelProperty(required = true, value = "Situacao do processamento. Valores pré-definidos:<br/>0 - Aguardando processamento;<br/>1 - Processamento concluído.")
    /**
     * Situacao do processamento. Valores pré-definidos:<br/>0 - Aguardando processamento;<br/>1 - Processamento concluído.
     **/
    private Integer situacao = null;

    @XmlElement(name = "dataHorarioEnvio")
    @ApiModelProperty(value = "Data e horário do envio do Json de consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do envio do Json de consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHorarioEnvio = null;

    @XmlElement(name = "dataHoraProcessamento")
    @ApiModelProperty(value = "Data e horário do processamento da consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do processamento da consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHoraProcessamento = null;

    @XmlElement(name = "numeroLote", required = true)
    @ApiModelProperty(required = true, value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "situacaoLote", required = true)
    @ApiModelProperty(required = true, value = "Situação do lote. Máximo de 2 caracteres numéricos. Domínio: ")
    /**
     * Situação do lote. Máximo de 2 caracteres numéricos. Domínio:
     **/
    private String situacaoLote = null;

    @XmlElement(name = "numeroManifesto", required = true)
    @ApiModelProperty(required = true, value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "remessas", required = true)
    @ApiModelProperty(required = true, value = "Lista de remessas.")
    @Valid
    /**
     * Lista de remessas.
     **/
    private List<RetornoProcessamentoSelecaoRemessaRemessasDTO> remessas = new ArrayList<>();

    @XmlElement(name = "erros")
    @ApiModelProperty(value = "Lista de erros.")
    @Valid
    /**
     * Lista de erros.
     **/
    private List<ResultadoErroDTO> erros = null;

    /**
     * Número do protocolo composto por 36 caracteres alfanuméricos. Este campo é criado pelo sistema e deve ser usado para consulta do resultado.
     *
     * @return numeroProtocolo
     **/
    @JsonProperty("numeroProtocolo")
    @NotNull
    public String getNumeroProtocolo() {
        return numeroProtocolo;
    }

    public void setNumeroProtocolo(String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO numeroProtocolo(String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
        return this;
    }

    /**
     * Situacao do processamento. Valores pré-definidos:&lt;br/&gt;0 - Aguardando processamento;&lt;br/&gt;1 - Processamento concluído.
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    @NotNull
    public Integer getSituacao() {
        return situacao;
    }

    public void setSituacao(Integer situacao) {
        this.situacao = situacao;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO situacao(Integer situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Data e horário do envio do Json de consulta.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHorarioEnvio
     **/
    @JsonProperty("dataHorarioEnvio")
    public OffsetDateTime getDataHorarioEnvio() {
        return dataHorarioEnvio;
    }

    public void setDataHorarioEnvio(OffsetDateTime dataHorarioEnvio) {
        this.dataHorarioEnvio = dataHorarioEnvio;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO dataHorarioEnvio(OffsetDateTime dataHorarioEnvio) {
        this.dataHorarioEnvio = dataHorarioEnvio;
        return this;
    }

    /**
     * Data e horário do processamento da consulta.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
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

    public RetornoProcessamentoSelecaoRemessaRfbDTO dataHoraProcessamento(OffsetDateTime dataHoraProcessamento) {
        this.dataHoraProcessamento = dataHoraProcessamento;
        return this;
    }

    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     *
     * @return numeroLote
     **/
    @JsonProperty("numeroLote")
    @NotNull
    public String getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO numeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
        return this;
    }

    /**
     * Situação do lote. Máximo de 2 caracteres numéricos. Domínio:
     *
     * @return situacaoLote
     **/
    @JsonProperty("situacaoLote")
    @NotNull
    public String getSituacaoLote() {
        return situacaoLote;
    }

    public void setSituacaoLote(String situacaoLote) {
        this.situacaoLote = situacaoLote;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO situacaoLote(String situacaoLote) {
        this.situacaoLote = situacaoLote;
        return this;
    }

    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     *
     * @return numeroManifesto
     **/
    @JsonProperty("numeroManifesto")
    @NotNull
    public String getNumeroManifesto() {
        return numeroManifesto;
    }

    public void setNumeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
        return this;
    }

    /**
     * Lista de remessas.
     *
     * @return remessas
     **/
    @JsonProperty("remessas")
    @NotNull
    public List<RetornoProcessamentoSelecaoRemessaRemessasDTO> getRemessas() {
        return remessas;
    }

    public void setRemessas(List<RetornoProcessamentoSelecaoRemessaRemessasDTO> remessas) {
        this.remessas = remessas;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO remessas(List<RetornoProcessamentoSelecaoRemessaRemessasDTO> remessas) {
        this.remessas = remessas;
        return this;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO addRemessasItem(RetornoProcessamentoSelecaoRemessaRemessasDTO remessasItem) {
        this.remessas.add(remessasItem);
        return this;
    }

    /**
     * Lista de erros.
     *
     * @return erros
     **/
    @JsonProperty("erros")
    public List<ResultadoErroDTO> getErros() {
        return erros;
    }

    public void setErros(List<ResultadoErroDTO> erros) {
        this.erros = erros;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO erros(List<ResultadoErroDTO> erros) {
        this.erros = erros;
        return this;
    }

    public RetornoProcessamentoSelecaoRemessaRfbDTO addErrosItem(ResultadoErroDTO errosItem) {
        this.erros.add(errosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RetornoProcessamentoSelecaoRemessaRfbDTO {\n" +
                "    numeroProtocolo: " + toIndentedString(numeroProtocolo) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    dataHorarioEnvio: " + toIndentedString(dataHorarioEnvio) + "\n" +
                "    dataHoraProcessamento: " + toIndentedString(dataHoraProcessamento) + "\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    situacaoLote: " + toIndentedString(situacaoLote) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    remessas: " + toIndentedString(remessas) + "\n" +
                "    erros: " + toIndentedString(erros) + "\n" +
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
