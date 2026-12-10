package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SituaoDoControleDeCargaObjetoCompostoPelosAtributosCdigoEDescrio", propOrder =
        {"codigo", "descricao"
        })

@XmlRootElement(name = "SituaoDoControleDeCargaObjetoCompostoPelosAtributosCdigoEDescrio")
public class SituaoDoControleDeCargaObjetoCompostoPelosAtributosCdigoEDescrio {

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "VINCULADA", value = "Situação do controle de carga.<br>Dominio: <br>DESVINCULADA <br>ENTREGUE <br>ATRACADA <br>VINCULADA <br>DESCARGA_DIRETA_AUTORIZADA <br>DESCARGA_DIRETA_AUTORIZADA_MEDIANTE_CONCLUSAO_CONFERENCIA")
    /**
     * Situação do controle de carga.<br>Dominio: <br>DESVINCULADA <br>ENTREGUE <br>ATRACADA <br>VINCULADA <br>DESCARGA_DIRETA_AUTORIZADA <br>DESCARGA_DIRETA_AUTORIZADA_MEDIANTE_CONCLUSAO_CONFERENCIA
     **/
    private String codigo = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Carga vinculada à DUIMP", value = "Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150")
    /**
     * Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150
     **/
    private String descricao = null;

    /**
     * Situação do controle de carga.&lt;br&gt;Dominio: &lt;br&gt;DESVINCULADA &lt;br&gt;ENTREGUE &lt;br&gt;ATRACADA &lt;br&gt;VINCULADA &lt;br&gt;DESCARGA_DIRETA_AUTORIZADA &lt;br&gt;DESCARGA_DIRETA_AUTORIZADA_MEDIANTE_CONCLUSAO_CONFERENCIA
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

    public SituaoDoControleDeCargaObjetoCompostoPelosAtributosCdigoEDescrio codigo(String codigo) {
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

    public SituaoDoControleDeCargaObjetoCompostoPelosAtributosCdigoEDescrio descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SituaoDoControleDeCargaObjetoCompostoPelosAtributosCdigoEDescrio {\n" +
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
