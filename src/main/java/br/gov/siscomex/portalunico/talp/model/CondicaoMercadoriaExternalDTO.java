package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CondicaoMercadoriaExternalDTO", propOrder =
        {"tipoMaterial", "enquadramentoMaterialUsado", "tipoOperacaoNacionalizacao"
        })

@XmlRootElement(name = "CondicaoMercadoriaExternalDTO")
public class CondicaoMercadoriaExternalDTO {

    @XmlElement(name = "tipoMaterial")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO tipoMaterial = null;

    @XmlElement(name = "enquadramentoMaterialUsado")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO enquadramentoMaterialUsado = null;

    @XmlElement(name = "tipoOperacaoNacionalizacao")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO tipoOperacaoNacionalizacao = null;

    /**
     * Get tipoMaterial
     *
     * @return tipoMaterial
     **/
    @JsonProperty("tipoMaterial")
    public CodigoDescricaoExternalDTO getTipoMaterial() {
        return tipoMaterial;
    }

    public void setTipoMaterial(CodigoDescricaoExternalDTO tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
    }

    public CondicaoMercadoriaExternalDTO tipoMaterial(CodigoDescricaoExternalDTO tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
        return this;
    }

    /**
     * Get enquadramentoMaterialUsado
     *
     * @return enquadramentoMaterialUsado
     **/
    @JsonProperty("enquadramentoMaterialUsado")
    public CodigoDescricaoExternalDTO getEnquadramentoMaterialUsado() {
        return enquadramentoMaterialUsado;
    }

    public void setEnquadramentoMaterialUsado(CodigoDescricaoExternalDTO enquadramentoMaterialUsado) {
        this.enquadramentoMaterialUsado = enquadramentoMaterialUsado;
    }

    public CondicaoMercadoriaExternalDTO enquadramentoMaterialUsado(CodigoDescricaoExternalDTO enquadramentoMaterialUsado) {
        this.enquadramentoMaterialUsado = enquadramentoMaterialUsado;
        return this;
    }

    /**
     * Get tipoOperacaoNacionalizacao
     *
     * @return tipoOperacaoNacionalizacao
     **/
    @JsonProperty("tipoOperacaoNacionalizacao")
    public CodigoDescricaoExternalDTO getTipoOperacaoNacionalizacao() {
        return tipoOperacaoNacionalizacao;
    }

    public void setTipoOperacaoNacionalizacao(CodigoDescricaoExternalDTO tipoOperacaoNacionalizacao) {
        this.tipoOperacaoNacionalizacao = tipoOperacaoNacionalizacao;
    }

    public CondicaoMercadoriaExternalDTO tipoOperacaoNacionalizacao(CodigoDescricaoExternalDTO tipoOperacaoNacionalizacao) {
        this.tipoOperacaoNacionalizacao = tipoOperacaoNacionalizacao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CondicaoMercadoriaExternalDTO {\n" +
                "    tipoMaterial: " + toIndentedString(tipoMaterial) + "\n" +
                "    enquadramentoMaterialUsado: " + toIndentedString(enquadramentoMaterialUsado) + "\n" +
                "    tipoOperacaoNacionalizacao: " + toIndentedString(tipoOperacaoNacionalizacao) + "\n" +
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
