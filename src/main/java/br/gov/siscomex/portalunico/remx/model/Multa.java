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

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Multa", propOrder =
        {"baseLegal", "valorDevido", "valorPendente", "responsavel"
        })

@XmlRootElement(name = "Multa")
public class Multa {

    @XmlElement(name = "baseLegal")
    @ApiModelProperty(example = "Art. 689, III, do Regulamento Aduaneiro", value = "Base legal da multa a ser paga para a remessa a ser incluída no DARF.")
    /**
     * Base legal da multa a ser paga para a remessa a ser incluída no DARF.
     **/
    private String baseLegal = null;

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(example = "1000.0", value = "Valor total devido de multas. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total devido de multas. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorDevido = null;

    @XmlElement(name = "valorPendente")
    @ApiModelProperty(example = "500.0", value = "Valor total pendente de multas. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total pendente de multas. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorPendente = null;

    @XmlElement(name = "responsavel")
    @ApiModelProperty(example = "12345678901", value = "Responsável pelo pagamento da multa. Domínio: <br/>'O' - Operador;<br/>'D' - Destinatário;<br/>'N' - Não possui.")
    /**
     * Responsável pelo pagamento da multa. Domínio: <br/>'O' - Operador;<br/>'D' - Destinatário;<br/>'N' - Não possui.
     **/
    private String responsavel = null;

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

    public Multa baseLegal(String baseLegal) {
        this.baseLegal = baseLegal;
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

    public Multa valorDevido(BigDecimal valorDevido) {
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

    public Multa valorPendente(BigDecimal valorPendente) {
        this.valorPendente = valorPendente;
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

    public Multa responsavel(String responsavel) {
        this.responsavel = responsavel;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Multa {\n" +
                "    baseLegal: " + toIndentedString(baseLegal) + "\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorPendente: " + toIndentedString(valorPendente) + "\n" +
                "    responsavel: " + toIndentedString(responsavel) + "\n" +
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
