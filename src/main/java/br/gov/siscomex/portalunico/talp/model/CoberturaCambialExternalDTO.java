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
@XmlType(name = "CoberturaCambialExternalDTO", propOrder =
        {"tipoCobertura", "motivoAusenciaCoberturaCambial", "modalidadePagamento", "quantidadeDiasLimitePagamento", "instituicaoFinanceira"
        })

@XmlRootElement(name = "CoberturaCambialExternalDTO")
public class CoberturaCambialExternalDTO {

    @XmlElement(name = "tipoCobertura")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO tipoCobertura = null;

    @XmlElement(name = "motivoAusenciaCoberturaCambial")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO motivoAusenciaCoberturaCambial = null;

    @XmlElement(name = "modalidadePagamento")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO modalidadePagamento = null;

    @XmlElement(name = "quantidadeDiasLimitePagamento")
    @ApiModelProperty(value = "")
    private Integer quantidadeDiasLimitePagamento = null;

    @XmlElement(name = "instituicaoFinanceira")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO instituicaoFinanceira = null;

    /**
     * Get tipoCobertura
     *
     * @return tipoCobertura
     **/
    @JsonProperty("tipoCobertura")
    public CodigoDescricaoExternalDTO getTipoCobertura() {
        return tipoCobertura;
    }

    public void setTipoCobertura(CodigoDescricaoExternalDTO tipoCobertura) {
        this.tipoCobertura = tipoCobertura;
    }

    public CoberturaCambialExternalDTO tipoCobertura(CodigoDescricaoExternalDTO tipoCobertura) {
        this.tipoCobertura = tipoCobertura;
        return this;
    }

    /**
     * Get motivoAusenciaCoberturaCambial
     *
     * @return motivoAusenciaCoberturaCambial
     **/
    @JsonProperty("motivoAusenciaCoberturaCambial")
    public CodigoDescricaoExternalDTO getMotivoAusenciaCoberturaCambial() {
        return motivoAusenciaCoberturaCambial;
    }

    public void setMotivoAusenciaCoberturaCambial(CodigoDescricaoExternalDTO motivoAusenciaCoberturaCambial) {
        this.motivoAusenciaCoberturaCambial = motivoAusenciaCoberturaCambial;
    }

    public CoberturaCambialExternalDTO motivoAusenciaCoberturaCambial(CodigoDescricaoExternalDTO motivoAusenciaCoberturaCambial) {
        this.motivoAusenciaCoberturaCambial = motivoAusenciaCoberturaCambial;
        return this;
    }

    /**
     * Get modalidadePagamento
     *
     * @return modalidadePagamento
     **/
    @JsonProperty("modalidadePagamento")
    public CodigoDescricaoExternalDTO getModalidadePagamento() {
        return modalidadePagamento;
    }

    public void setModalidadePagamento(CodigoDescricaoExternalDTO modalidadePagamento) {
        this.modalidadePagamento = modalidadePagamento;
    }

    public CoberturaCambialExternalDTO modalidadePagamento(CodigoDescricaoExternalDTO modalidadePagamento) {
        this.modalidadePagamento = modalidadePagamento;
        return this;
    }

    /**
     * Get quantidadeDiasLimitePagamento
     *
     * @return quantidadeDiasLimitePagamento
     **/
    @JsonProperty("quantidadeDiasLimitePagamento")
    public Integer getQuantidadeDiasLimitePagamento() {
        return quantidadeDiasLimitePagamento;
    }

    public void setQuantidadeDiasLimitePagamento(Integer quantidadeDiasLimitePagamento) {
        this.quantidadeDiasLimitePagamento = quantidadeDiasLimitePagamento;
    }

    public CoberturaCambialExternalDTO quantidadeDiasLimitePagamento(Integer quantidadeDiasLimitePagamento) {
        this.quantidadeDiasLimitePagamento = quantidadeDiasLimitePagamento;
        return this;
    }

    /**
     * Get instituicaoFinanceira
     *
     * @return instituicaoFinanceira
     **/
    @JsonProperty("instituicaoFinanceira")
    public CodigoDescricaoExternalDTO getInstituicaoFinanceira() {
        return instituicaoFinanceira;
    }

    public void setInstituicaoFinanceira(CodigoDescricaoExternalDTO instituicaoFinanceira) {
        this.instituicaoFinanceira = instituicaoFinanceira;
    }

    public CoberturaCambialExternalDTO instituicaoFinanceira(CodigoDescricaoExternalDTO instituicaoFinanceira) {
        this.instituicaoFinanceira = instituicaoFinanceira;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CoberturaCambialExternalDTO {\n" +
                "    tipoCobertura: " + toIndentedString(tipoCobertura) + "\n" +
                "    motivoAusenciaCoberturaCambial: " + toIndentedString(motivoAusenciaCoberturaCambial) + "\n" +
                "    modalidadePagamento: " + toIndentedString(modalidadePagamento) + "\n" +
                "    quantidadeDiasLimitePagamento: " + toIndentedString(quantidadeDiasLimitePagamento) + "\n" +
                "    instituicaoFinanceira: " + toIndentedString(instituicaoFinanceira) + "\n" +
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
