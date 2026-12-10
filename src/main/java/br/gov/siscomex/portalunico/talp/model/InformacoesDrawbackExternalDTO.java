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
@XmlType(name = "InformacoesDrawbackExternalDTO", propOrder =
        {"agenciaSecex", "numeroAtoConcessorio", "modalidadeDrawback"
        })

@XmlRootElement(name = "InformacoesDrawbackExternalDTO")
public class InformacoesDrawbackExternalDTO {

    @XmlElement(name = "agenciaSecex")
    @ApiModelProperty(value = "")
    private String agenciaSecex = null;

    @XmlElement(name = "numeroAtoConcessorio")
    @ApiModelProperty(value = "")
    private String numeroAtoConcessorio = null;

    @XmlElement(name = "modalidadeDrawback")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO modalidadeDrawback = null;

    /**
     * Get agenciaSecex
     *
     * @return agenciaSecex
     **/
    @JsonProperty("agenciaSecex")
    public String getAgenciaSecex() {
        return agenciaSecex;
    }

    public void setAgenciaSecex(String agenciaSecex) {
        this.agenciaSecex = agenciaSecex;
    }

    public InformacoesDrawbackExternalDTO agenciaSecex(String agenciaSecex) {
        this.agenciaSecex = agenciaSecex;
        return this;
    }

    /**
     * Get numeroAtoConcessorio
     *
     * @return numeroAtoConcessorio
     **/
    @JsonProperty("numeroAtoConcessorio")
    public String getNumeroAtoConcessorio() {
        return numeroAtoConcessorio;
    }

    public void setNumeroAtoConcessorio(String numeroAtoConcessorio) {
        this.numeroAtoConcessorio = numeroAtoConcessorio;
    }

    public InformacoesDrawbackExternalDTO numeroAtoConcessorio(String numeroAtoConcessorio) {
        this.numeroAtoConcessorio = numeroAtoConcessorio;
        return this;
    }

    /**
     * Get modalidadeDrawback
     *
     * @return modalidadeDrawback
     **/
    @JsonProperty("modalidadeDrawback")
    public CodigoDescricaoExternalDTO getModalidadeDrawback() {
        return modalidadeDrawback;
    }

    public void setModalidadeDrawback(CodigoDescricaoExternalDTO modalidadeDrawback) {
        this.modalidadeDrawback = modalidadeDrawback;
    }

    public InformacoesDrawbackExternalDTO modalidadeDrawback(CodigoDescricaoExternalDTO modalidadeDrawback) {
        this.modalidadeDrawback = modalidadeDrawback;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class InformacoesDrawbackExternalDTO {\n" +
                "    agenciaSecex: " + toIndentedString(agenciaSecex) + "\n" +
                "    numeroAtoConcessorio: " + toIndentedString(numeroAtoConcessorio) + "\n" +
                "    modalidadeDrawback: " + toIndentedString(modalidadeDrawback) + "\n" +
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
