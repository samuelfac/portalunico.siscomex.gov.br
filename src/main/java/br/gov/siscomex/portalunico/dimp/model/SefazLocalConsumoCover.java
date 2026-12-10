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
@XmlType(name = "SefazLocalConsumoCover", propOrder =
        {"uf", "municipio"
        })

@XmlRootElement(name = "SefazLocalConsumoCover")
/**
 * Informações sobre o local de consumo da mercadoria
 **/
@ApiModel(description = "Informações sobre o local de consumo da mercadoria")
public class SefazLocalConsumoCover {

    @XmlElement(name = "uf")
    @ApiModelProperty(example = "SP", value = "Sigla da unidade da federação do local de consumo da operação<br>Dominio:<br>AC, AL, AP, AM, BA, CE, DF<br>ES, GO, MA, MT, MS, MG, PA<br>PB, PR, PE, PI, RJ, RN, RS<br>RO, RR, SC, SP, SE, TO<br>Tamanho: 2")
    /**
     * Sigla da unidade da federação do local de consumo da operação<br>Dominio:<br>AC, AL, AP, AM, BA, CE, DF<br>ES, GO, MA, MT, MS, MG, PA<br>PB, PR, PE, PI, RJ, RN, RS<br>RO, RR, SC, SP, SE, TO<br>Tamanho: 2
     **/
    private String uf = null;

    @XmlElement(name = "municipio")
    @ApiModelProperty(example = "3550308", value = "O Código de Municípios do IBGE composto de 7 dígitos")
    /**
     * O Código de Municípios do IBGE composto de 7 dígitos
     **/
    private String municipio = null;

    /**
     * Sigla da unidade da federação do local de consumo da operação&lt;br&gt;Dominio:&lt;br&gt;AC, AL, AP, AM, BA, CE, DF&lt;br&gt;ES, GO, MA, MT, MS, MG, PA&lt;br&gt;PB, PR, PE, PI, RJ, RN, RS&lt;br&gt;RO, RR, SC, SP, SE, TO&lt;br&gt;Tamanho: 2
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

    public SefazLocalConsumoCover uf(String uf) {
        this.uf = uf;
        return this;
    }

    /**
     * O Código de Municípios do IBGE composto de 7 dígitos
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

    public SefazLocalConsumoCover municipio(String municipio) {
        this.municipio = municipio;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazLocalConsumoCover {\n" +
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
