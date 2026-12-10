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
@XmlType(name = "UtilizacaoProcessoItemCover", propOrder =
        {"lpco", "drawback", "valores"
        })

@XmlRootElement(name = "UtilizacaoProcessoItemCover")
/**
 * Dados de utilização de processo do item da Duimp.
 **/
@ApiModel(description = "Dados de utilização de processo do item da Duimp.")
public class UtilizacaoProcessoItemCover {

    @XmlElement(name = "lpco")
    @ApiModelProperty(value = "")
    @Valid
    private LpcoUtilizacaoProcessoItemCover lpco = null;

    @XmlElement(name = "drawback")
    @ApiModelProperty(value = "")
    @Valid
    private DrawbackUtilizacaoProcessoItemCover drawback = null;

    @XmlElement(name = "valores")
    @ApiModelProperty(value = "")
    @Valid
    private ValoresUtilizacaoProcessoItemCover valores = null;

    /**
     * Get lpco
     *
     * @return lpco
     **/
    @JsonProperty("lpco")
    public LpcoUtilizacaoProcessoItemCover getLpco() {
        return lpco;
    }

    public void setLpco(LpcoUtilizacaoProcessoItemCover lpco) {
        this.lpco = lpco;
    }

    public UtilizacaoProcessoItemCover lpco(LpcoUtilizacaoProcessoItemCover lpco) {
        this.lpco = lpco;
        return this;
    }

    /**
     * Get drawback
     *
     * @return drawback
     **/
    @JsonProperty("drawback")
    public DrawbackUtilizacaoProcessoItemCover getDrawback() {
        return drawback;
    }

    public void setDrawback(DrawbackUtilizacaoProcessoItemCover drawback) {
        this.drawback = drawback;
    }

    public UtilizacaoProcessoItemCover drawback(DrawbackUtilizacaoProcessoItemCover drawback) {
        this.drawback = drawback;
        return this;
    }

    /**
     * Get valores
     *
     * @return valores
     **/
    @JsonProperty("valores")
    public ValoresUtilizacaoProcessoItemCover getValores() {
        return valores;
    }

    public void setValores(ValoresUtilizacaoProcessoItemCover valores) {
        this.valores = valores;
    }

    public UtilizacaoProcessoItemCover valores(ValoresUtilizacaoProcessoItemCover valores) {
        this.valores = valores;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class UtilizacaoProcessoItemCover {\n" +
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
