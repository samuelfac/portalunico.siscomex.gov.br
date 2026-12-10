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
@XmlType(name = "ProcessamentoDaSolicitacaoDeDevolucao", propOrder =
        {"numeroProtocolo", "situacao", "cnpj", "dataHorarioEnvio", "dataHoraProcessamento", "numeroDevolucao", "dataHorarioRegistroDevolucao", "manifestos", "erros"
        })

@XmlRootElement(name = "ProcessamentoDaSolicitacaoDeDevolucao")
public class ProcessamentoDaSolicitacaoDeDevolucao {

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

    @XmlElement(name = "cnpj", required = true)
    @ApiModelProperty(required = true, value = "CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.")
    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.
     **/
    private String cnpj = null;

    @XmlElement(name = "dataHorarioEnvio", required = true)
    @ApiModelProperty(required = true, value = "Data e horário do envio do Json de consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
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

    @XmlElement(name = "numeroDevolucao", required = true)
    @ApiModelProperty(required = true, value = "Número do registro de devolução gerado pelo sistema.")
    /**
     * Número do registro de devolução gerado pelo sistema.
     **/
    private String numeroDevolucao = null;

    @XmlElement(name = "dataHorarioRegistroDevolucao", required = true)
    @ApiModelProperty(required = true, value = "Data e horário do registro do pedido de devolução no sistema.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do registro do pedido de devolução no sistema.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHorarioRegistroDevolucao = null;

    @XmlElement(name = "manifestos", required = true)
    @ApiModelProperty(required = true, value = "Lista de manifestos.")
    @Valid
    /**
     * Lista de manifestos.
     **/
    private List<ResultadoSolicitacaoDevolucaoManifestoDTO> manifestos = new ArrayList<>();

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

    public ProcessamentoDaSolicitacaoDeDevolucao numeroProtocolo(String numeroProtocolo) {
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

    public ProcessamentoDaSolicitacaoDeDevolucao situacao(Integer situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como &#39;.&#39;, &#39;-&#39; e &#39;/&#39;.
     *
     * @return cnpj
     **/
    @JsonProperty("cnpj")
    @NotNull
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public ProcessamentoDaSolicitacaoDeDevolucao cnpj(String cnpj) {
        this.cnpj = cnpj;
        return this;
    }

    /**
     * Data e horário do envio do Json de consulta.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHorarioEnvio
     **/
    @JsonProperty("dataHorarioEnvio")
    @NotNull
    public OffsetDateTime getDataHorarioEnvio() {
        return dataHorarioEnvio;
    }

    public void setDataHorarioEnvio(OffsetDateTime dataHorarioEnvio) {
        this.dataHorarioEnvio = dataHorarioEnvio;
    }

    public ProcessamentoDaSolicitacaoDeDevolucao dataHorarioEnvio(OffsetDateTime dataHorarioEnvio) {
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

    public ProcessamentoDaSolicitacaoDeDevolucao dataHoraProcessamento(OffsetDateTime dataHoraProcessamento) {
        this.dataHoraProcessamento = dataHoraProcessamento;
        return this;
    }

    /**
     * Número do registro de devolução gerado pelo sistema.
     *
     * @return numeroDevolucao
     **/
    @JsonProperty("numeroDevolucao")
    @NotNull
    public String getNumeroDevolucao() {
        return numeroDevolucao;
    }

    public void setNumeroDevolucao(String numeroDevolucao) {
        this.numeroDevolucao = numeroDevolucao;
    }

    public ProcessamentoDaSolicitacaoDeDevolucao numeroDevolucao(String numeroDevolucao) {
        this.numeroDevolucao = numeroDevolucao;
        return this;
    }

    /**
     * Data e horário do registro do pedido de devolução no sistema.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHorarioRegistroDevolucao
     **/
    @JsonProperty("dataHorarioRegistroDevolucao")
    @NotNull
    public OffsetDateTime getDataHorarioRegistroDevolucao() {
        return dataHorarioRegistroDevolucao;
    }

    public void setDataHorarioRegistroDevolucao(OffsetDateTime dataHorarioRegistroDevolucao) {
        this.dataHorarioRegistroDevolucao = dataHorarioRegistroDevolucao;
    }

    public ProcessamentoDaSolicitacaoDeDevolucao dataHorarioRegistroDevolucao(OffsetDateTime dataHorarioRegistroDevolucao) {
        this.dataHorarioRegistroDevolucao = dataHorarioRegistroDevolucao;
        return this;
    }

    /**
     * Lista de manifestos.
     *
     * @return manifestos
     **/
    @JsonProperty("manifestos")
    @NotNull
    public List<ResultadoSolicitacaoDevolucaoManifestoDTO> getManifestos() {
        return manifestos;
    }

    public void setManifestos(List<ResultadoSolicitacaoDevolucaoManifestoDTO> manifestos) {
        this.manifestos = manifestos;
    }

    public ProcessamentoDaSolicitacaoDeDevolucao manifestos(List<ResultadoSolicitacaoDevolucaoManifestoDTO> manifestos) {
        this.manifestos = manifestos;
        return this;
    }

    public ProcessamentoDaSolicitacaoDeDevolucao addManifestosItem(ResultadoSolicitacaoDevolucaoManifestoDTO manifestosItem) {
        this.manifestos.add(manifestosItem);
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

    public ProcessamentoDaSolicitacaoDeDevolucao erros(List<ResultadoErroDTO> erros) {
        this.erros = erros;
        return this;
    }

    public ProcessamentoDaSolicitacaoDeDevolucao addErrosItem(ResultadoErroDTO errosItem) {
        this.erros.add(errosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ProcessamentoDaSolicitacaoDeDevolucao {\n" +
                "    numeroProtocolo: " + toIndentedString(numeroProtocolo) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    cnpj: " + toIndentedString(cnpj) + "\n" +
                "    dataHorarioEnvio: " + toIndentedString(dataHorarioEnvio) + "\n" +
                "    dataHoraProcessamento: " + toIndentedString(dataHoraProcessamento) + "\n" +
                "    numeroDevolucao: " + toIndentedString(numeroDevolucao) + "\n" +
                "    dataHorarioRegistroDevolucao: " + toIndentedString(dataHorarioRegistroDevolucao) + "\n" +
                "    manifestos: " + toIndentedString(manifestos) + "\n" +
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
