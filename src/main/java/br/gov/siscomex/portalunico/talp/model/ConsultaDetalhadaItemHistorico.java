package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsultaDetalhadaItemHistorico", propOrder =
        {"idVersao", "dataAlteracao", "situacao", "justificativa", "cpfCnpj", "motivoAnalise"
        })

@XmlRootElement(name = "ConsultaDetalhadaItemHistorico")
/**
 * Dados de um item do histórico de um LPCO, exibido na consulta detalhada de LPCOs
 **/
@ApiModel(description = "Dados de um item do histórico de um LPCO, exibido na consulta detalhada de LPCOs")
public class ConsultaDetalhadaItemHistorico {

    @XmlElement(name = "idVersao")
    @ApiModelProperty(value = "")
    private Long idVersao = null;

    @XmlElement(name = "dataAlteracao", required = true)
    @ApiModelProperty(example = "2019-09-02T10:04:38.123Z", required = true, value = "Data em que a entrada do histórico aconteceu.<br>Formato: YYYY-MM-DD'T'HH:MI:SS.SSSZ")
    /**
     * Data em que a entrada do histórico aconteceu.<br>Formato: YYYY-MM-DD'T'HH:MI:SS.SSSZ
     **/
    private String dataAlteracao = null;

    @XmlElement(name = "situacao", required = true)
    @ApiModelProperty(example = "Deferido", required = true, value = "Situação do LPCO no momento da entrada do histórico.<br>Tamanho máximo: 50")
    /**
     * Situação do LPCO no momento da entrada do histórico.<br>Tamanho máximo: 50
     **/
    private String situacao = null;

    @XmlElement(name = "justificativa")
    @ApiModelProperty(example = "<texto livre>", value = "Justificativa da operação registrada no histórico.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000")
    /**
     * Justificativa da operação registrada no histórico.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000
     **/
    private String justificativa = null;

    @XmlElement(name = "cpfCnpj")
    @ApiModelProperty(example = "03141554900", value = "CPF/CNPJ do usuário que efetuou a operação registrada no histórico<br>Tamanho: 11 (CPF) ou 14 (CNPJ)<br>Formato: NNNNNNNNNNN (CPF) ou NNNNNNNNNNNNNN (CNPJ)")
    /**
     * CPF/CNPJ do usuário que efetuou a operação registrada no histórico<br>Tamanho: 11 (CPF) ou 14 (CNPJ)<br>Formato: NNNNNNNNNNN (CPF) ou NNNNNNNNNNNNNN (CNPJ)
     **/
    private String cpfCnpj = null;

    @XmlElement(name = "motivoAnalise")
    @ApiModelProperty(example = "A01", value = "Código do motivo de análise.<br>Tamanho máximo: 5")
    /**
     * Código do motivo de análise.<br>Tamanho máximo: 5
     **/
    private String motivoAnalise = null;

    /**
     * Get idVersao
     *
     * @return idVersao
     **/
    @JsonProperty("idVersao")
    public Long getIdVersao() {
        return idVersao;
    }

    public void setIdVersao(Long idVersao) {
        this.idVersao = idVersao;
    }

    public ConsultaDetalhadaItemHistorico idVersao(Long idVersao) {
        this.idVersao = idVersao;
        return this;
    }

    /**
     * Data em que a entrada do histórico aconteceu.&lt;br&gt;Formato: YYYY-MM-DD&#39;T&#39;HH:MI:SS.SSSZ
     *
     * @return dataAlteracao
     **/
    @JsonProperty("dataAlteracao")
    @NotNull
    public String getDataAlteracao() {
        return dataAlteracao;
    }

    public void setDataAlteracao(String dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }

    public ConsultaDetalhadaItemHistorico dataAlteracao(String dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
        return this;
    }

    /**
     * Situação do LPCO no momento da entrada do histórico.&lt;br&gt;Tamanho máximo: 50
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    @NotNull
    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public ConsultaDetalhadaItemHistorico situacao(String situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Justificativa da operação registrada no histórico.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 4000
     *
     * @return justificativa
     **/
    @JsonProperty("justificativa")
    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public ConsultaDetalhadaItemHistorico justificativa(String justificativa) {
        this.justificativa = justificativa;
        return this;
    }

    /**
     * CPF/CNPJ do usuário que efetuou a operação registrada no histórico&lt;br&gt;Tamanho: 11 (CPF) ou 14 (CNPJ)&lt;br&gt;Formato: NNNNNNNNNNN (CPF) ou NNNNNNNNNNNNNN (CNPJ)
     *
     * @return cpfCnpj
     **/
    @JsonProperty("cpfCnpj")
    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

    public ConsultaDetalhadaItemHistorico cpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
        return this;
    }

    /**
     * Código do motivo de análise.&lt;br&gt;Tamanho máximo: 5
     *
     * @return motivoAnalise
     **/
    @JsonProperty("motivoAnalise")
    public String getMotivoAnalise() {
        return motivoAnalise;
    }

    public void setMotivoAnalise(String motivoAnalise) {
        this.motivoAnalise = motivoAnalise;
    }

    public ConsultaDetalhadaItemHistorico motivoAnalise(String motivoAnalise) {
        this.motivoAnalise = motivoAnalise;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ConsultaDetalhadaItemHistorico {\n" +
                "    idVersao: " + toIndentedString(idVersao) + "\n" +
                "    dataAlteracao: " + toIndentedString(dataAlteracao) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    justificativa: " + toIndentedString(justificativa) + "\n" +
                "    cpfCnpj: " + toIndentedString(cpfCnpj) + "\n" +
                "    motivoAnalise: " + toIndentedString(motivoAnalise) + "\n" +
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
