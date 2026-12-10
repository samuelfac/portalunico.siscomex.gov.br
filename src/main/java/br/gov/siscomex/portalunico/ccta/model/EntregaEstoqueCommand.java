package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntregaEstoqueCommand", propOrder =
        {"chassiVeiculo", "numeroConteiner", "pesoBruto", "tipoEmbalagem", "volumes"
        })

@XmlRootElement(name = "EntregaEstoqueCommand")
public class EntregaEstoqueCommand {

    @XmlElement(name = "chassiVeiculo")
    @ApiModelProperty(value = "")
    private String chassiVeiculo = null;

    @XmlElement(name = "numeroConteiner")
    @ApiModelProperty(value = "")
    private String numeroConteiner = null;

    @XmlElement(name = "pesoBruto")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal pesoBruto = null;

    @XmlElement(name = "tipoEmbalagem")
    @ApiModelProperty(value = "")
    private String tipoEmbalagem = null;

    @XmlElement(name = "volumes")
    @ApiModelProperty(value = "")
    @Valid
    private BigDecimal volumes = null;

    /**
     * Get chassiVeiculo
     *
     * @return chassiVeiculo
     **/
    @JsonProperty("chassiVeiculo")
    public String getChassiVeiculo() {
        return chassiVeiculo;
    }

    public void setChassiVeiculo(String chassiVeiculo) {
        this.chassiVeiculo = chassiVeiculo;
    }

    public EntregaEstoqueCommand chassiVeiculo(String chassiVeiculo) {
        this.chassiVeiculo = chassiVeiculo;
        return this;
    }

    /**
     * Get numeroConteiner
     *
     * @return numeroConteiner
     **/
    @JsonProperty("numeroConteiner")
    public String getNumeroConteiner() {
        return numeroConteiner;
    }

    public void setNumeroConteiner(String numeroConteiner) {
        this.numeroConteiner = numeroConteiner;
    }

    public EntregaEstoqueCommand numeroConteiner(String numeroConteiner) {
        this.numeroConteiner = numeroConteiner;
        return this;
    }

    /**
     * Get pesoBruto
     *
     * @return pesoBruto
     **/
    @JsonProperty("pesoBruto")
    public BigDecimal getPesoBruto() {
        return pesoBruto;
    }

    public void setPesoBruto(BigDecimal pesoBruto) {
        this.pesoBruto = pesoBruto;
    }

    public EntregaEstoqueCommand pesoBruto(BigDecimal pesoBruto) {
        this.pesoBruto = pesoBruto;
        return this;
    }

    /**
     * Get tipoEmbalagem
     *
     * @return tipoEmbalagem
     **/
    @JsonProperty("tipoEmbalagem")
    public String getTipoEmbalagem() {
        return tipoEmbalagem;
    }

    public void setTipoEmbalagem(String tipoEmbalagem) {
        this.tipoEmbalagem = tipoEmbalagem;
    }

    public EntregaEstoqueCommand tipoEmbalagem(String tipoEmbalagem) {
        this.tipoEmbalagem = tipoEmbalagem;
        return this;
    }

    /**
     * Get volumes
     *
     * @return volumes
     **/
    @JsonProperty("volumes")
    public BigDecimal getVolumes() {
        return volumes;
    }

    public void setVolumes(BigDecimal volumes) {
        this.volumes = volumes;
    }

    public EntregaEstoqueCommand volumes(BigDecimal volumes) {
        this.volumes = volumes;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class EntregaEstoqueCommand {\n" +
                "    chassiVeiculo: " + toIndentedString(chassiVeiculo) + "\n" +
                "    numeroConteiner: " + toIndentedString(numeroConteiner) + "\n" +
                "    pesoBruto: " + toIndentedString(pesoBruto) + "\n" +
                "    tipoEmbalagem: " + toIndentedString(tipoEmbalagem) + "\n" +
                "    volumes: " + toIndentedString(volumes) + "\n" +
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
