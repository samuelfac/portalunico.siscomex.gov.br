package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SituaoDaAnliseDaRetificaoObjetoCompostoPelosAtributosCdigoEDescrio", propOrder =
        {"codigo", "descricao"
        })

@XmlRootElement(name = "SituaoDaAnliseDaRetificaoObjetoCompostoPelosAtributosCdigoEDescrio")
public class SituaoDaAnliseDaRetificaoObjetoCompostoPelosAtributosCdigoEDescrio {

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "3", value = "Situação da análise da retificação.<br>Dominio: <br>0 - Não se aplica <br>1 - Pendente, aguardando análise de risco <br>2 - Pendente, aguardando análise manual <br>3 - Deferida <br>4 - Deferida com exigência <br>5 - Sem análise (decisão judicial) <br>6 - Sem análise por cancelamento <br>7 - Deferida automaticamente")
    /**
     * Situação da análise da retificação.<br>Dominio: <br>0 - Não se aplica <br>1 - Pendente, aguardando análise de risco <br>2 - Pendente, aguardando análise manual <br>3 - Deferida <br>4 - Deferida com exigência <br>5 - Sem análise (decisão judicial) <br>6 - Sem análise por cancelamento <br>7 - Deferida automaticamente
     **/
    private String codigo = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Solicitação de retificação deferida por análise fiscal", value = "Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150")
    /**
     * Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150
     **/
    private String descricao = null;

    /**
     * Situação da análise da retificação.&lt;br&gt;Dominio: &lt;br&gt;0 - Não se aplica &lt;br&gt;1 - Pendente, aguardando análise de risco &lt;br&gt;2 - Pendente, aguardando análise manual &lt;br&gt;3 - Deferida &lt;br&gt;4 - Deferida com exigência &lt;br&gt;5 - Sem análise (decisão judicial) &lt;br&gt;6 - Sem análise por cancelamento &lt;br&gt;7 - Deferida automaticamente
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

    public SituaoDaAnliseDaRetificaoObjetoCompostoPelosAtributosCdigoEDescrio codigo(String codigo) {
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

    public SituaoDaAnliseDaRetificaoObjetoCompostoPelosAtributosCdigoEDescrio descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SituaoDaAnliseDaRetificaoObjetoCompostoPelosAtributosCdigoEDescrio {\n" +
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
