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
@XmlType(name = "SefazResultadoAnaliseRiscoAnuenteCoverAPI", propOrder =
        {"orgao", "resultado"
        })

@XmlRootElement(name = "SefazResultadoAnaliseRiscoAnuenteCoverAPI")
/**
 * Resultado da análise de risco do anuente
 **/
@ApiModel(description = "Resultado da análise de risco do anuente")
public class SefazResultadoAnaliseRiscoAnuenteCoverAPI {

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "ANVISA", value = "Sigla do órgão anuente")
    /**
     * Sigla do órgão anuente
     **/
    private String orgao = null;

    @XmlElement(name = "resultado")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoDaAnliseDeRiscoDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio resultado = null;

    /**
     * Sigla do órgão anuente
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

    public SefazResultadoAnaliseRiscoAnuenteCoverAPI orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Get resultado
     *
     * @return resultado
     **/
    @JsonProperty("resultado")
    public ResultadoDaAnliseDeRiscoDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio getResultado() {
        return resultado;
    }

    public void setResultado(ResultadoDaAnliseDeRiscoDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio resultado) {
        this.resultado = resultado;
    }

    public SefazResultadoAnaliseRiscoAnuenteCoverAPI resultado(ResultadoDaAnliseDeRiscoDoAnuenteObjetoCompostoPelosAtributosCdigoEDescrio resultado) {
        this.resultado = resultado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazResultadoAnaliseRiscoAnuenteCoverAPI {\n" +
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
