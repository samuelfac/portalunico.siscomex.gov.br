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
@XmlType(name = "ResultadoConsultaMultaMoraDTO", propOrder =
        {"valorDevido", "valorPendente", "valorRecolhido", "darfs"
        })

@XmlRootElement(name = "ResultadoConsultaMultaMoraDTO")
public class ResultadoConsultaMultaMoraDTO {

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(value = "Valor devido de Multa Mora. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de Multa Mora. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorDevido = null;

    @XmlElement(name = "valorPendente")
    @ApiModelProperty(value = "Valor pendente de pagamento da Multa Mora. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor pendente de pagamento da Multa Mora. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorPendente = null;

    @XmlElement(name = "valorRecolhido")
    @ApiModelProperty(value = "Valor que foi recolhido da Multa Mora. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor que foi recolhido da Multa Mora. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorRecolhido = null;

    @XmlElement(name = "darfs")
    @ApiModelProperty(value = "Lista de DARFS.")
    @Valid
    /**
     * Lista de DARFS.
     **/
    private List<ResultadoConsultaImpostoMultaDarfDTO> darfs = null;

    /**
     * Valor devido de Multa Mora. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorDevido
     **/
    @JsonProperty("valorDevido")
    public BigDecimal getValorDevido() {
        return valorDevido;
    }

    public void setValorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
    }

    public ResultadoConsultaMultaMoraDTO valorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor pendente de pagamento da Multa Mora. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorPendente
     **/
    @JsonProperty("valorPendente")
    public BigDecimal getValorPendente() {
        return valorPendente;
    }

    public void setValorPendente(BigDecimal valorPendente) {
        this.valorPendente = valorPendente;
    }

    public ResultadoConsultaMultaMoraDTO valorPendente(BigDecimal valorPendente) {
        this.valorPendente = valorPendente;
        return this;
    }

    /**
     * Valor que foi recolhido da Multa Mora. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorRecolhido
     **/
    @JsonProperty("valorRecolhido")
    public BigDecimal getValorRecolhido() {
        return valorRecolhido;
    }

    public void setValorRecolhido(BigDecimal valorRecolhido) {
        this.valorRecolhido = valorRecolhido;
    }

    public ResultadoConsultaMultaMoraDTO valorRecolhido(BigDecimal valorRecolhido) {
        this.valorRecolhido = valorRecolhido;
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

    public ResultadoConsultaMultaMoraDTO darfs(List<ResultadoConsultaImpostoMultaDarfDTO> darfs) {
        this.darfs = darfs;
        return this;
    }

    public ResultadoConsultaMultaMoraDTO addDarfsItem(ResultadoConsultaImpostoMultaDarfDTO darfsItem) {
        this.darfs.add(darfsItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaMultaMoraDTO {\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorPendente: " + toIndentedString(valorPendente) + "\n" +
                "    valorRecolhido: " + toIndentedString(valorRecolhido) + "\n" +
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
