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
@XmlType(name = "LocalConsumoItemCover", propOrder =
        {"uf", "municipio"
        })

@XmlRootElement(name = "LocalConsumoItemCover")
/**
 * Local de consumo.
 **/
@ApiModel(description = "Local de consumo.")
public class LocalConsumoItemCover {

    @XmlElement(name = "uf")
    @ApiModelProperty(value = "Código da UF do local de consumo<br>Formato: 'AA'")
    /**
     * Código da UF do local de consumo<br>Formato: 'AA'
     **/
    private String uf = null;

    @XmlElement(name = "municipio")
    @ApiModelProperty(value = "Código do município(IBGE) do local de consumo")
    /**
     * Código do município(IBGE) do local de consumo
     **/
    private String municipio = null;

    /**
     * Código da UF do local de consumo&lt;br&gt;Formato: &#39;AA&#39;
     *
     * @return uf
     **/
    @JsonProperty("uf")
    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public LocalConsumoItemCover uf(String uf) {
        this.uf = uf;
        return this;
    }

    /**
     * Código do município(IBGE) do local de consumo
     *
     * @return municipio
     **/
    @JsonProperty("municipio")
    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public LocalConsumoItemCover municipio(String municipio) {
        this.municipio = municipio;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class LocalConsumoItemCover {\n" +
                "    uf: " + toIndentedString(uf) + "\n" +
                "    municipio: " + toIndentedString(municipio) + "\n" +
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
