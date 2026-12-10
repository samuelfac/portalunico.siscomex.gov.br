package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoConsultaCbsDTO", propOrder =
        {"valorCBS", "valorCBSPendente", "valorCBSRecolhido", "darfs"
        })

@XmlRootElement(name = "ResultadoConsultaCbsDTO")
public class ResultadoConsultaCbsDTO {

    @XmlElement(name = "valorCBS")
    @ApiModelProperty(value = "Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBS = null;

    @XmlElement(name = "valorCBSPendente")
    @ApiModelProperty(value = "Valor pendente de pagamento da CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor pendente de pagamento da CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBSPendente = null;

    @XmlElement(name = "valorCBSRecolhido")
    @ApiModelProperty(value = "Valor recolhido da CBS.")
    @Valid
    /**
     * Valor recolhido da CBS.
     **/
    private BigDecimal valorCBSRecolhido = null;

    @XmlElement(name = "darfs")
    @ApiModelProperty(value = "Lista de DARFS.")
    @Valid
    /**
     * Lista de DARFS.
     **/
    private List<ResultadoConsultaImpostoMultaDarfDTO> darfs = null;

    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorCBS
     **/
    @JsonProperty("valorCBS")
    public BigDecimal getValorCBS() {
        return valorCBS;
    }

    public void setValorCBS(BigDecimal valorCBS) {
        this.valorCBS = valorCBS;
    }

    public ResultadoConsultaCbsDTO valorCBS(BigDecimal valorCBS) {
        this.valorCBS = valorCBS;
        return this;
    }

    /**
     * Valor pendente de pagamento da CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorCBSPendente
     **/
    @JsonProperty("valorCBSPendente")
    public BigDecimal getValorCBSPendente() {
        return valorCBSPendente;
    }

    public void setValorCBSPendente(BigDecimal valorCBSPendente) {
        this.valorCBSPendente = valorCBSPendente;
    }

    public ResultadoConsultaCbsDTO valorCBSPendente(BigDecimal valorCBSPendente) {
        this.valorCBSPendente = valorCBSPendente;
        return this;
    }

    /**
     * Valor recolhido da CBS.
     *
     * @return valorCBSRecolhido
     **/
    @JsonProperty("valorCBSRecolhido")
    public BigDecimal getValorCBSRecolhido() {
        return valorCBSRecolhido;
    }

    public void setValorCBSRecolhido(BigDecimal valorCBSRecolhido) {
        this.valorCBSRecolhido = valorCBSRecolhido;
    }

    public ResultadoConsultaCbsDTO valorCBSRecolhido(BigDecimal valorCBSRecolhido) {
        this.valorCBSRecolhido = valorCBSRecolhido;
        return this;
    }

    /**
     * Lista de DARFS.
     *
     * @return darfs
     **/
    @JsonProperty("darfs")
    public List<ResultadoConsultaImpostoMultaDarfDTO> getDarfs() {
        return darfs;
    }

    public void setDarfs(List<ResultadoConsultaImpostoMultaDarfDTO> darfs) {
        this.darfs = darfs;
    }

    public ResultadoConsultaCbsDTO darfs(List<ResultadoConsultaImpostoMultaDarfDTO> darfs) {
        this.darfs = darfs;
        return this;
    }

    public ResultadoConsultaCbsDTO addDarfsItem(ResultadoConsultaImpostoMultaDarfDTO darfsItem) {
        this.darfs.add(darfsItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaCbsDTO {\n" +
                "    valorCBS: " + toIndentedString(valorCBS) + "\n" +
                "    valorCBSPendente: " + toIndentedString(valorCBSPendente) + "\n" +
                "    valorCBSRecolhido: " + toIndentedString(valorCBSRecolhido) + "\n" +
                "    darfs: " + toIndentedString(darfs) + "\n" +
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
