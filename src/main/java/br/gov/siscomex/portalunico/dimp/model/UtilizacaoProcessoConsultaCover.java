package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "UtilizacaoProcessoConsultaCover", propOrder =
        {"valores", "frete"
        })

@XmlRootElement(name = "UtilizacaoProcessoConsultaCover")
/**
 * Descreve a utilização de processos
 **/
@ApiModel(description = "Descreve a utilização de processos")
public class UtilizacaoProcessoConsultaCover {

    @XmlElement(name = "valores")
    @ApiModelProperty(value = "")
    @Valid
    private UtilizacaoProcessoValorCalculadoCover valores = null;

    @XmlElement(name = "frete")
    @ApiModelProperty(value = "")
    @Valid
    private UtilizacaoProcessoFreteConsultaCover frete = null;

    /**
     * Get valores
     *
     * @return valores
     **/
    @JsonProperty("valores")
    public UtilizacaoProcessoValorCalculadoCover getValores() {
        return valores;
    }

    public void setValores(UtilizacaoProcessoValorCalculadoCover valores) {
        this.valores = valores;
    }

    public UtilizacaoProcessoConsultaCover valores(UtilizacaoProcessoValorCalculadoCover valores) {
        this.valores = valores;
        return this;
    }

    /**
     * Get frete
     *
     * @return frete
     **/
    @JsonProperty("frete")
    public UtilizacaoProcessoFreteConsultaCover getFrete() {
        return frete;
    }

    public void setFrete(UtilizacaoProcessoFreteConsultaCover frete) {
        this.frete = frete;
    }

    public UtilizacaoProcessoConsultaCover frete(UtilizacaoProcessoFreteConsultaCover frete) {
        this.frete = frete;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class UtilizacaoProcessoConsultaCover {\n" +
                "    valores: " + toIndentedString(valores) + "\n" +
                "    frete: " + toIndentedString(frete) + "\n" +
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
