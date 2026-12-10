package br.gov.siscomex.portalunico.catp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OperadorEstrangeiroHistoricoResponseDTO", propOrder =
        {"data", "versao", "situacao", "usuario", "observacao"
        })

@XmlRootElement(name = "OperadorEstrangeiroHistoricoResponseDTO")
public class OperadorEstrangeiroHistoricoResponseDTO {

    @XmlElement(name = "data")
    @ApiModelProperty(value = "Data do evento.<br>Tamanho: 10<br>Formato: 'yyyy-MM-dd'")
    /**
     * Data do evento.<br>Tamanho: 10<br>Formato: 'yyyy-MM-dd'
     **/
    private OffsetDateTime data = null;

    @XmlElement(name = "versao")
    @ApiModelProperty(example = "1", value = "Versão do produto (exemplo: '1') ou versão retificada do produto (exemplo: '1.1'). <br>Tamanho máximo: 8")
    /**
     * Versão do produto (exemplo: '1') ou versão retificada do produto (exemplo: '1.1'). <br>Tamanho máximo: 8
     **/
    private String versao = null;

    @XmlElement(name = "situacao")
    @ApiModelProperty(example = "ATIVADO", value = "Código e descrição da situação do produto <br>Domínio: <br>(ATIVADO <br>DESATIVADO)")
    /**
     * Código e descrição da situação do produto <br>Domínio: <br>(ATIVADO <br>DESATIVADO)
     **/
    private String situacao = null;

    @XmlElement(name = "usuario")
    @ApiModelProperty(example = "111.111.111-11", value = "CPF do usuário que efetuou a alteração (exemplo: '111.111.111-11') <br>Tamanho máximo: 14")
    /**
     * CPF do usuário que efetuou a alteração (exemplo: '111.111.111-11') <br>Tamanho máximo: 14
     **/
    private String usuario = null;

    @XmlElement(name = "observacao")
    @ApiModelProperty(example = "Ativação da versão inicial", value = "Descrição da operação realizada pelo usuário. <br>Tamanho máximo: 200")
    /**
     * Descrição da operação realizada pelo usuário. <br>Tamanho máximo: 200
     **/
    private String observacao = null;

    /**
     * Data do evento.&lt;br&gt;Tamanho: 10&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;
     *
     * @return data
     **/
    @JsonProperty("data")
    public OffsetDateTime getData() {
        return data;
    }

    public void setData(OffsetDateTime data) {
        this.data = data;
    }

    public OperadorEstrangeiroHistoricoResponseDTO data(OffsetDateTime data) {
        this.data = data;
        return this;
    }

    /**
     * Versão do produto (exemplo: &#39;1&#39;) ou versão retificada do produto (exemplo: &#39;1.1&#39;). &lt;br&gt;Tamanho máximo: 8
     *
     * @return versao
     **/
    @JsonProperty("versao")
    public String getVersao() {
        return versao;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }

    public OperadorEstrangeiroHistoricoResponseDTO versao(String versao) {
        this.versao = versao;
        return this;
    }

    /**
     * Código e descrição da situação do produto &lt;br&gt;Domínio: &lt;br&gt;(ATIVADO &lt;br&gt;DESATIVADO)
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public OperadorEstrangeiroHistoricoResponseDTO situacao(String situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * CPF do usuário que efetuou a alteração (exemplo: &#39;111.111.111-11&#39;) &lt;br&gt;Tamanho máximo: 14
     *
     * @return usuario
     **/
    @JsonProperty("usuario")
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public OperadorEstrangeiroHistoricoResponseDTO usuario(String usuario) {
        this.usuario = usuario;
        return this;
    }

    /**
     * Descrição da operação realizada pelo usuário. &lt;br&gt;Tamanho máximo: 200
     *
     * @return observacao
     **/
    @JsonProperty("observacao")
    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public OperadorEstrangeiroHistoricoResponseDTO observacao(String observacao) {
        this.observacao = observacao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class OperadorEstrangeiroHistoricoResponseDTO {\n" +
                "    data: " + toIndentedString(data) + "\n" +
                "    versao: " + toIndentedString(versao) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    usuario: " + toIndentedString(usuario) + "\n" +
                "    observacao: " + toIndentedString(observacao) + "\n" +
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
