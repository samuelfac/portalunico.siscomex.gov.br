package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RetornoProcessamentoSelecaoRemessaRemessasDTO", propOrder =
        {"numeroRemessa", "novaSituacaoRemessa", "idOrgaoResponsavelSelecao"
        })

@XmlRootElement(name = "RetornoProcessamentoSelecaoRemessaRemessasDTO")
public class RetornoProcessamentoSelecaoRemessaRemessasDTO {

    @XmlElement(name = "numeroRemessa", required = true)
    @ApiModelProperty(required = true, value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "novaSituacaoRemessa", required = true)
    @ApiModelProperty(required = true, value = "Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.")
    /**
     * Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.
     **/
    private String novaSituacaoRemessa = null;

    @XmlElement(name = "idOrgaoResponsavelSelecao", required = true)
    @ApiModelProperty(required = true, value = "Identificação do órgão responsável pela seleção para fiscalização.")
    /**
     * Identificação do órgão responsável pela seleção para fiscalização.
     **/
    private String idOrgaoResponsavelSelecao = null;

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    @NotNull
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public RetornoProcessamentoSelecaoRemessaRemessasDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.
     *
     * @return novaSituacaoRemessa
     **/
    @JsonProperty("novaSituacaoRemessa")
    @NotNull
    public String getNovaSituacaoRemessa() {
        return novaSituacaoRemessa;
    }

    public void setNovaSituacaoRemessa(String novaSituacaoRemessa) {
        this.novaSituacaoRemessa = novaSituacaoRemessa;
    }

    public RetornoProcessamentoSelecaoRemessaRemessasDTO novaSituacaoRemessa(String novaSituacaoRemessa) {
        this.novaSituacaoRemessa = novaSituacaoRemessa;
        return this;
    }

    /**
     * Identificação do órgão responsável pela seleção para fiscalização.
     *
     * @return idOrgaoResponsavelSelecao
     **/
    @JsonProperty("idOrgaoResponsavelSelecao")
    @NotNull
    public String getIdOrgaoResponsavelSelecao() {
        return idOrgaoResponsavelSelecao;
    }

    public void setIdOrgaoResponsavelSelecao(String idOrgaoResponsavelSelecao) {
        this.idOrgaoResponsavelSelecao = idOrgaoResponsavelSelecao;
    }

    public RetornoProcessamentoSelecaoRemessaRemessasDTO idOrgaoResponsavelSelecao(String idOrgaoResponsavelSelecao) {
        this.idOrgaoResponsavelSelecao = idOrgaoResponsavelSelecao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RetornoProcessamentoSelecaoRemessaRemessasDTO {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    novaSituacaoRemessa: " + toIndentedString(novaSituacaoRemessa) + "\n" +
                "    idOrgaoResponsavelSelecao: " + toIndentedString(idOrgaoResponsavelSelecao) + "\n" +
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
