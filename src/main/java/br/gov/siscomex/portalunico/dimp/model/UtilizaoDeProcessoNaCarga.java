package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "UtilizaoDeProcessoNaCarga", propOrder =
        {"frete"
        })

@XmlRootElement(name = "UtilizaoDeProcessoNaCarga")
public class UtilizaoDeProcessoNaCarga {

    @XmlElement(name = "frete")
    @ApiModelProperty(value = "")
    @Valid
    private UtilizaoDeProcessoNoFrete frete = null;

    /**
     * Get frete
     *
     * @return frete
     **/
    @JsonProperty("frete")
    public UtilizaoDeProcessoNoFrete getFrete() {
        return frete;
    }

    public void setFrete(UtilizaoDeProcessoNoFrete frete) {
        this.frete = frete;
    }

    public UtilizaoDeProcessoNaCarga frete(UtilizaoDeProcessoNoFrete frete) {
        this.frete = frete;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class UtilizaoDeProcessoNaCarga {\n" +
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
