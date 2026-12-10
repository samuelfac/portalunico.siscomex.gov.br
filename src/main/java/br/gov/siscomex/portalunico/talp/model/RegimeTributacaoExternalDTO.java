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
@XmlType(name = "RegimeTributacaoExternalDTO", propOrder =
        {"regime", "fundamentoLegal"
        })

@XmlRootElement(name = "RegimeTributacaoExternalDTO")
public class RegimeTributacaoExternalDTO {

    @XmlElement(name = "regime")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO regime = null;

    @XmlElement(name = "fundamentoLegal")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO fundamentoLegal = null;

    /**
     * Get regime
     *
     * @return regime
     **/
    @JsonProperty("regime")
    public CodigoDescricaoExternalDTO getRegime() {
        return regime;
    }

    public void setRegime(CodigoDescricaoExternalDTO regime) {
        this.regime = regime;
    }

    public RegimeTributacaoExternalDTO regime(CodigoDescricaoExternalDTO regime) {
        this.regime = regime;
        return this;
    }

    /**
     * Get fundamentoLegal
     *
     * @return fundamentoLegal
     **/
    @JsonProperty("fundamentoLegal")
    public CodigoDescricaoExternalDTO getFundamentoLegal() {
        return fundamentoLegal;
    }

    public void setFundamentoLegal(CodigoDescricaoExternalDTO fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
    }

    public RegimeTributacaoExternalDTO fundamentoLegal(CodigoDescricaoExternalDTO fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RegimeTributacaoExternalDTO {\n" +
                "    regime: " + toIndentedString(regime) + "\n" +
                "    fundamentoLegal: " + toIndentedString(fundamentoLegal) + "\n" +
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
