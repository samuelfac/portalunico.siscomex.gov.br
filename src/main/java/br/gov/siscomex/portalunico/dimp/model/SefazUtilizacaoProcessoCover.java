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
@XmlType(name = "SefazUtilizacaoProcessoCover", propOrder =
        {"lpco", "drawback", "valores"
        })

@XmlRootElement(name = "SefazUtilizacaoProcessoCover")
/**
 * Descreve a utilização de processo do item.
 **/
@ApiModel(description = "Descreve a utilização de processo do item.")
public class SefazUtilizacaoProcessoCover {

    @XmlElement(name = "lpco")
    @ApiModelProperty(value = "")
    @Valid
    private SefazLPCOCover lpco = null;

    @XmlElement(name = "drawback")
    @ApiModelProperty(value = "")
    @Valid
    private SefazDrawbackCover drawback = null;

    @XmlElement(name = "valores")
    @ApiModelProperty(value = "")
    @Valid
    private SefazValoresCover valores = null;

    /**
     * Get lpco
     *
     * @return lpco
     **/
    @JsonProperty("lpco")
    public SefazLPCOCover getLpco() {
        return lpco;
    }

    public void setLpco(SefazLPCOCover lpco) {
        this.lpco = lpco;
    }

    public SefazUtilizacaoProcessoCover lpco(SefazLPCOCover lpco) {
        this.lpco = lpco;
        return this;
    }

    /**
     * Get drawback
     *
     * @return drawback
     **/
    @JsonProperty("drawback")
    public SefazDrawbackCover getDrawback() {
        return drawback;
    }

    public void setDrawback(SefazDrawbackCover drawback) {
        this.drawback = drawback;
    }

    public SefazUtilizacaoProcessoCover drawback(SefazDrawbackCover drawback) {
        this.drawback = drawback;
        return this;
    }

    /**
     * Get valores
     *
     * @return valores
     **/
    @JsonProperty("valores")
    public SefazValoresCover getValores() {
        return valores;
    }

    public void setValores(SefazValoresCover valores) {
        this.valores = valores;
    }

    public SefazUtilizacaoProcessoCover valores(SefazValoresCover valores) {
        this.valores = valores;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazUtilizacaoProcessoCover {\n" +
                "    lpco: " + toIndentedString(lpco) + "\n" +
                "    drawback: " + toIndentedString(drawback) + "\n" +
                "    valores: " + toIndentedString(valores) + "\n" +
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
