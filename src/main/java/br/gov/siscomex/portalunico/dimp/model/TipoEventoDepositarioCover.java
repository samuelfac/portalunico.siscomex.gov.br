package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TipoEventoDepositarioCover", propOrder =
        {"codigo", "descricao"
        })

@XmlRootElement(name = "TipoEventoDepositarioCover")
public class TipoEventoDepositarioCover {

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "13", value = "")
    private String codigo = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Carga Entregue", value = "Descrição correspondente ao valor informado no atributo 'codigo'. ")
    /**
     * Descrição correspondente ao valor informado no atributo 'codigo'.
     **/
    private String descricao = null;

    /**
     * Get codigo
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

    public TipoEventoDepositarioCover codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Descrição correspondente ao valor informado no atributo &#39;codigo&#39;.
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

    public TipoEventoDepositarioCover descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class TipoEventoDepositarioCover {\n" +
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
