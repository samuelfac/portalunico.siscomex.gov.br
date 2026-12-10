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
@XmlType(name = "AnuenciaAutomatizadaExternalDTO", propOrder =
        {"numeroFiltro", "situacaoAgendamento", "dataAgendamento"
        })

@XmlRootElement(name = "AnuenciaAutomatizadaExternalDTO")
public class AnuenciaAutomatizadaExternalDTO {

    @XmlElement(name = "numeroFiltro")
    @ApiModelProperty(value = "")
    private String numeroFiltro = null;

    @XmlElement(name = "situacaoAgendamento")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO situacaoAgendamento = null;

    @XmlElement(name = "dataAgendamento")
    @ApiModelProperty(value = "")
    private String dataAgendamento = null;

    /**
     * Get numeroFiltro
     *
     * @return numeroFiltro
     **/
    @JsonProperty("numeroFiltro")
    public String getNumeroFiltro() {
        return numeroFiltro;
    }

    public void setNumeroFiltro(String numeroFiltro) {
        this.numeroFiltro = numeroFiltro;
    }

    public AnuenciaAutomatizadaExternalDTO numeroFiltro(String numeroFiltro) {
        this.numeroFiltro = numeroFiltro;
        return this;
    }

    /**
     * Get situacaoAgendamento
     *
     * @return situacaoAgendamento
     **/
    @JsonProperty("situacaoAgendamento")
    public CodigoDescricaoExternalDTO getSituacaoAgendamento() {
        return situacaoAgendamento;
    }

    public void setSituacaoAgendamento(CodigoDescricaoExternalDTO situacaoAgendamento) {
        this.situacaoAgendamento = situacaoAgendamento;
    }

    public AnuenciaAutomatizadaExternalDTO situacaoAgendamento(CodigoDescricaoExternalDTO situacaoAgendamento) {
        this.situacaoAgendamento = situacaoAgendamento;
        return this;
    }

    /**
     * Get dataAgendamento
     *
     * @return dataAgendamento
     **/
    @JsonProperty("dataAgendamento")
    public String getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(String dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public AnuenciaAutomatizadaExternalDTO dataAgendamento(String dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class AnuenciaAutomatizadaExternalDTO {\n" +
                "    numeroFiltro: " + toIndentedString(numeroFiltro) + "\n" +
                "    situacaoAgendamento: " + toIndentedString(situacaoAgendamento) + "\n" +
                "    dataAgendamento: " + toIndentedString(dataAgendamento) + "\n" +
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
