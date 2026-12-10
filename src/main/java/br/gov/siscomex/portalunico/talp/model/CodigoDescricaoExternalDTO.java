package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CodigoDescricaoExternalDTO", propOrder =
        {"descricao", "codigo"
        })

@XmlRootElement(name = "CodigoDescricaoExternalDTO")
public class CodigoDescricaoExternalDTO {

    @XmlElement(name = "descricao")
    @ApiModelProperty(value = "")
    private String descricao = null;

    @XmlElement(name = "codigo")
    @ApiModelProperty(value = "")
    private String codigo = null;

    /**
     * Get descricao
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

    public CodigoDescricaoExternalDTO descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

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

    public CodigoDescricaoExternalDTO codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CodigoDescricaoExternalDTO {\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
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
