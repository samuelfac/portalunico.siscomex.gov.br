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
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazResultadoAnaliseRiscoCoverAPI", propOrder =
        {"canalConsolidado", "resultadoRFB", "resultadoAnuente"
        })

@XmlRootElement(name = "SefazResultadoAnaliseRiscoCoverAPI")
/**
 * Resultado da análise de risco
 **/
@ApiModel(description = "Resultado da análise de risco")
public class SefazResultadoAnaliseRiscoCoverAPI {

    @XmlElement(name = "canalConsolidado")
    @ApiModelProperty(value = "")
    @Valid
    private CanalDaDeclaraoObjetoCompostoPelosAtributosCdigoEDescrio canalConsolidado = null;

    @XmlElement(name = "resultadoRFB")
    @ApiModelProperty(value = "Resultado da análise de risco da RFB")
    @Valid
    /**
     * Resultado da análise de risco da RFB
     **/
    private List<SefazResultadoAnaliseRiscoRfbCoverAPI> resultadoRFB = null;

    @XmlElement(name = "resultadoAnuente")
    @ApiModelProperty(value = "Resultado da análise de risco dos órgãos anuentes")
    @Valid
    /**
     * Resultado da análise de risco dos órgãos anuentes
     **/
    private List<SefazResultadoAnaliseRiscoAnuenteCoverAPI> resultadoAnuente = null;

    /**
     * Get canalConsolidado
     *
     * @return canalConsolidado
     **/
    @JsonProperty("canalConsolidado")
    public CanalDaDeclaraoObjetoCompostoPelosAtributosCdigoEDescrio getCanalConsolidado() {
        return canalConsolidado;
    }

    public void setCanalConsolidado(CanalDaDeclaraoObjetoCompostoPelosAtributosCdigoEDescrio canalConsolidado) {
        this.canalConsolidado = canalConsolidado;
    }

    public SefazResultadoAnaliseRiscoCoverAPI canalConsolidado(CanalDaDeclaraoObjetoCompostoPelosAtributosCdigoEDescrio canalConsolidado) {
        this.canalConsolidado = canalConsolidado;
        return this;
    }

    /**
     * Resultado da análise de risco da RFB
     *
     * @return resultadoRFB
     **/
    @JsonProperty("resultadoRFB")
    public List<SefazResultadoAnaliseRiscoRfbCoverAPI> getResultadoRFB() {
        return resultadoRFB;
    }

    public void setResultadoRFB(List<SefazResultadoAnaliseRiscoRfbCoverAPI> resultadoRFB) {
        this.resultadoRFB = resultadoRFB;
    }

    public SefazResultadoAnaliseRiscoCoverAPI resultadoRFB(List<SefazResultadoAnaliseRiscoRfbCoverAPI> resultadoRFB) {
        this.resultadoRFB = resultadoRFB;
        return this;
    }

    public SefazResultadoAnaliseRiscoCoverAPI addResultadoRFBItem(SefazResultadoAnaliseRiscoRfbCoverAPI resultadoRFBItem) {
        this.resultadoRFB.add(resultadoRFBItem);
        return this;
    }

    /**
     * Resultado da análise de risco dos órgãos anuentes
     *
     * @return resultadoAnuente
     **/
    @JsonProperty("resultadoAnuente")
    public List<SefazResultadoAnaliseRiscoAnuenteCoverAPI> getResultadoAnuente() {
        return resultadoAnuente;
    }

    public void setResultadoAnuente(List<SefazResultadoAnaliseRiscoAnuenteCoverAPI> resultadoAnuente) {
        this.resultadoAnuente = resultadoAnuente;
    }

    public SefazResultadoAnaliseRiscoCoverAPI resultadoAnuente(List<SefazResultadoAnaliseRiscoAnuenteCoverAPI> resultadoAnuente) {
        this.resultadoAnuente = resultadoAnuente;
        return this;
    }

    public SefazResultadoAnaliseRiscoCoverAPI addResultadoAnuenteItem(SefazResultadoAnaliseRiscoAnuenteCoverAPI resultadoAnuenteItem) {
        this.resultadoAnuente.add(resultadoAnuenteItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazResultadoAnaliseRiscoCoverAPI {\n" +
                "    canalConsolidado: " + toIndentedString(canalConsolidado) + "\n" +
                "    resultadoRFB: " + toIndentedString(resultadoRFB) + "\n" +
                "    resultadoAnuente: " + toIndentedString(resultadoAnuente) + "\n" +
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
