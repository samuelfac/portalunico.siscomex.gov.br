package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ViagemRodoviariaDetalhadaPlacaChegada", propOrder =
        {"placa", "tipoVeiculo"
        })

@XmlRootElement(name = "ViagemRodoviariaDetalhadaPlacaChegada")
public class ViagemRodoviariaDetalhadaPlacaChegada {

    @XmlElement(name = "placa")
    @ApiModelProperty(value = "Placa do veículo")
    /**
     * Placa do veículo
     **/
    private String placa = null;

    @XmlElement(name = "tipoVeiculo")
    @ApiModelProperty(value = "Tipo do veículo da chegada")
    /**
     * Tipo do veículo da chegada
     **/
    private String tipoVeiculo = null;

    /**
     * Placa do veículo
     *
     * @return placa
     **/
    @JsonProperty("placa")
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public ViagemRodoviariaDetalhadaPlacaChegada placa(String placa) {
        this.placa = placa;
        return this;
    }

    /**
     * Tipo do veículo da chegada
     *
     * @return tipoVeiculo
     **/
    @JsonProperty("tipoVeiculo")
    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    public void setTipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    public ViagemRodoviariaDetalhadaPlacaChegada tipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ViagemRodoviariaDetalhadaPlacaChegada {\n" +
                "    placa: " + toIndentedString(placa) + "\n" +
                "    tipoVeiculo: " + toIndentedString(tipoVeiculo) + "\n" +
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
