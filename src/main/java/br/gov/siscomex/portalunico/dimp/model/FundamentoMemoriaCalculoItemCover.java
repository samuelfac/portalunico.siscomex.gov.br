package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FundamentoMemoriaCalculoItemCover", propOrder =
        {"cclassTrib", "regime", "fundamento", "tipoUso", "cst"
        })

@XmlRootElement(name = "FundamentoMemoriaCalculoItemCover")
/**
 * Fundamentos da memória de cálculo do tributo.
 **/
@ApiModel(description = "Fundamentos da memória de cálculo do tributo.")
public class FundamentoMemoriaCalculoItemCover {

    @XmlElement(name = "cclassTrib")
    @ApiModelProperty(value = "")
    private String cclassTrib = null;

    @XmlElement(name = "regime")
    @ApiModelProperty(example = "1", value = "Código do regime tributário.<br>Dominio: Regimes tributários existentes no sistema Tratamento Tributário.")
    /**
     * Código do regime tributário.<br>Dominio: Regimes tributários existentes no sistema Tratamento Tributário.
     **/
    private Integer regime = null;

    @XmlElement(name = "fundamento", required = true)
    @ApiModelProperty(example = "1001", required = true, value = "Código do fundamento legal do regime tributário de importação utilizado na declaração.<br>Dominio: Fundamentos legais existentes no sistema Tratamento Tributário.")
    /**
     * Código do fundamento legal do regime tributário de importação utilizado na declaração.<br>Dominio: Fundamentos legais existentes no sistema Tratamento Tributário.
     **/
    private Integer fundamento = null;

    @XmlElement(name = "tipoUso")
    @ApiModelProperty(example = "N", value = "Tipo de uso.<br>Domínio:<br>N - Normal,<br>O - Opcional,<br>T - Teto")
    /**
     * Tipo de uso.<br>Domínio:<br>N - Normal,<br>O - Opcional,<br>T - Teto
     **/
    private String tipoUso = null;

    @XmlElement(name = "cst")
    @ApiModelProperty(value = "Código do CST (Código de Situação Tributária) <br>Formato: Inteiro, com até 3 dígitos permitindo zeros à esquerda. ")
    /**
     * Código do CST (Código de Situação Tributária) <br>Formato: Inteiro, com até 3 dígitos permitindo zeros à esquerda.
     **/
    private Integer cst = null;

    /**
     * Get cclassTrib
     *
     * @return cclassTrib
     **/
    @JsonProperty("cclassTrib")
    public String getCclassTrib() {
        return cclassTrib;
    }

    public void setCclassTrib(String cclassTrib) {
        this.cclassTrib = cclassTrib;
    }

    public FundamentoMemoriaCalculoItemCover cclassTrib(String cclassTrib) {
        this.cclassTrib = cclassTrib;
        return this;
    }

    /**
     * Código do regime tributário.&lt;br&gt;Dominio: Regimes tributários existentes no sistema Tratamento Tributário.
     *
     * @return regime
     **/
    @JsonProperty("regime")
    public Integer getRegime() {
        return regime;
    }

    public void setRegime(Integer regime) {
        this.regime = regime;
    }

    public FundamentoMemoriaCalculoItemCover regime(Integer regime) {
        this.regime = regime;
        return this;
    }

    /**
     * Código do fundamento legal do regime tributário de importação utilizado na declaração.&lt;br&gt;Dominio: Fundamentos legais existentes no sistema Tratamento Tributário.
     *
     * @return fundamento
     **/
    @JsonProperty("fundamento")
    @NotNull
    public Integer getFundamento() {
        return fundamento;
    }

    public void setFundamento(Integer fundamento) {
        this.fundamento = fundamento;
    }

    public FundamentoMemoriaCalculoItemCover fundamento(Integer fundamento) {
        this.fundamento = fundamento;
        return this;
    }

    /**
     * Tipo de uso.&lt;br&gt;Domínio:&lt;br&gt;N - Normal,&lt;br&gt;O - Opcional,&lt;br&gt;T - Teto
     *
     * @return tipoUso
     **/
    @JsonProperty("tipoUso")
    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        this.tipoUso = tipoUso;
    }

    public FundamentoMemoriaCalculoItemCover tipoUso(String tipoUso) {
        this.tipoUso = tipoUso;
        return this;
    }

    /**
     * Código do CST (Código de Situação Tributária) &lt;br&gt;Formato: Inteiro, com até 3 dígitos permitindo zeros à esquerda.
     *
     * @return cst
     **/
    @JsonProperty("cst")
    public Integer getCst() {
        return cst;
    }

    public void setCst(Integer cst) {
        this.cst = cst;
    }

    public FundamentoMemoriaCalculoItemCover cst(Integer cst) {
        this.cst = cst;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class FundamentoMemoriaCalculoItemCover {\n" +
                "    cclassTrib: " + toIndentedString(cclassTrib) + "\n" +
                "    regime: " + toIndentedString(regime) + "\n" +
                "    fundamento: " + toIndentedString(fundamento) + "\n" +
                "    tipoUso: " + toIndentedString(tipoUso) + "\n" +
                "    cst: " + toIndentedString(cst) + "\n" +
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
