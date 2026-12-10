package br.gov.siscomex.portalunico.dimp.model;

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
@XmlType(name = "DuimpCover", propOrder =
        {"identificacao", "carga", "documentos", "utilizacaoProcesso"
        })

@XmlRootElement(name = "DuimpCover")
/**
 * Dados da capa da Duimp.
 **/
@ApiModel(description = "Dados da capa da Duimp.")
public class DuimpCover {

    @XmlElement(name = "identificacao", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private IdentificacaoCapaCover identificacao = null;

    @XmlElement(name = "carga", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private CargaCover carga = null;

    @XmlElement(name = "documentos", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private DocumentosCover documentos = null;

    @XmlElement(name = "utilizacaoProcesso")
    @ApiModelProperty(value = "")
    @Valid
    private UtilizacaoProcessoCover utilizacaoProcesso = null;

    /**
     * Get identificacao
     *
     * @return identificacao
     **/
    @JsonProperty("identificacao")
    @NotNull
    public IdentificacaoCapaCover getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(IdentificacaoCapaCover identificacao) {
        this.identificacao = identificacao;
    }

    public DuimpCover identificacao(IdentificacaoCapaCover identificacao) {
        this.identificacao = identificacao;
        return this;
    }

    /**
     * Get carga
     *
     * @return carga
     **/
    @JsonProperty("carga")
    @NotNull
    public CargaCover getCarga() {
        return carga;
    }

    public void setCarga(CargaCover carga) {
        this.carga = carga;
    }

    public DuimpCover carga(CargaCover carga) {
        this.carga = carga;
        return this;
    }

    /**
     * Get documentos
     *
     * @return documentos
     **/
    @JsonProperty("documentos")
    @NotNull
    public DocumentosCover getDocumentos() {
        return documentos;
    }

    public void setDocumentos(DocumentosCover documentos) {
        this.documentos = documentos;
    }

    public DuimpCover documentos(DocumentosCover documentos) {
        this.documentos = documentos;
        return this;
    }

    /**
     * Get utilizacaoProcesso
     *
     * @return utilizacaoProcesso
     **/
    @JsonProperty("utilizacaoProcesso")
    public UtilizacaoProcessoCover getUtilizacaoProcesso() {
        return utilizacaoProcesso;
    }

    public void setUtilizacaoProcesso(UtilizacaoProcessoCover utilizacaoProcesso) {
        this.utilizacaoProcesso = utilizacaoProcesso;
    }

    public DuimpCover utilizacaoProcesso(UtilizacaoProcessoCover utilizacaoProcesso) {
        this.utilizacaoProcesso = utilizacaoProcesso;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DuimpCover {\n" +
                "    identificacao: " + toIndentedString(identificacao) + "\n" +
                "    carga: " + toIndentedString(carga) + "\n" +
                "    documentos: " + toIndentedString(documentos) + "\n" +
                "    utilizacaoProcesso: " + toIndentedString(utilizacaoProcesso) + "\n" +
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
