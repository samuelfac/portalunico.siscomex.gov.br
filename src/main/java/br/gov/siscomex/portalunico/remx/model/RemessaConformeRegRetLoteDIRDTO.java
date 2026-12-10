package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RemessaConformeRegRetLoteDIRDTO", propOrder =
        {"codigoECE", "nomeECE", "codigoOND", "nomeOND", "valorProvII", "valorProvICMS", "valorProvCBS", "valorProvIBSEstadual", "valorProvIBSMunicipal", "dataCompra"
        })

@XmlRootElement(name = "RemessaConformeRegRetLoteDIRDTO")
public class RemessaConformeRegRetLoteDIRDTO {

    @XmlElement(name = "codigoECE")
    @ApiModelProperty(value = "Código Empresa de Comércio Eletrônico. TIN number ou CNPJ (quando for empresa brasileira). Máximo de 35 caracteres alfanuméricos.")
    /**
     * Código Empresa de Comércio Eletrônico. TIN number ou CNPJ (quando for empresa brasileira). Máximo de 35 caracteres alfanuméricos.
     **/
    private String codigoECE = null;

    @XmlElement(name = "nomeECE")
    @ApiModelProperty(value = "Nome Empresa de Comércio Eletrônico. TIN number ou CNPJ (quando for empresa brasileira). Máximo de 250 caracteres alfanuméricos, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Nome Empresa de Comércio Eletrônico. TIN number ou CNPJ (quando for empresa brasileira). Máximo de 250 caracteres alfanuméricos, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String nomeECE = null;

    @XmlElement(name = "codigoOND")
    @ApiModelProperty(value = "Código Operador Não Designado. Máximo de 35 caracteres alfanuméricos.")
    /**
     * Código Operador Não Designado. Máximo de 35 caracteres alfanuméricos.
     **/
    private String codigoOND = null;

    @XmlElement(name = "nomeOND")
    @ApiModelProperty(value = "Nome Operador Não Designado. Máximo de 250 caracteres alfanuméricos, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Nome Operador Não Designado. Máximo de 250 caracteres alfanuméricos, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String nomeOND = null;

    @XmlElement(name = "valorProvII")
    @ApiModelProperty(value = "Valor Provisionado do ICMS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor Provisionado do ICMS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorProvII = null;

    @XmlElement(name = "valorProvICMS")
    @ApiModelProperty(value = "Valor Provisionado do II. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor Provisionado do II. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorProvICMS = null;

    @XmlElement(name = "valorProvCBS")
    @ApiModelProperty(value = "Valor Provisionado do CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor Provisionado do CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorProvCBS = null;

    @XmlElement(name = "valorProvIBSEstadual")
    @ApiModelProperty(value = "Valor Provisionado do IBS Estadual. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor Provisionado do IBS Estadual. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorProvIBSEstadual = null;

    @XmlElement(name = "valorProvIBSMunicipal")
    @ApiModelProperty(value = "Valor Provisionado do IBS Municipal. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor Provisionado do IBS Municipal. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorProvIBSMunicipal = null;

    @XmlElement(name = "dataCompra")
    @ApiModelProperty(value = "Data da compra.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data da compra.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataCompra = null;

    /**
     * Código Empresa de Comércio Eletrônico. TIN number ou CNPJ (quando for empresa brasileira). Máximo de 35 caracteres alfanuméricos.
     *
     * @return codigoECE
     **/
    @JsonProperty("codigoECE")
    @Size(min = 1, max = 35)
    public String getCodigoECE() {
        return codigoECE;
    }

    public void setCodigoECE(String codigoECE) {
        this.codigoECE = codigoECE;
    }

    public RemessaConformeRegRetLoteDIRDTO codigoECE(String codigoECE) {
        this.codigoECE = codigoECE;
        return this;
    }

    /**
     * Nome Empresa de Comércio Eletrônico. TIN number ou CNPJ (quando for empresa brasileira). Máximo de 250 caracteres alfanuméricos, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return nomeECE
     **/
    @JsonProperty("nomeECE")
    @Size(min = 0, max = 250)
    public String getNomeECE() {
        return nomeECE;
    }

    public void setNomeECE(String nomeECE) {
        this.nomeECE = nomeECE;
    }

    public RemessaConformeRegRetLoteDIRDTO nomeECE(String nomeECE) {
        this.nomeECE = nomeECE;
        return this;
    }

    /**
     * Código Operador Não Designado. Máximo de 35 caracteres alfanuméricos.
     *
     * @return codigoOND
     **/
    @JsonProperty("codigoOND")
    @Size(min = 1, max = 35)
    public String getCodigoOND() {
        return codigoOND;
    }

    public void setCodigoOND(String codigoOND) {
        this.codigoOND = codigoOND;
    }

    public RemessaConformeRegRetLoteDIRDTO codigoOND(String codigoOND) {
        this.codigoOND = codigoOND;
        return this;
    }

    /**
     * Nome Operador Não Designado. Máximo de 250 caracteres alfanuméricos, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return nomeOND
     **/
    @JsonProperty("nomeOND")
    @Size(min = 1, max = 250)
    public String getNomeOND() {
        return nomeOND;
    }

    public void setNomeOND(String nomeOND) {
        this.nomeOND = nomeOND;
    }

    public RemessaConformeRegRetLoteDIRDTO nomeOND(String nomeOND) {
        this.nomeOND = nomeOND;
        return this;
    }

    /**
     * Valor Provisionado do ICMS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorProvII
     **/
    @JsonProperty("valorProvII")
    public BigDecimal getValorProvII() {
        return valorProvII;
    }

    public void setValorProvII(BigDecimal valorProvII) {
        this.valorProvII = valorProvII;
    }

    public RemessaConformeRegRetLoteDIRDTO valorProvII(BigDecimal valorProvII) {
        this.valorProvII = valorProvII;
        return this;
    }

    /**
     * Valor Provisionado do II. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorProvICMS
     **/
    @JsonProperty("valorProvICMS")
    public BigDecimal getValorProvICMS() {
        return valorProvICMS;
    }

    public void setValorProvICMS(BigDecimal valorProvICMS) {
        this.valorProvICMS = valorProvICMS;
    }

    public RemessaConformeRegRetLoteDIRDTO valorProvICMS(BigDecimal valorProvICMS) {
        this.valorProvICMS = valorProvICMS;
        return this;
    }

    /**
     * Valor Provisionado do CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorProvCBS
     **/
    @JsonProperty("valorProvCBS")
    public BigDecimal getValorProvCBS() {
        return valorProvCBS;
    }

    public void setValorProvCBS(BigDecimal valorProvCBS) {
        this.valorProvCBS = valorProvCBS;
    }

    public RemessaConformeRegRetLoteDIRDTO valorProvCBS(BigDecimal valorProvCBS) {
        this.valorProvCBS = valorProvCBS;
        return this;
    }

    /**
     * Valor Provisionado do IBS Estadual. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorProvIBSEstadual
     **/
    @JsonProperty("valorProvIBSEstadual")
    public BigDecimal getValorProvIBSEstadual() {
        return valorProvIBSEstadual;
    }

    public void setValorProvIBSEstadual(BigDecimal valorProvIBSEstadual) {
        this.valorProvIBSEstadual = valorProvIBSEstadual;
    }

    public RemessaConformeRegRetLoteDIRDTO valorProvIBSEstadual(BigDecimal valorProvIBSEstadual) {
        this.valorProvIBSEstadual = valorProvIBSEstadual;
        return this;
    }

    /**
     * Valor Provisionado do IBS Municipal. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorProvIBSMunicipal
     **/
    @JsonProperty("valorProvIBSMunicipal")
    public BigDecimal getValorProvIBSMunicipal() {
        return valorProvIBSMunicipal;
    }

    public void setValorProvIBSMunicipal(BigDecimal valorProvIBSMunicipal) {
        this.valorProvIBSMunicipal = valorProvIBSMunicipal;
    }

    public RemessaConformeRegRetLoteDIRDTO valorProvIBSMunicipal(BigDecimal valorProvIBSMunicipal) {
        this.valorProvIBSMunicipal = valorProvIBSMunicipal;
        return this;
    }

    /**
     * Data da compra.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataCompra
     **/
    @JsonProperty("dataCompra")
    public OffsetDateTime getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(OffsetDateTime dataCompra) {
        this.dataCompra = dataCompra;
    }

    public RemessaConformeRegRetLoteDIRDTO dataCompra(OffsetDateTime dataCompra) {
        this.dataCompra = dataCompra;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RemessaConformeRegRetLoteDIRDTO {\n" +
                "    codigoECE: " + toIndentedString(codigoECE) + "\n" +
                "    nomeECE: " + toIndentedString(nomeECE) + "\n" +
                "    codigoOND: " + toIndentedString(codigoOND) + "\n" +
                "    nomeOND: " + toIndentedString(nomeOND) + "\n" +
                "    valorProvII: " + toIndentedString(valorProvII) + "\n" +
                "    valorProvICMS: " + toIndentedString(valorProvICMS) + "\n" +
                "    valorProvCBS: " + toIndentedString(valorProvCBS) + "\n" +
                "    valorProvIBSEstadual: " + toIndentedString(valorProvIBSEstadual) + "\n" +
                "    valorProvIBSMunicipal: " + toIndentedString(valorProvIBSMunicipal) + "\n" +
                "    dataCompra: " + toIndentedString(dataCompra) + "\n" +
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
