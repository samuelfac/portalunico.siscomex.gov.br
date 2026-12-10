package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RemessaSolicitacaoDarfDTO", propOrder =
        {"numeroRemessa", "impostoImportacao", "cbs", "valorMultaMora", "valorJurosMora", "valorJurosOficio", "valorCBSMultaMora", "valorCBSJurosMora", "bases"
        })

@XmlRootElement(name = "RemessaSolicitacaoDarfDTO")
public class RemessaSolicitacaoDarfDTO {

    @XmlElement(name = "numeroRemessa", required = true)
    @ApiModelProperty(example = "1059756472772322", required = true, value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "impostoImportacao", required = true)
    @ApiModelProperty(required = true, value = "Indicação que se deseja pagar o II<br/>Domínio:<br/>S - Sim;<br/>N - Não.")
    /**
     * Indicação que se deseja pagar o II<br/>Domínio:<br/>S - Sim;<br/>N - Não.
     **/
    private String impostoImportacao = null;

    @XmlElement(name = "cbs")
    @ApiModelProperty(value = "Indicação que se deseja pagar a CBS<br/>Domínio:<br/>S - Sim;<br/>N - Não.")
    /**
     * Indicação que se deseja pagar a CBS<br/>Domínio:<br/>S - Sim;<br/>N - Não.
     **/
    private String cbs = null;

    @XmlElement(name = "valorMultaMora")
    @ApiModelProperty(value = "Valor de multa de mora do II para a remessa. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor de multa de mora do II para a remessa. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorMultaMora = null;

    @XmlElement(name = "valorJurosMora")
    @ApiModelProperty(value = "Valor de juros de mora do II para a remessa. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor de juros de mora do II para a remessa. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorJurosMora = null;

    @XmlElement(name = "valorJurosOficio")
    @ApiModelProperty(value = "Valor de juros de ofício do II para a remessa. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor de juros de ofício do II para a remessa. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorJurosOficio = null;

    @XmlElement(name = "valorCBSMultaMora")
    @ApiModelProperty(value = "Valor de multa de mora da CBS para a remessa. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor de multa de mora da CBS para a remessa. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBSMultaMora = null;

    @XmlElement(name = "valorCBSJurosMora")
    @ApiModelProperty(value = "Valor de juros de mora da CBS para a remessa. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor de juros de mora da CBS para a remessa. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBSJurosMora = null;

    @XmlElement(name = "bases")
    @ApiModelProperty(value = "Lista de bases legais.")
    @Valid
    /**
     * Lista de bases legais.
     **/
    private List<BaseSolicitacaoDarfDTO> bases = null;

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    @NotNull
    @Size(min = 1, max = 18)
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public RemessaSolicitacaoDarfDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Indicação que se deseja pagar o II&lt;br/&gt;Domínio:&lt;br/&gt;S - Sim;&lt;br/&gt;N - Não.
     *
     * @return impostoImportacao
     **/
    @JsonProperty("impostoImportacao")
    @NotNull
    public String getImpostoImportacao() {
        return impostoImportacao;
    }

    public void setImpostoImportacao(String impostoImportacao) {
        this.impostoImportacao = impostoImportacao;
    }

    public RemessaSolicitacaoDarfDTO impostoImportacao(String impostoImportacao) {
        this.impostoImportacao = impostoImportacao;
        return this;
    }

    /**
     * Indicação que se deseja pagar a CBS&lt;br/&gt;Domínio:&lt;br/&gt;S - Sim;&lt;br/&gt;N - Não.
     *
     * @return cbs
     **/
    @JsonProperty("cbs")
    public String getCbs() {
        return cbs;
    }

    public void setCbs(String cbs) {
        this.cbs = cbs;
    }

    public RemessaSolicitacaoDarfDTO cbs(String cbs) {
        this.cbs = cbs;
        return this;
    }

    /**
     * Valor de multa de mora do II para a remessa. Número fracionário com 2 dígitos após o ponto.
     * minimum: 0
     *
     * @return valorMultaMora
     **/
    @JsonProperty("valorMultaMora")
    @DecimalMin("0")
    public BigDecimal getValorMultaMora() {
        return valorMultaMora;
    }

    public void setValorMultaMora(BigDecimal valorMultaMora) {
        this.valorMultaMora = valorMultaMora;
    }

    public RemessaSolicitacaoDarfDTO valorMultaMora(BigDecimal valorMultaMora) {
        this.valorMultaMora = valorMultaMora;
        return this;
    }

    /**
     * Valor de juros de mora do II para a remessa. Número fracionário com 2 dígitos após o ponto.
     * minimum: 0
     *
     * @return valorJurosMora
     **/
    @JsonProperty("valorJurosMora")
    @DecimalMin("0")
    public BigDecimal getValorJurosMora() {
        return valorJurosMora;
    }

    public void setValorJurosMora(BigDecimal valorJurosMora) {
        this.valorJurosMora = valorJurosMora;
    }

    public RemessaSolicitacaoDarfDTO valorJurosMora(BigDecimal valorJurosMora) {
        this.valorJurosMora = valorJurosMora;
        return this;
    }

    /**
     * Valor de juros de ofício do II para a remessa. Número fracionário com 2 dígitos após o ponto.
     * minimum: 0
     *
     * @return valorJurosOficio
     **/
    @JsonProperty("valorJurosOficio")
    @DecimalMin("0")
    public BigDecimal getValorJurosOficio() {
        return valorJurosOficio;
    }

    public void setValorJurosOficio(BigDecimal valorJurosOficio) {
        this.valorJurosOficio = valorJurosOficio;
    }

    public RemessaSolicitacaoDarfDTO valorJurosOficio(BigDecimal valorJurosOficio) {
        this.valorJurosOficio = valorJurosOficio;
        return this;
    }

    /**
     * Valor de multa de mora da CBS para a remessa. Número fracionário com 2 dígitos após o ponto.
     * minimum: 0
     *
     * @return valorCBSMultaMora
     **/
    @JsonProperty("valorCBSMultaMora")
    @DecimalMin("0")
    public BigDecimal getValorCBSMultaMora() {
        return valorCBSMultaMora;
    }

    public void setValorCBSMultaMora(BigDecimal valorCBSMultaMora) {
        this.valorCBSMultaMora = valorCBSMultaMora;
    }

    public RemessaSolicitacaoDarfDTO valorCBSMultaMora(BigDecimal valorCBSMultaMora) {
        this.valorCBSMultaMora = valorCBSMultaMora;
        return this;
    }

    /**
     * Valor de juros de mora da CBS para a remessa. Número fracionário com 2 dígitos após o ponto.
     * minimum: 0
     *
     * @return valorCBSJurosMora
     **/
    @JsonProperty("valorCBSJurosMora")
    @DecimalMin("0")
    public BigDecimal getValorCBSJurosMora() {
        return valorCBSJurosMora;
    }

    public void setValorCBSJurosMora(BigDecimal valorCBSJurosMora) {
        this.valorCBSJurosMora = valorCBSJurosMora;
    }

    public RemessaSolicitacaoDarfDTO valorCBSJurosMora(BigDecimal valorCBSJurosMora) {
        this.valorCBSJurosMora = valorCBSJurosMora;
        return this;
    }

    /**
     * Lista de bases legais.
     *
     * @return bases
     **/
    @JsonProperty("bases")
    public List<BaseSolicitacaoDarfDTO> getBases() {
        return bases;
    }

    public void setBases(List<BaseSolicitacaoDarfDTO> bases) {
        this.bases = bases;
    }

    public RemessaSolicitacaoDarfDTO bases(List<BaseSolicitacaoDarfDTO> bases) {
        this.bases = bases;
        return this;
    }

    public RemessaSolicitacaoDarfDTO addBasesItem(BaseSolicitacaoDarfDTO basesItem) {
        this.bases.add(basesItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RemessaSolicitacaoDarfDTO {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    impostoImportacao: " + toIndentedString(impostoImportacao) + "\n" +
                "    cbs: " + toIndentedString(cbs) + "\n" +
                "    valorMultaMora: " + toIndentedString(valorMultaMora) + "\n" +
                "    valorJurosMora: " + toIndentedString(valorJurosMora) + "\n" +
                "    valorJurosOficio: " + toIndentedString(valorJurosOficio) + "\n" +
                "    valorCBSMultaMora: " + toIndentedString(valorCBSMultaMora) + "\n" +
                "    valorCBSJurosMora: " + toIndentedString(valorCBSJurosMora) + "\n" +
                "    bases: " + toIndentedString(bases) + "\n" +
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
