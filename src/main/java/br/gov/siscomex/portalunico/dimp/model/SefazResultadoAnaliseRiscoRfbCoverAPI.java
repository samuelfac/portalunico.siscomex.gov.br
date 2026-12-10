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
@XmlType(name = "SefazResultadoAnaliseRiscoRfbCoverAPI", propOrder =
        {"orgao", "resultado"
        })

@XmlRootElement(name = "SefazResultadoAnaliseRiscoRfbCoverAPI")
/**
 * Resultado da análise de risco da RFB
 **/
@ApiModel(description = "Resultado da análise de risco da RFB")
public class SefazResultadoAnaliseRiscoRfbCoverAPI {

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "RECEITA", value = "Sigla do órgão")
    /**
     * Sigla do órgão
     **/
    private String orgao = null;

    @XmlElement(name = "resultado")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio resultado = null;

    /**
     * Sigla do órgão
     *
     * @return orgao
     **/
    @JsonProperty("orgao")
    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public SefazResultadoAnaliseRiscoRfbCoverAPI orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Get resultado
     *
     * @return resultado
     **/
    @JsonProperty("resultado")
    public ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio getResultado() {
        return resultado;
    }

    public void setResultado(ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio resultado) {
        this.resultado = resultado;
    }

    public SefazResultadoAnaliseRiscoRfbCoverAPI resultado(ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio resultado) {
        this.resultado = resultado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazResultadoAnaliseRiscoRfbCoverAPI {\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    resultado: " + toIndentedString(resultado) + "\n" +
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
