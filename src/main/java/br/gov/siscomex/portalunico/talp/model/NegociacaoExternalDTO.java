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
@XmlType(name = "NegociacaoExternalDTO", propOrder =
        {"regimeTributacao", "acordoTarifario", "coberturaCambial"
        })

@XmlRootElement(name = "NegociacaoExternalDTO")
public class NegociacaoExternalDTO {

    @XmlElement(name = "regimeTributacao")
    @ApiModelProperty(value = "")
    @Valid
    private RegimeTributacaoExternalDTO regimeTributacao = null;

    @XmlElement(name = "acordoTarifario")
    @ApiModelProperty(value = "")
    @Valid
    private AcordoTarifarioExternalDTO acordoTarifario = null;

    @XmlElement(name = "coberturaCambial")
    @ApiModelProperty(value = "")
    @Valid
    private CoberturaCambialExternalDTO coberturaCambial = null;

    /**
     * Get regimeTributacao
     *
     * @return regimeTributacao
     **/
    @JsonProperty("regimeTributacao")
    public RegimeTributacaoExternalDTO getRegimeTributacao() {
        return regimeTributacao;
    }

    public void setRegimeTributacao(RegimeTributacaoExternalDTO regimeTributacao) {
        this.regimeTributacao = regimeTributacao;
    }

    public NegociacaoExternalDTO regimeTributacao(RegimeTributacaoExternalDTO regimeTributacao) {
        this.regimeTributacao = regimeTributacao;
        return this;
    }

    /**
     * Get acordoTarifario
     *
     * @return acordoTarifario
     **/
    @JsonProperty("acordoTarifario")
    public AcordoTarifarioExternalDTO getAcordoTarifario() {
        return acordoTarifario;
    }

    public void setAcordoTarifario(AcordoTarifarioExternalDTO acordoTarifario) {
        this.acordoTarifario = acordoTarifario;
    }

    public NegociacaoExternalDTO acordoTarifario(AcordoTarifarioExternalDTO acordoTarifario) {
        this.acordoTarifario = acordoTarifario;
        return this;
    }

    /**
     * Get coberturaCambial
     *
     * @return coberturaCambial
     **/
    @JsonProperty("coberturaCambial")
    public CoberturaCambialExternalDTO getCoberturaCambial() {
        return coberturaCambial;
    }

    public void setCoberturaCambial(CoberturaCambialExternalDTO coberturaCambial) {
        this.coberturaCambial = coberturaCambial;
    }

    public NegociacaoExternalDTO coberturaCambial(CoberturaCambialExternalDTO coberturaCambial) {
        this.coberturaCambial = coberturaCambial;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class NegociacaoExternalDTO {\n" +
                "    regimeTributacao: " + toIndentedString(regimeTributacao) + "\n" +
                "    acordoTarifario: " + toIndentedString(acordoTarifario) + "\n" +
                "    coberturaCambial: " + toIndentedString(coberturaCambial) + "\n" +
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
