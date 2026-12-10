package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ViagemRodoviariaDetalhada", propOrder =
        {"chegadasEfetivas", "informacoesGerais", "transportador", "veiculo"
        })

@XmlRootElement(name = "ViagemRodoviariaDetalhada")
public class ViagemRodoviariaDetalhada {

    @XmlElement(name = "chegadasEfetivas")
    @ApiModelProperty(value = "")
    @Valid
    private List<ViagemRodoviariaDetalhadaLocalChegada> chegadasEfetivas = null;

    @XmlElement(name = "informacoesGerais")
    @ApiModelProperty(value = "")
    @Valid
    private ViagemRodoviariaDetalhadaInfoGerais informacoesGerais = null;

    @XmlElement(name = "transportador")
    @ApiModelProperty(value = "")
    @Valid
    private ViagemRodoviariaDetalhadaTransportador transportador = null;

    @XmlElement(name = "veiculo")
    @ApiModelProperty(value = "")
    @Valid
    private ViagemRodoviariaDetalhadaVeiculo veiculo = null;

    /**
     * Get chegadasEfetivas
     *
     * @return chegadasEfetivas
     **/
    @JsonProperty("chegadasEfetivas")
    public List<ViagemRodoviariaDetalhadaLocalChegada> getChegadasEfetivas() {
        return chegadasEfetivas;
    }

    public void setChegadasEfetivas(List<ViagemRodoviariaDetalhadaLocalChegada> chegadasEfetivas) {
        this.chegadasEfetivas = chegadasEfetivas;
    }

    public ViagemRodoviariaDetalhada chegadasEfetivas(List<ViagemRodoviariaDetalhadaLocalChegada> chegadasEfetivas) {
        this.chegadasEfetivas = chegadasEfetivas;
        return this;
    }

    public ViagemRodoviariaDetalhada addChegadasEfetivasItem(ViagemRodoviariaDetalhadaLocalChegada chegadasEfetivasItem) {
        this.chegadasEfetivas.add(chegadasEfetivasItem);
        return this;
    }

    /**
     * Get informacoesGerais
     *
     * @return informacoesGerais
     **/
    @JsonProperty("informacoesGerais")
    public ViagemRodoviariaDetalhadaInfoGerais getInformacoesGerais() {
        return informacoesGerais;
    }

    public void setInformacoesGerais(ViagemRodoviariaDetalhadaInfoGerais informacoesGerais) {
        this.informacoesGerais = informacoesGerais;
    }

    public ViagemRodoviariaDetalhada informacoesGerais(ViagemRodoviariaDetalhadaInfoGerais informacoesGerais) {
        this.informacoesGerais = informacoesGerais;
        return this;
    }

    /**
     * Get transportador
     *
     * @return transportador
     **/
    @JsonProperty("transportador")
    public ViagemRodoviariaDetalhadaTransportador getTransportador() {
        return transportador;
    }

    public void setTransportador(ViagemRodoviariaDetalhadaTransportador transportador) {
        this.transportador = transportador;
    }

    public ViagemRodoviariaDetalhada transportador(ViagemRodoviariaDetalhadaTransportador transportador) {
        this.transportador = transportador;
        return this;
    }

    /**
     * Get veiculo
     *
     * @return veiculo
     **/
    @JsonProperty("veiculo")
    public ViagemRodoviariaDetalhadaVeiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(ViagemRodoviariaDetalhadaVeiculo veiculo) {
        this.veiculo = veiculo;
    }

    public ViagemRodoviariaDetalhada veiculo(ViagemRodoviariaDetalhadaVeiculo veiculo) {
        this.veiculo = veiculo;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ViagemRodoviariaDetalhada {\n" +
                "    chegadasEfetivas: " + toIndentedString(chegadasEfetivas) + "\n" +
                "    informacoesGerais: " + toIndentedString(informacoesGerais) + "\n" +
                "    transportador: " + toIndentedString(transportador) + "\n" +
                "    veiculo: " + toIndentedString(veiculo) + "\n" +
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
