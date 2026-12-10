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
@XmlType(name = "DadosCancelamentoExternalDTO", propOrder =
        {"cpfResponsavel", "dataHoraCancelamento", "motivoCancelamento"
        })

@XmlRootElement(name = "DadosCancelamentoExternalDTO")
public class DadosCancelamentoExternalDTO {

    @XmlElement(name = "cpfResponsavel")
    @ApiModelProperty(value = "")
    private String cpfResponsavel = null;

    @XmlElement(name = "dataHoraCancelamento")
    @ApiModelProperty(value = "")
    private String dataHoraCancelamento = null;

    @XmlElement(name = "motivoCancelamento")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO motivoCancelamento = null;

    /**
     * Get cpfResponsavel
     *
     * @return cpfResponsavel
     **/
    @JsonProperty("cpfResponsavel")
    public String getCpfResponsavel() {
        return cpfResponsavel;
    }

    public void setCpfResponsavel(String cpfResponsavel) {
        this.cpfResponsavel = cpfResponsavel;
    }

    public DadosCancelamentoExternalDTO cpfResponsavel(String cpfResponsavel) {
        this.cpfResponsavel = cpfResponsavel;
        return this;
    }

    /**
     * Get dataHoraCancelamento
     *
     * @return dataHoraCancelamento
     **/
    @JsonProperty("dataHoraCancelamento")
    public String getDataHoraCancelamento() {
        return dataHoraCancelamento;
    }

    public void setDataHoraCancelamento(String dataHoraCancelamento) {
        this.dataHoraCancelamento = dataHoraCancelamento;
    }

    public DadosCancelamentoExternalDTO dataHoraCancelamento(String dataHoraCancelamento) {
        this.dataHoraCancelamento = dataHoraCancelamento;
        return this;
    }

    /**
     * Get motivoCancelamento
     *
     * @return motivoCancelamento
     **/
    @JsonProperty("motivoCancelamento")
    public CodigoDescricaoExternalDTO getMotivoCancelamento() {
        return motivoCancelamento;
    }

    public void setMotivoCancelamento(CodigoDescricaoExternalDTO motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
    }

    public DadosCancelamentoExternalDTO motivoCancelamento(CodigoDescricaoExternalDTO motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosCancelamentoExternalDTO {\n" +
                "    cpfResponsavel: " + toIndentedString(cpfResponsavel) + "\n" +
                "    dataHoraCancelamento: " + toIndentedString(dataHoraCancelamento) + "\n" +
                "    motivoCancelamento: " + toIndentedString(motivoCancelamento) + "\n" +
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
