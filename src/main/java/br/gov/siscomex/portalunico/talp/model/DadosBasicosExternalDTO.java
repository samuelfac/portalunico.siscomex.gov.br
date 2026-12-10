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
@XmlType(name = "DadosBasicosExternalDTO", propOrder =
        {"urfEntrada", "importador", "urfDespacho", "paisProcedencia", "informacoesComplementares"
        })

@XmlRootElement(name = "DadosBasicosExternalDTO")
public class DadosBasicosExternalDTO {

    @XmlElement(name = "urfEntrada")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO urfEntrada = null;

    @XmlElement(name = "importador")
    @ApiModelProperty(value = "")
    @Valid
    private ImportadorLiExternalDTO importador = null;

    @XmlElement(name = "urfDespacho")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO urfDespacho = null;

    @XmlElement(name = "paisProcedencia")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO paisProcedencia = null;

    @XmlElement(name = "informacoesComplementares")
    @ApiModelProperty(value = "")
    private String informacoesComplementares = null;

    /**
     * Get urfEntrada
     *
     * @return urfEntrada
     **/
    @JsonProperty("urfEntrada")
    public CodigoDescricaoExternalDTO getUrfEntrada() {
        return urfEntrada;
    }

    public void setUrfEntrada(CodigoDescricaoExternalDTO urfEntrada) {
        this.urfEntrada = urfEntrada;
    }

    public DadosBasicosExternalDTO urfEntrada(CodigoDescricaoExternalDTO urfEntrada) {
        this.urfEntrada = urfEntrada;
        return this;
    }

    /**
     * Get importador
     *
     * @return importador
     **/
    @JsonProperty("importador")
    public ImportadorLiExternalDTO getImportador() {
        return importador;
    }

    public void setImportador(ImportadorLiExternalDTO importador) {
        this.importador = importador;
    }

    public DadosBasicosExternalDTO importador(ImportadorLiExternalDTO importador) {
        this.importador = importador;
        return this;
    }

    /**
     * Get urfDespacho
     *
     * @return urfDespacho
     **/
    @JsonProperty("urfDespacho")
    public CodigoDescricaoExternalDTO getUrfDespacho() {
        return urfDespacho;
    }

    public void setUrfDespacho(CodigoDescricaoExternalDTO urfDespacho) {
        this.urfDespacho = urfDespacho;
    }

    public DadosBasicosExternalDTO urfDespacho(CodigoDescricaoExternalDTO urfDespacho) {
        this.urfDespacho = urfDespacho;
        return this;
    }

    /**
     * Get paisProcedencia
     *
     * @return paisProcedencia
     **/
    @JsonProperty("paisProcedencia")
    public CodigoDescricaoExternalDTO getPaisProcedencia() {
        return paisProcedencia;
    }

    public void setPaisProcedencia(CodigoDescricaoExternalDTO paisProcedencia) {
        this.paisProcedencia = paisProcedencia;
    }

    public DadosBasicosExternalDTO paisProcedencia(CodigoDescricaoExternalDTO paisProcedencia) {
        this.paisProcedencia = paisProcedencia;
        return this;
    }

    /**
     * Get informacoesComplementares
     *
     * @return informacoesComplementares
     **/
    @JsonProperty("informacoesComplementares")
    public String getInformacoesComplementares() {
        return informacoesComplementares;
    }

    public void setInformacoesComplementares(String informacoesComplementares) {
        this.informacoesComplementares = informacoesComplementares;
    }

    public DadosBasicosExternalDTO informacoesComplementares(String informacoesComplementares) {
        this.informacoesComplementares = informacoesComplementares;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosBasicosExternalDTO {\n" +
                "    urfEntrada: " + toIndentedString(urfEntrada) + "\n" +
                "    importador: " + toIndentedString(importador) + "\n" +
                "    urfDespacho: " + toIndentedString(urfDespacho) + "\n" +
                "    paisProcedencia: " + toIndentedString(paisProcedencia) + "\n" +
                "    informacoesComplementares: " + toIndentedString(informacoesComplementares) + "\n" +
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
