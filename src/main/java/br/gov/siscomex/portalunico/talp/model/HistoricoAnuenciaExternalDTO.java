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
@XmlType(name = "HistoricoAnuenciaExternalDTO", propOrder =
        {"situacao", "dataSituacao", "cpfAnuente", "diagnostico"
        })

@XmlRootElement(name = "HistoricoAnuenciaExternalDTO")
public class HistoricoAnuenciaExternalDTO {

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO situacao = null;

    @XmlElement(name = "dataSituacao")
    @ApiModelProperty(value = "")
    private String dataSituacao = null;

    @XmlElement(name = "cpfAnuente")
    @ApiModelProperty(value = "")
    private String cpfAnuente = null;

    @XmlElement(name = "diagnostico")
    @ApiModelProperty(value = "")
    private String diagnostico = null;

    /**
     * Get situacao
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public CodigoDescricaoExternalDTO getSituacao() {
        return situacao;
    }

    public void setSituacao(CodigoDescricaoExternalDTO situacao) {
        this.situacao = situacao;
    }

    public HistoricoAnuenciaExternalDTO situacao(CodigoDescricaoExternalDTO situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Get dataSituacao
     *
     * @return dataSituacao
     **/
    @JsonProperty("dataSituacao")
    public String getDataSituacao() {
        return dataSituacao;
    }

    public void setDataSituacao(String dataSituacao) {
        this.dataSituacao = dataSituacao;
    }

    public HistoricoAnuenciaExternalDTO dataSituacao(String dataSituacao) {
        this.dataSituacao = dataSituacao;
        return this;
    }

    /**
     * Get cpfAnuente
     *
     * @return cpfAnuente
     **/
    @JsonProperty("cpfAnuente")
    public String getCpfAnuente() {
        return cpfAnuente;
    }

    public void setCpfAnuente(String cpfAnuente) {
        this.cpfAnuente = cpfAnuente;
    }

    public HistoricoAnuenciaExternalDTO cpfAnuente(String cpfAnuente) {
        this.cpfAnuente = cpfAnuente;
        return this;
    }

    /**
     * Get diagnostico
     *
     * @return diagnostico
     **/
    @JsonProperty("diagnostico")
    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public HistoricoAnuenciaExternalDTO diagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class HistoricoAnuenciaExternalDTO {\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    dataSituacao: " + toIndentedString(dataSituacao) + "\n" +
                "    cpfAnuente: " + toIndentedString(cpfAnuente) + "\n" +
                "    diagnostico: " + toIndentedString(diagnostico) + "\n" +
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
