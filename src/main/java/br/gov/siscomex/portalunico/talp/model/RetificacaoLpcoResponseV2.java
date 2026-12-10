package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RetificacaoLpcoResponseV2", propOrder =
        {"situacao", "dataRegistro", "justificativa", "dadosFormulario", "situacaoPagamentoTaxa", "numeroVersao"
        })

@XmlRootElement(name = "RetificacaoLpcoResponseV2")
/**
 * Dados de uma retificação de um LPCO (Versão 2)
 **/
@ApiModel(description = "Dados de uma retificação de um LPCO (Versão 2)")
public class RetificacaoLpcoResponseV2 {

    @XmlElement(name = "situacao", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private SituacaoRetificacaoLpco situacao = null;

    @XmlElement(name = "dataRegistro", required = true)
    @ApiModelProperty(example = "2019-09-02T12:10Z", required = true, value = "Data e hora em que o pedido de retificação foi registrado<br>Formato: dd-MM-yyyy'T'HH:mmZ")
    /**
     * Data e hora em que o pedido de retificação foi registrado<br>Formato: dd-MM-yyyy'T'HH:mmZ
     **/
    private String dataRegistro = null;

    @XmlElement(name = "justificativa")
    @ApiModelProperty(example = "Texto livre", value = "Justificativa utilizada para solicitação de retificação<br>Tamanho mínimo: 1<br>Tamanho máximo: 3900")
    /**
     * Justificativa utilizada para solicitação de retificação<br>Tamanho mínimo: 1<br>Tamanho máximo: 3900
     **/
    private String justificativa = null;

    @XmlElement(name = "dadosFormulario", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private DadosFormularioLpco dadosFormulario = null;

    @XmlElement(name = "situacaoPagamentoTaxa")
    @ApiModelProperty(value = "")
    @Valid
    private SituacaoPagamentoTaxa situacaoPagamentoTaxa = null;

    @XmlElement(name = "numeroVersao", required = true)
    @ApiModelProperty(example = "2", required = true, value = "Número da versão do LPCO com os dados retificados.")
    /**
     * Número da versão do LPCO com os dados retificados.
     **/
    private Integer numeroVersao = null;

    /**
     * Get situacao
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    @NotNull
    public SituacaoRetificacaoLpco getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoRetificacaoLpco situacao) {
        this.situacao = situacao;
    }

    public RetificacaoLpcoResponseV2 situacao(SituacaoRetificacaoLpco situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Data e hora em que o pedido de retificação foi registrado&lt;br&gt;Formato: dd-MM-yyyy&#39;T&#39;HH:mmZ
     *
     * @return dataRegistro
     **/
    @JsonProperty("dataRegistro")
    @NotNull
    public String getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(String dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public RetificacaoLpcoResponseV2 dataRegistro(String dataRegistro) {
        this.dataRegistro = dataRegistro;
        return this;
    }

    /**
     * Justificativa utilizada para solicitação de retificação&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 3900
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

    public RetificacaoLpcoResponseV2 justificativa(String justificativa) {
        this.justificativa = justificativa;
        return this;
    }

    /**
     * Get dadosFormulario
     *
     * @return dadosFormulario
     **/
    @JsonProperty("dadosFormulario")
    @NotNull
    public DadosFormularioLpco getDadosFormulario() {
        return dadosFormulario;
    }

    public void setDadosFormulario(DadosFormularioLpco dadosFormulario) {
        this.dadosFormulario = dadosFormulario;
    }

    public RetificacaoLpcoResponseV2 dadosFormulario(DadosFormularioLpco dadosFormulario) {
        this.dadosFormulario = dadosFormulario;
        return this;
    }

    /**
     * Get situacaoPagamentoTaxa
     *
     * @return situacaoPagamentoTaxa
     **/
    @JsonProperty("situacaoPagamentoTaxa")
    public SituacaoPagamentoTaxa getSituacaoPagamentoTaxa() {
        return situacaoPagamentoTaxa;
    }

    public void setSituacaoPagamentoTaxa(SituacaoPagamentoTaxa situacaoPagamentoTaxa) {
        this.situacaoPagamentoTaxa = situacaoPagamentoTaxa;
    }

    public RetificacaoLpcoResponseV2 situacaoPagamentoTaxa(SituacaoPagamentoTaxa situacaoPagamentoTaxa) {
        this.situacaoPagamentoTaxa = situacaoPagamentoTaxa;
        return this;
    }

    /**
     * Número da versão do LPCO com os dados retificados.
     *
     * @return numeroVersao
     **/
    @JsonProperty("numeroVersao")
    @NotNull
    public Integer getNumeroVersao() {
        return numeroVersao;
    }

    public void setNumeroVersao(Integer numeroVersao) {
        this.numeroVersao = numeroVersao;
    }

    public RetificacaoLpcoResponseV2 numeroVersao(Integer numeroVersao) {
        this.numeroVersao = numeroVersao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RetificacaoLpcoResponseV2 {\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    dataRegistro: " + toIndentedString(dataRegistro) + "\n" +
                "    justificativa: " + toIndentedString(justificativa) + "\n" +
                "    dadosFormulario: " + toIndentedString(dadosFormulario) + "\n" +
                "    situacaoPagamentoTaxa: " + toIndentedString(situacaoPagamentoTaxa) + "\n" +
                "    numeroVersao: " + toIndentedString(numeroVersao) + "\n" +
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
