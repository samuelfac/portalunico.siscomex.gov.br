package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TributoAplicadoConsultaDepositarioCover", propOrder =
        {"tributo", "regime", "fundamento", "indicadorTarifacaoAnac"
        })

@XmlRootElement(name = "TributoAplicadoConsultaDepositarioCover")
/**
 * Lista de Tributos.<br>Origem: Sistema Tratamento Tributário - https://api-docs.portalunico.siscomex.gov.br/
 **/
@ApiModel(description = "Lista de Tributos.<br>Origem: Sistema Tratamento Tributário - https://api-docs.portalunico.siscomex.gov.br/")
public class TributoAplicadoConsultaDepositarioCover {

    @XmlElement(name = "tributo", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private TributoCover tributo = null;

    @XmlElement(name = "regime", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private RegimeCover regime = null;

    @XmlElement(name = "fundamento", required = true)
    @ApiModelProperty(required = true, value = "")
    @Valid
    private FundamentoCover fundamento = null;

    @XmlElement(name = "indicadorTarifacaoAnac", required = true)
    @ApiModelProperty(required = true, value = "Indicador de tarifação especial para a ANAC, referente ao fundamento legal.")
    /**
     * Indicador de tarifação especial para a ANAC, referente ao fundamento legal.
     **/
    private Boolean indicadorTarifacaoAnac = null;

    /**
     * Get tributo
     *
     * @return tributo
     **/
    @JsonProperty("tributo")
    @NotNull
    public TributoCover getTributo() {
        return tributo;
    }

    public void setTributo(TributoCover tributo) {
        this.tributo = tributo;
    }

    public TributoAplicadoConsultaDepositarioCover tributo(TributoCover tributo) {
        this.tributo = tributo;
        return this;
    }

    /**
     * Get regime
     *
     * @return regime
     **/
    @JsonProperty("regime")
    @NotNull
    public RegimeCover getRegime() {
        return regime;
    }

    public void setRegime(RegimeCover regime) {
        this.regime = regime;
    }

    public TributoAplicadoConsultaDepositarioCover regime(RegimeCover regime) {
        this.regime = regime;
        return this;
    }

    /**
     * Get fundamento
     *
     * @return fundamento
     **/
    @JsonProperty("fundamento")
    @NotNull
    public FundamentoCover getFundamento() {
        return fundamento;
    }

    public void setFundamento(FundamentoCover fundamento) {
        this.fundamento = fundamento;
    }

    public TributoAplicadoConsultaDepositarioCover fundamento(FundamentoCover fundamento) {
        this.fundamento = fundamento;
        return this;
    }

    /**
     * Indicador de tarifação especial para a ANAC, referente ao fundamento legal.
     *
     * @return indicadorTarifacaoAnac
     **/
    @JsonProperty("indicadorTarifacaoAnac")
    @NotNull
    public Boolean isisIndicadorTarifacaoAnac() {
        return indicadorTarifacaoAnac;
    }

    public void setIndicadorTarifacaoAnac(Boolean indicadorTarifacaoAnac) {
        this.indicadorTarifacaoAnac = indicadorTarifacaoAnac;
    }

    public TributoAplicadoConsultaDepositarioCover indicadorTarifacaoAnac(Boolean indicadorTarifacaoAnac) {
        this.indicadorTarifacaoAnac = indicadorTarifacaoAnac;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class TributoAplicadoConsultaDepositarioCover {\n" +
                "    tributo: " + toIndentedString(tributo) + "\n" +
                "    regime: " + toIndentedString(regime) + "\n" +
                "    fundamento: " + toIndentedString(fundamento) + "\n" +
                "    indicadorTarifacaoAnac: " + toIndentedString(indicadorTarifacaoAnac) + "\n" +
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
