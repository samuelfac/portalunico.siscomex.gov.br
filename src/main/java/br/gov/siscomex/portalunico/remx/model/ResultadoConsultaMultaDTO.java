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
@XmlType(name = "ResultadoConsultaMultaDTO", propOrder =
        {"baseLegal", "responsavel", "valorRecolhido", "valorDevido", "valorPendente", "darfs"
        })

@XmlRootElement(name = "ResultadoConsultaMultaDTO")
public class ResultadoConsultaMultaDTO {

    @XmlElement(name = "baseLegal")
    @ApiModelProperty(value = "Base legal da multa a ser paga para a remessa a ser incluída no DARF.")
    /**
     * Base legal da multa a ser paga para a remessa a ser incluída no DARF.
     **/
    private String baseLegal = null;

    @XmlElement(name = "responsavel")
    @ApiModelProperty(value = "Responsável pelo pagamento da multa. Domínio: <br/>'O' - Operador;<br/>'D' - Destinatário;<br/>'N' - Não possui.")
    /**
     * Responsável pelo pagamento da multa. Domínio: <br/>'O' - Operador;<br/>'D' - Destinatário;<br/>'N' - Não possui.
     **/
    private String responsavel = null;

    @XmlElement(name = "valorRecolhido")
    @ApiModelProperty(value = "Valor total recolhido de multas. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total recolhido de multas. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorRecolhido = null;

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(value = "Valor total devido de multas. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total devido de multas. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorDevido = null;

    @XmlElement(name = "valorPendente")
    @ApiModelProperty(value = "Valor total pendente de multas. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total pendente de multas. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorPendente = null;

    @XmlElement(name = "darfs")
    @ApiModelProperty(value = "Lista de DARFS.")
    @Valid
    /**
     * Lista de DARFS.
     **/
    private List<ResultadoConsultaImpostoMultaDarfDTO> darfs = null;

    /**
     * Base legal da multa a ser paga para a remessa a ser incluída no DARF.
     *
     * @return baseLegal
     **/
    @JsonProperty("baseLegal")
    public String getBaseLegal() {
        return baseLegal;
    }

    public void setBaseLegal(String baseLegal) {
        this.baseLegal = baseLegal;
    }

    public ResultadoConsultaMultaDTO baseLegal(String baseLegal) {
        this.baseLegal = baseLegal;
        return this;
    }

    /**
     * Responsável pelo pagamento da multa. Domínio: &lt;br/&gt;&#39;O&#39; - Operador;&lt;br/&gt;&#39;D&#39; - Destinatário;&lt;br/&gt;&#39;N&#39; - Não possui.
     *
     * @return responsavel
     **/
    @JsonProperty("responsavel")
    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public ResultadoConsultaMultaDTO responsavel(String responsavel) {
        this.responsavel = responsavel;
        return this;
    }

    /**
     * Valor total recolhido de multas. Número fracionário com 2 dígitos após o ponto.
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

    public ResultadoConsultaMultaDTO valorRecolhido(BigDecimal valorRecolhido) {
        this.valorRecolhido = valorRecolhido;
        return this;
    }

    /**
     * Valor total devido de multas. Número fracionário com 2 dígitos após o ponto.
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

    public ResultadoConsultaMultaDTO valorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor total pendente de multas. Número fracionário com 2 dígitos após o ponto.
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

    public ResultadoConsultaMultaDTO valorPendente(BigDecimal valorPendente) {
        this.valorPendente = valorPendente;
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

    public ResultadoConsultaMultaDTO darfs(List<ResultadoConsultaImpostoMultaDarfDTO> darfs) {
        this.darfs = darfs;
        return this;
    }

    public ResultadoConsultaMultaDTO addDarfsItem(ResultadoConsultaImpostoMultaDarfDTO darfsItem) {
        this.darfs.add(darfsItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaMultaDTO {\n" +
                "    baseLegal: " + toIndentedString(baseLegal) + "\n" +
                "    responsavel: " + toIndentedString(responsavel) + "\n" +
                "    valorRecolhido: " + toIndentedString(valorRecolhido) + "\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorPendente: " + toIndentedString(valorPendente) + "\n" +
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
