package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InformacoesAdicionaisExternalDTO", propOrder =
        {"marca", "modelo", "numeroSerie", "anoFabricacao"
        })

@XmlRootElement(name = "InformacoesAdicionaisExternalDTO")
public class InformacoesAdicionaisExternalDTO {

    @XmlElement(name = "marca")
    @ApiModelProperty(value = "")
    private String marca = null;

    @XmlElement(name = "modelo")
    @ApiModelProperty(value = "")
    private String modelo = null;

    @XmlElement(name = "numeroSerie")
    @ApiModelProperty(value = "")
    private String numeroSerie = null;

    @XmlElement(name = "anoFabricacao")
    @ApiModelProperty(value = "")
    private Integer anoFabricacao = null;

    /**
     * Get marca
     *
     * @return marca
     **/
    @JsonProperty("marca")
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public InformacoesAdicionaisExternalDTO marca(String marca) {
        this.marca = marca;
        return this;
    }

    /**
     * Get modelo
     *
     * @return modelo
     **/
    @JsonProperty("modelo")
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public InformacoesAdicionaisExternalDTO modelo(String modelo) {
        this.modelo = modelo;
        return this;
    }

    /**
     * Get numeroSerie
     *
     * @return numeroSerie
     **/
    @JsonProperty("numeroSerie")
    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public InformacoesAdicionaisExternalDTO numeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
        return this;
    }

    /**
     * Get anoFabricacao
     *
     * @return anoFabricacao
     **/
    @JsonProperty("anoFabricacao")
    public Integer getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(Integer anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public InformacoesAdicionaisExternalDTO anoFabricacao(Integer anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class InformacoesAdicionaisExternalDTO {\n" +
                "    marca: " + toIndentedString(marca) + "\n" +
                "    modelo: " + toIndentedString(modelo) + "\n" +
                "    numeroSerie: " + toIndentedString(numeroSerie) + "\n" +
                "    anoFabricacao: " + toIndentedString(anoFabricacao) + "\n" +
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
