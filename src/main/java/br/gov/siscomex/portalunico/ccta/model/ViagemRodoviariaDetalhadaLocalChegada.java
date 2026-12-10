package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ViagemRodoviariaDetalhadaLocalChegada", propOrder =
        {"dataHoraChegada", "listaChassis", "listaPlacas", "observacoes", "recintoAduaneiro", "unidadeRFB"
        })

@XmlRootElement(name = "ViagemRodoviariaDetalhadaLocalChegada")
public class ViagemRodoviariaDetalhadaLocalChegada {

    @XmlElement(name = "dataHoraChegada")
    @ApiModelProperty(value = "Data/Hora em que ocorreu a chegada")
    /**
     * Data/Hora em que ocorreu a chegada
     **/
    private OffsetDateTime dataHoraChegada = null;

    @XmlElement(name = "listaChassis")
    @ApiModelProperty(value = "")
    private List<String> listaChassis = null;

    @XmlElement(name = "listaPlacas")
    @ApiModelProperty(value = "")
    @Valid
    private List<ViagemRodoviariaDetalhadaPlacaChegada> listaPlacas = null;

    @XmlElement(name = "observacoes")
    @ApiModelProperty(value = "Observações da chegada")
    /**
     * Observações da chegada
     **/
    private String observacoes = null;

    @XmlElement(name = "recintoAduaneiro")
    @ApiModelProperty(value = "")
    @Valid
    private Recinto recintoAduaneiro = null;

    @XmlElement(name = "unidadeRFB")
    @ApiModelProperty(value = "")
    @Valid
    private UnidadeRfb unidadeRFB = null;

    /**
     * Data/Hora em que ocorreu a chegada
     *
     * @return dataHoraChegada
     **/
    @JsonProperty("dataHoraChegada")
    public OffsetDateTime getDataHoraChegada() {
        return dataHoraChegada;
    }

    public void setDataHoraChegada(OffsetDateTime dataHoraChegada) {
        this.dataHoraChegada = dataHoraChegada;
    }

    public ViagemRodoviariaDetalhadaLocalChegada dataHoraChegada(OffsetDateTime dataHoraChegada) {
        this.dataHoraChegada = dataHoraChegada;
        return this;
    }

    /**
     * Get listaChassis
     *
     * @return listaChassis
     **/
    @JsonProperty("listaChassis")
    public List<String> getListaChassis() {
        return listaChassis;
    }

    public void setListaChassis(List<String> listaChassis) {
        this.listaChassis = listaChassis;
    }

    public ViagemRodoviariaDetalhadaLocalChegada listaChassis(List<String> listaChassis) {
        this.listaChassis = listaChassis;
        return this;
    }

    public ViagemRodoviariaDetalhadaLocalChegada addListaChassisItem(String listaChassisItem) {
        this.listaChassis.add(listaChassisItem);
        return this;
    }

    /**
     * Get listaPlacas
     *
     * @return listaPlacas
     **/
    @JsonProperty("listaPlacas")
    public List<ViagemRodoviariaDetalhadaPlacaChegada> getListaPlacas() {
        return listaPlacas;
    }

    public void setListaPlacas(List<ViagemRodoviariaDetalhadaPlacaChegada> listaPlacas) {
        this.listaPlacas = listaPlacas;
    }

    public ViagemRodoviariaDetalhadaLocalChegada listaPlacas(List<ViagemRodoviariaDetalhadaPlacaChegada> listaPlacas) {
        this.listaPlacas = listaPlacas;
        return this;
    }

    public ViagemRodoviariaDetalhadaLocalChegada addListaPlacasItem(ViagemRodoviariaDetalhadaPlacaChegada listaPlacasItem) {
        this.listaPlacas.add(listaPlacasItem);
        return this;
    }

    /**
     * Observações da chegada
     *
     * @return observacoes
     **/
    @JsonProperty("observacoes")
    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public ViagemRodoviariaDetalhadaLocalChegada observacoes(String observacoes) {
        this.observacoes = observacoes;
        return this;
    }

    /**
     * Get recintoAduaneiro
     *
     * @return recintoAduaneiro
     **/
    @JsonProperty("recintoAduaneiro")
    public Recinto getRecintoAduaneiro() {
        return recintoAduaneiro;
    }

    public void setRecintoAduaneiro(Recinto recintoAduaneiro) {
        this.recintoAduaneiro = recintoAduaneiro;
    }

    public ViagemRodoviariaDetalhadaLocalChegada recintoAduaneiro(Recinto recintoAduaneiro) {
        this.recintoAduaneiro = recintoAduaneiro;
        return this;
    }

    /**
     * Get unidadeRFB
     *
     * @return unidadeRFB
     **/
    @JsonProperty("unidadeRFB")
    public UnidadeRfb getUnidadeRFB() {
        return unidadeRFB;
    }

    public void setUnidadeRFB(UnidadeRfb unidadeRFB) {
        this.unidadeRFB = unidadeRFB;
    }

    public ViagemRodoviariaDetalhadaLocalChegada unidadeRFB(UnidadeRfb unidadeRFB) {
        this.unidadeRFB = unidadeRFB;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ViagemRodoviariaDetalhadaLocalChegada {\n" +
                "    dataHoraChegada: " + toIndentedString(dataHoraChegada) + "\n" +
                "    listaChassis: " + toIndentedString(listaChassis) + "\n" +
                "    listaPlacas: " + toIndentedString(listaPlacas) + "\n" +
                "    observacoes: " + toIndentedString(observacoes) + "\n" +
                "    recintoAduaneiro: " + toIndentedString(recintoAduaneiro) + "\n" +
                "    unidadeRFB: " + toIndentedString(unidadeRFB) + "\n" +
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
