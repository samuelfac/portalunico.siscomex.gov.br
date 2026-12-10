package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio", propOrder =
        {"codigo", "descricao"
        })

@XmlRootElement(name = "SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio")
public class SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio {

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "CONCLUIDA_AUTOMATICAMENTE", value = "Situação da conferência do anuente.<br>Domínio: <br>AGUARDANDO_ANALISE_RISCO <br>CONCLUIDA_AUTOMATICAMENTE <br>AGUARDANDO_DOC <br>AGUARDANDO_DISTRIBUICAO <br>EM_CONFERENCIA <br>EM_EXIGENCIA <br>DESEMBARACO_AUTORIZADO_DECISAO_JUDICIAL <br>CONCLUIDA <br>CONCLUIDA_AUTOMATICAMENTE_PERDA_OBJETO <br>CANCELADA <br>INTERROMPIDA_ITEM_INDEFERIDO")
    /**
     * Situação da conferência do anuente.<br>Domínio: <br>AGUARDANDO_ANALISE_RISCO <br>CONCLUIDA_AUTOMATICAMENTE <br>AGUARDANDO_DOC <br>AGUARDANDO_DISTRIBUICAO <br>EM_CONFERENCIA <br>EM_EXIGENCIA <br>DESEMBARACO_AUTORIZADO_DECISAO_JUDICIAL <br>CONCLUIDA <br>CONCLUIDA_AUTOMATICAMENTE_PERDA_OBJETO <br>CANCELADA <br>INTERROMPIDA_ITEM_INDEFERIDO
     **/
    private String codigo = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Concluída automaticamente", value = "Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150")
    /**
     * Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150
     **/
    private String descricao = null;

    /**
     * Situação da conferência do anuente.&lt;br&gt;Domínio: &lt;br&gt;AGUARDANDO_ANALISE_RISCO &lt;br&gt;CONCLUIDA_AUTOMATICAMENTE &lt;br&gt;AGUARDANDO_DOC &lt;br&gt;AGUARDANDO_DISTRIBUICAO &lt;br&gt;EM_CONFERENCIA &lt;br&gt;EM_EXIGENCIA &lt;br&gt;DESEMBARACO_AUTORIZADO_DECISAO_JUDICIAL &lt;br&gt;CONCLUIDA &lt;br&gt;CONCLUIDA_AUTOMATICAMENTE_PERDA_OBJETO &lt;br&gt;CANCELADA &lt;br&gt;INTERROMPIDA_ITEM_INDEFERIDO
     *
     * @return codigo
     **/
    @JsonProperty("codigo")
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Descrição correspondente ao valor informado no atributo &#39;codigo&#39;. &lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 150
     *
     * @return descricao
     **/
    @JsonProperty("descricao")
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SituaoDaConfernciaDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio {\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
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
