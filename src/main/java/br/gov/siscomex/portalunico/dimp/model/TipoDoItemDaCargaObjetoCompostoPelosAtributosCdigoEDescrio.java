package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio", propOrder =
        {"codigo", "descricao"
        })

@XmlRootElement(name = "TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio")
public class TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio {

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "1", value = "Tipo do item da carga.<br>Dominio: <br>1 - Container <br>2 - Carga solta <br>3 - Granel <br>4 - Veículo")
    /**
     * Tipo do item da carga.<br>Dominio: <br>1 - Container <br>2 - Carga solta <br>3 - Granel <br>4 - Veículo
     **/
    private String codigo = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Container", value = "Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150")
    /**
     * Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150
     **/
    private String descricao = null;

    /**
     * Tipo do item da carga.&lt;br&gt;Dominio: &lt;br&gt;1 - Container &lt;br&gt;2 - Carga solta &lt;br&gt;3 - Granel &lt;br&gt;4 - Veículo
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

    public TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio codigo(String codigo) {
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

    public TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio {\n" +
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
