package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoPresencaCargaRemessaDTO", propOrder =
        {"numeroRemessa", "novaSituacaoRemessa", "totalVolumesRecebidos", "ocorrencias", "divergencias"
        })

@XmlRootElement(name = "ResultadoPresencaCargaRemessaDTO")
public class ResultadoPresencaCargaRemessaDTO {

    @XmlElement(name = "numeroRemessa", required = true)
    @ApiModelProperty(required = true, value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "novaSituacaoRemessa", required = true)
    @ApiModelProperty(required = true, value = "Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.")
    /**
     * Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.
     **/
    private Integer novaSituacaoRemessa = null;

    @XmlElement(name = "totalVolumesRecebidos", required = true)
    @ApiModelProperty(required = true, value = "Total de volumes recebidos da remessa em todas as presenças de carga. Máximo de 4 caracteres numéricos (1 até 9999).")
    /**
     * Total de volumes recebidos da remessa em todas as presenças de carga. Máximo de 4 caracteres numéricos (1 até 9999).
     **/
    private Integer totalVolumesRecebidos = null;

    @XmlElement(name = "ocorrencias")
    @ApiModelProperty(value = "Lista de ocorrências.")
    @Valid
    /**
     * Lista de ocorrências.
     **/
    private List<ResultadoOcorrenciaDTO> ocorrencias = null;

    @XmlElement(name = "divergencias")
    @ApiModelProperty(value = "Lista de divergências.")
    @Valid
    /**
     * Lista de divergências.
     **/
    private List<ResultadoPresencaCargaDivergenciaDTO> divergencias = null;

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    @NotNull
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public ResultadoPresencaCargaRemessaDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.
     *
     * @return novaSituacaoRemessa
     **/
    @JsonProperty("novaSituacaoRemessa")
    @NotNull
    public Integer getNovaSituacaoRemessa() {
        return novaSituacaoRemessa;
    }

    public void setNovaSituacaoRemessa(Integer novaSituacaoRemessa) {
        this.novaSituacaoRemessa = novaSituacaoRemessa;
    }

    public ResultadoPresencaCargaRemessaDTO novaSituacaoRemessa(Integer novaSituacaoRemessa) {
        this.novaSituacaoRemessa = novaSituacaoRemessa;
        return this;
    }

    /**
     * Total de volumes recebidos da remessa em todas as presenças de carga. Máximo de 4 caracteres numéricos (1 até 9999).
     *
     * @return totalVolumesRecebidos
     **/
    @JsonProperty("totalVolumesRecebidos")
    @NotNull
    public Integer getTotalVolumesRecebidos() {
        return totalVolumesRecebidos;
    }

    public void setTotalVolumesRecebidos(Integer totalVolumesRecebidos) {
        this.totalVolumesRecebidos = totalVolumesRecebidos;
    }

    public ResultadoPresencaCargaRemessaDTO totalVolumesRecebidos(Integer totalVolumesRecebidos) {
        this.totalVolumesRecebidos = totalVolumesRecebidos;
        return this;
    }

    /**
     * Lista de ocorrências.
     *
     * @return ocorrencias
     **/
    @JsonProperty("ocorrencias")
    public List<ResultadoOcorrenciaDTO> getOcorrencias() {
        return ocorrencias;
    }

    public void setOcorrencias(List<ResultadoOcorrenciaDTO> ocorrencias) {
        this.ocorrencias = ocorrencias;
    }

    public ResultadoPresencaCargaRemessaDTO ocorrencias(List<ResultadoOcorrenciaDTO> ocorrencias) {
        this.ocorrencias = ocorrencias;
        return this;
    }

    public ResultadoPresencaCargaRemessaDTO addOcorrenciasItem(ResultadoOcorrenciaDTO ocorrenciasItem) {
        this.ocorrencias.add(ocorrenciasItem);
        return this;
    }

    /**
     * Lista de divergências.
     *
     * @return divergencias
     **/
    @JsonProperty("divergencias")
    public List<ResultadoPresencaCargaDivergenciaDTO> getDivergencias() {
        return divergencias;
    }

    public void setDivergencias(List<ResultadoPresencaCargaDivergenciaDTO> divergencias) {
        this.divergencias = divergencias;
    }

    public ResultadoPresencaCargaRemessaDTO divergencias(List<ResultadoPresencaCargaDivergenciaDTO> divergencias) {
        this.divergencias = divergencias;
        return this;
    }

    public ResultadoPresencaCargaRemessaDTO addDivergenciasItem(ResultadoPresencaCargaDivergenciaDTO divergenciasItem) {
        this.divergencias.add(divergenciasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoPresencaCargaRemessaDTO {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    novaSituacaoRemessa: " + toIndentedString(novaSituacaoRemessa) + "\n" +
                "    totalVolumesRecebidos: " + toIndentedString(totalVolumesRecebidos) + "\n" +
                "    ocorrencias: " + toIndentedString(ocorrencias) + "\n" +
                "    divergencias: " + toIndentedString(divergencias) + "\n" +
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
