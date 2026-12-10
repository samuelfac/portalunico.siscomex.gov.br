package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "NcmLiExternalDTO", propOrder =
        {"descricao", "codigo", "destaques"
        })

@XmlRootElement(name = "NcmLiExternalDTO")
public class NcmLiExternalDTO {

    @XmlElement(name = "descricao")
    @ApiModelProperty(value = "")
    private String descricao = null;

    @XmlElement(name = "codigo")
    @ApiModelProperty(value = "")
    private String codigo = null;

    @XmlElement(name = "destaques")
    @ApiModelProperty(value = "")
    @Valid
    private List<CodigoDescricaoExternalDTO> destaques = null;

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

    public NcmLiExternalDTO descricao(String descricao) {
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

    public NcmLiExternalDTO codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Get destaques
     *
     * @return destaques
     **/
    @JsonProperty("destaques")
    public List<CodigoDescricaoExternalDTO> getDestaques() {
        return destaques;
    }

    public void setDestaques(List<CodigoDescricaoExternalDTO> destaques) {
        this.destaques = destaques;
    }

    public NcmLiExternalDTO destaques(List<CodigoDescricaoExternalDTO> destaques) {
        this.destaques = destaques;
        return this;
    }

    public NcmLiExternalDTO addDestaquesItem(CodigoDescricaoExternalDTO destaquesItem) {
        this.destaques.add(destaquesItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class NcmLiExternalDTO {\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
                "    destaques: " + toIndentedString(destaques) + "\n" +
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
