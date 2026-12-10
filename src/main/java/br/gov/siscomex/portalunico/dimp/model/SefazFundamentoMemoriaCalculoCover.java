package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazFundamentoMemoriaCalculoCover", propOrder =
        {"regime", "fundamentoLegal", "tipoUso", "cst", "getcClassTrib"
        })

@XmlRootElement(name = "SefazFundamentoMemoriaCalculoCover")
/**
 * Informações de fundamento legal aplicadas na memória de cálculo do tributo
 **/
@ApiModel(description = "Informações de fundamento legal aplicadas na memória de cálculo do tributo")
public class SefazFundamentoMemoriaCalculoCover {

    @XmlElement(name = "regime")
    @ApiModelProperty(example = "1", value = "Regime tributário da operação.Código do regime tributário.<br>Dominio: Regimes tributários existentes no sistema Tratamento Tributário")
    /**
     * Regime tributário da operação.Código do regime tributário.<br>Dominio: Regimes tributários existentes no sistema Tratamento Tributário
     **/
    private String regime = null;

    @XmlElement(name = "fundamentoLegal")
    @ApiModelProperty(example = "1001", value = "Fundamento legal do regime tributário de importação.Código do fundamento legal do regime tributário de importação utilizado na declaração<br>Dominio: Fundamentos legais existentes no sistema Tratamento Tributário")
    /**
     * Fundamento legal do regime tributário de importação.Código do fundamento legal do regime tributário de importação utilizado na declaração<br>Dominio: Fundamentos legais existentes no sistema Tratamento Tributário
     **/
    private String fundamentoLegal = null;

    @XmlElement(name = "tipoUso")
    @ApiModelProperty(value = "Tipo de uso.<br>Dominio:<br>N - Normal,<br>O - Opcional,<br>T - Teto")
    /**
     * Tipo de uso.<br>Dominio:<br>N - Normal,<br>O - Opcional,<br>T - Teto
     **/
    private String tipoUso = null;

    @XmlElement(name = "cst")
    @ApiModelProperty(example = "001", value = "Código do CST (Código de Situação Tributária) <br>Formato: Inteiro, com até 3 dígitos permitindo zeros à esquerda. ")
    /**
     * Código do CST (Código de Situação Tributária) <br>Formato: Inteiro, com até 3 dígitos permitindo zeros à esquerda.
     **/
    private String cst = null;

    @XmlElement(name = "getcClassTrib")
    @ApiModelProperty(example = "000001", value = "Código de Classificação Tributária<br>Formato: Inteiro, com até 6 dígitos permitindo zeros à esquerda. ")
    /**
     * Código de Classificação Tributária<br>Formato: Inteiro, com até 6 dígitos permitindo zeros à esquerda.
     **/
    private String getcClassTrib = null;

    /**
     * Regime tributário da operação.Código do regime tributário.&lt;br&gt;Dominio: Regimes tributários existentes no sistema Tratamento Tributário
     *
     * @return regime
     **/
    @JsonProperty("regime")
    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }

    public SefazFundamentoMemoriaCalculoCover regime(String regime) {
        this.regime = regime;
        return this;
    }

    /**
     * Fundamento legal do regime tributário de importação.Código do fundamento legal do regime tributário de importação utilizado na declaração&lt;br&gt;Dominio: Fundamentos legais existentes no sistema Tratamento Tributário
     *
     * @return fundamentoLegal
     **/
    @JsonProperty("fundamentoLegal")
    public String getFundamentoLegal() {
        return fundamentoLegal;
    }

    public void setFundamentoLegal(String fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
    }

    public SefazFundamentoMemoriaCalculoCover fundamentoLegal(String fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
        return this;
    }

    /**
     * Tipo de uso.&lt;br&gt;Dominio:&lt;br&gt;N - Normal,&lt;br&gt;O - Opcional,&lt;br&gt;T - Teto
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

    public SefazFundamentoMemoriaCalculoCover tipoUso(String tipoUso) {
        this.tipoUso = tipoUso;
        return this;
    }

    /**
     * Código do CST (Código de Situação Tributária) &lt;br&gt;Formato: Inteiro, com até 3 dígitos permitindo zeros à esquerda.
     *
     * @return cst
     **/
    @JsonProperty("cst")
    public String getCst() {
        return cst;
    }

    public void setCst(String cst) {
        this.cst = cst;
    }

    public SefazFundamentoMemoriaCalculoCover cst(String cst) {
        this.cst = cst;
        return this;
    }

    /**
     * Código de Classificação Tributária&lt;br&gt;Formato: Inteiro, com até 6 dígitos permitindo zeros à esquerda.
     *
     * @return getcClassTrib
     **/
    @JsonProperty("getcClassTrib")
    public String getGetcClassTrib() {
        return getcClassTrib;
    }

    public void setGetcClassTrib(String getcClassTrib) {
        this.getcClassTrib = getcClassTrib;
    }

    public SefazFundamentoMemoriaCalculoCover getcClassTrib(String getcClassTrib) {
        this.getcClassTrib = getcClassTrib;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazFundamentoMemoriaCalculoCover {\n" +
                "    regime: " + toIndentedString(regime) + "\n" +
                "    fundamentoLegal: " + toIndentedString(fundamentoLegal) + "\n" +
                "    tipoUso: " + toIndentedString(tipoUso) + "\n" +
                "    cst: " + toIndentedString(cst) + "\n" +
                "    getcClassTrib: " + toIndentedString(getcClassTrib) + "\n" +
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
