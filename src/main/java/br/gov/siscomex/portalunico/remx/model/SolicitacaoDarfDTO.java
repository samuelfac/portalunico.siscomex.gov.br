package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SolicitacaoDarfDTO", propOrder =
        {"cnpjDeclarante", "contribuinte", "manifestos"
        })

@XmlRootElement(name = "SolicitacaoDarfDTO")
public class SolicitacaoDarfDTO {

    @XmlElement(name = "cnpjDeclarante", required = true)
    @ApiModelProperty(example = "99999999999999", required = true, value = "CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.")
    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.
     **/
    private String cnpjDeclarante = null;

    @XmlElement(name = "contribuinte")
    @ApiModelProperty(example = "99999999999999", value = "CPF do contribuinte composto por 11 caracteres numéricos ou CNPJ do contribuinte composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.")
    /**
     * CPF do contribuinte composto por 11 caracteres numéricos ou CNPJ do contribuinte composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.
     **/
    private String contribuinte = null;

    @XmlElement(name = "manifestos")
    @ApiModelProperty(value = "Lista de manifestos.")
    @Valid
    /**
     * Lista de manifestos.
     **/
    private List<ManifestoSolicitacaoDarfDTO> manifestos = null;

    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como &#39;.&#39;, &#39;-&#39; e &#39;/&#39;.
     *
     * @return cnpjDeclarante
     **/
    @JsonProperty("cnpjDeclarante")
    @NotNull
    @Size(min = 1)
    public String getCnpjDeclarante() {
        return cnpjDeclarante;
    }

    public void setCnpjDeclarante(String cnpjDeclarante) {
        this.cnpjDeclarante = cnpjDeclarante;
    }

    public SolicitacaoDarfDTO cnpjDeclarante(String cnpjDeclarante) {
        this.cnpjDeclarante = cnpjDeclarante;
        return this;
    }

    /**
     * CPF do contribuinte composto por 11 caracteres numéricos ou CNPJ do contribuinte composto por 14 caracteres alfanuméricos. Não deve conter caracteres como &#39;.&#39;, &#39;-&#39; e &#39;/&#39;.
     *
     * @return contribuinte
     **/
    @JsonProperty("contribuinte")
    public String getContribuinte() {
        return contribuinte;
    }

    public void setContribuinte(String contribuinte) {
        this.contribuinte = contribuinte;
    }

    public SolicitacaoDarfDTO contribuinte(String contribuinte) {
        this.contribuinte = contribuinte;
        return this;
    }

    /**
     * Lista de manifestos.
     *
     * @return manifestos
     **/
    @JsonProperty("manifestos")
    public List<ManifestoSolicitacaoDarfDTO> getManifestos() {
        return manifestos;
    }

    public void setManifestos(List<ManifestoSolicitacaoDarfDTO> manifestos) {
        this.manifestos = manifestos;
    }

    public SolicitacaoDarfDTO manifestos(List<ManifestoSolicitacaoDarfDTO> manifestos) {
        this.manifestos = manifestos;
        return this;
    }

    public SolicitacaoDarfDTO addManifestosItem(ManifestoSolicitacaoDarfDTO manifestosItem) {
        this.manifestos.add(manifestosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SolicitacaoDarfDTO {\n" +
                "    cnpjDeclarante: " + toIndentedString(cnpjDeclarante) + "\n" +
                "    contribuinte: " + toIndentedString(contribuinte) + "\n" +
                "    manifestos: " + toIndentedString(manifestos) + "\n" +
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
