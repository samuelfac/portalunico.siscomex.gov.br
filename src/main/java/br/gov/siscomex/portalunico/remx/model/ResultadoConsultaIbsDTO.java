package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoConsultaIbsDTO", propOrder =
        {"valorIBSMunicipal", "valorIBSEstadual"
        })

@XmlRootElement(name = "ResultadoConsultaIbsDTO")
public class ResultadoConsultaIbsDTO {

    @XmlElement(name = "valorIBSMunicipal")
    @ApiModelProperty(value = "Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSMunicipal = null;

    @XmlElement(name = "valorIBSEstadual")
    @ApiModelProperty(value = "Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSEstadual = null;

    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSMunicipal
     **/
    @JsonProperty("valorIBSMunicipal")
    public BigDecimal getValorIBSMunicipal() {
        return valorIBSMunicipal;
    }

    public void setValorIBSMunicipal(BigDecimal valorIBSMunicipal) {
        this.valorIBSMunicipal = valorIBSMunicipal;
    }

    public ResultadoConsultaIbsDTO valorIBSMunicipal(BigDecimal valorIBSMunicipal) {
        this.valorIBSMunicipal = valorIBSMunicipal;
        return this;
    }

    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSEstadual
     **/
    @JsonProperty("valorIBSEstadual")
    public BigDecimal getValorIBSEstadual() {
        return valorIBSEstadual;
    }

    public void setValorIBSEstadual(BigDecimal valorIBSEstadual) {
        this.valorIBSEstadual = valorIBSEstadual;
    }

    public ResultadoConsultaIbsDTO valorIBSEstadual(BigDecimal valorIBSEstadual) {
        this.valorIBSEstadual = valorIBSEstadual;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaIbsDTO {\n" +
                "    valorIBSMunicipal: " + toIndentedString(valorIBSMunicipal) + "\n" +
                "    valorIBSEstadual: " + toIndentedString(valorIBSEstadual) + "\n" +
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
