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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoRegRetLoteRemessaDTO", propOrder =
        {"numeroRemessa", "numeroDIR", "versaoDIR", "novaSituacaoRemessa", "valorTotalBRL", "valorTotalUSD", "valorTributavelBRL", "valorTributavelUSD", "valorFreteBRL", "valorFreteUSD", "valorIIBRL", "valorMultasBRL", "txCambioDtRegistro", "valorCBSBRL", "valorIBSEstadualBRL", "valorIBSMunicipalBRL", "ocorrencias", "mercadorias"
        })

@XmlRootElement(name = "ResultadoRegRetLoteRemessaDTO")
public class ResultadoRegRetLoteRemessaDTO {

    @XmlElement(name = "numeroRemessa", required = true)
    @ApiModelProperty(required = true, value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "numeroDIR", required = true)
    @ApiModelProperty(required = true, value = "Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.")
    /**
     * Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.
     **/
    private String numeroDIR = null;

    @XmlElement(name = "versaoDIR", required = true)
    @ApiModelProperty(required = true, value = "Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).")
    /**
     * Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).
     **/
    private String versaoDIR = null;

    @XmlElement(name = "novaSituacaoRemessa", required = true)
    @ApiModelProperty(required = true, value = "Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.")
    /**
     * Código da nova situação da remessa. O código da situação é composto por até 2 dígitos.
     **/
    private Integer novaSituacaoRemessa = null;

    @XmlElement(name = "valorTotalBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalBRL = null;

    @XmlElement(name = "valorTotalUSD", required = true)
    @ApiModelProperty(required = true, value = "Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalUSD = null;

    @XmlElement(name = "valorTributavelBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelBRL = null;

    @XmlElement(name = "valorTributavelUSD", required = true)
    @ApiModelProperty(required = true, value = "Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelUSD = null;

    @XmlElement(name = "valorFreteBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorFreteBRL = null;

    @XmlElement(name = "valorFreteUSD", required = true)
    @ApiModelProperty(required = true, value = "Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorFreteUSD = null;

    @XmlElement(name = "valorIIBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIIBRL = null;

    @XmlElement(name = "valorMultasBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorMultasBRL = null;

    @XmlElement(name = "txCambioDtRegistro", required = true)
    @ApiModelProperty(required = true, value = "Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal txCambioDtRegistro = null;

    @XmlElement(name = "valorCBSBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBSBRL = null;

    @XmlElement(name = "valorIBSEstadualBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSEstadualBRL = null;

    @XmlElement(name = "valorIBSMunicipalBRL", required = true)
    @ApiModelProperty(required = true, value = "Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSMunicipalBRL = null;

    @XmlElement(name = "ocorrencias", required = true)
    @ApiModelProperty(required = true, value = "Lista de ocorrências.")
    @Valid
    /**
     * Lista de ocorrências.
     **/
    private List<ResultadoOcorrenciaDTO> ocorrencias = new ArrayList<>();

    @XmlElement(name = "mercadorias")
    @ApiModelProperty(value = "Lista de mercadorias.")
    @Valid
    /**
     * Lista de mercadorias.
     **/
    private List<ResultadoConsultaMercadoriaDTO> mercadorias = null;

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

    public ResultadoRegRetLoteRemessaDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.
     *
     * @return numeroDIR
     **/
    @JsonProperty("numeroDIR")
    @NotNull
    public String getNumeroDIR() {
        return numeroDIR;
    }

    public void setNumeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
    }

    public ResultadoRegRetLoteRemessaDTO numeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
        return this;
    }

    /**
     * Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).
     *
     * @return versaoDIR
     **/
    @JsonProperty("versaoDIR")
    @NotNull
    public String getVersaoDIR() {
        return versaoDIR;
    }

    public void setVersaoDIR(String versaoDIR) {
        this.versaoDIR = versaoDIR;
    }

    public ResultadoRegRetLoteRemessaDTO versaoDIR(String versaoDIR) {
        this.versaoDIR = versaoDIR;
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

    public ResultadoRegRetLoteRemessaDTO novaSituacaoRemessa(Integer novaSituacaoRemessa) {
        this.novaSituacaoRemessa = novaSituacaoRemessa;
        return this;
    }

    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalBRL
     **/
    @JsonProperty("valorTotalBRL")
    @NotNull
    public BigDecimal getValorTotalBRL() {
        return valorTotalBRL;
    }

    public void setValorTotalBRL(BigDecimal valorTotalBRL) {
        this.valorTotalBRL = valorTotalBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorTotalBRL(BigDecimal valorTotalBRL) {
        this.valorTotalBRL = valorTotalBRL;
        return this;
    }

    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalUSD
     **/
    @JsonProperty("valorTotalUSD")
    @NotNull
    public BigDecimal getValorTotalUSD() {
        return valorTotalUSD;
    }

    public void setValorTotalUSD(BigDecimal valorTotalUSD) {
        this.valorTotalUSD = valorTotalUSD;
    }

    public ResultadoRegRetLoteRemessaDTO valorTotalUSD(BigDecimal valorTotalUSD) {
        this.valorTotalUSD = valorTotalUSD;
        return this;
    }

    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelBRL
     **/
    @JsonProperty("valorTributavelBRL")
    @NotNull
    public BigDecimal getValorTributavelBRL() {
        return valorTributavelBRL;
    }

    public void setValorTributavelBRL(BigDecimal valorTributavelBRL) {
        this.valorTributavelBRL = valorTributavelBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorTributavelBRL(BigDecimal valorTributavelBRL) {
        this.valorTributavelBRL = valorTributavelBRL;
        return this;
    }

    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelUSD
     **/
    @JsonProperty("valorTributavelUSD")
    @NotNull
    public BigDecimal getValorTributavelUSD() {
        return valorTributavelUSD;
    }

    public void setValorTributavelUSD(BigDecimal valorTributavelUSD) {
        this.valorTributavelUSD = valorTributavelUSD;
    }

    public ResultadoRegRetLoteRemessaDTO valorTributavelUSD(BigDecimal valorTributavelUSD) {
        this.valorTributavelUSD = valorTributavelUSD;
        return this;
    }

    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorFreteBRL
     **/
    @JsonProperty("valorFreteBRL")
    @NotNull
    public BigDecimal getValorFreteBRL() {
        return valorFreteBRL;
    }

    public void setValorFreteBRL(BigDecimal valorFreteBRL) {
        this.valorFreteBRL = valorFreteBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorFreteBRL(BigDecimal valorFreteBRL) {
        this.valorFreteBRL = valorFreteBRL;
        return this;
    }

    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorFreteUSD
     **/
    @JsonProperty("valorFreteUSD")
    @NotNull
    public BigDecimal getValorFreteUSD() {
        return valorFreteUSD;
    }

    public void setValorFreteUSD(BigDecimal valorFreteUSD) {
        this.valorFreteUSD = valorFreteUSD;
    }

    public ResultadoRegRetLoteRemessaDTO valorFreteUSD(BigDecimal valorFreteUSD) {
        this.valorFreteUSD = valorFreteUSD;
        return this;
    }

    /**
     * Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIIBRL
     **/
    @JsonProperty("valorIIBRL")
    @NotNull
    public BigDecimal getValorIIBRL() {
        return valorIIBRL;
    }

    public void setValorIIBRL(BigDecimal valorIIBRL) {
        this.valorIIBRL = valorIIBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorIIBRL(BigDecimal valorIIBRL) {
        this.valorIIBRL = valorIIBRL;
        return this;
    }

    /**
     * Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorMultasBRL
     **/
    @JsonProperty("valorMultasBRL")
    @NotNull
    public BigDecimal getValorMultasBRL() {
        return valorMultasBRL;
    }

    public void setValorMultasBRL(BigDecimal valorMultasBRL) {
        this.valorMultasBRL = valorMultasBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorMultasBRL(BigDecimal valorMultasBRL) {
        this.valorMultasBRL = valorMultasBRL;
        return this;
    }

    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     *
     * @return txCambioDtRegistro
     **/
    @JsonProperty("txCambioDtRegistro")
    @NotNull
    public BigDecimal getTxCambioDtRegistro() {
        return txCambioDtRegistro;
    }

    public void setTxCambioDtRegistro(BigDecimal txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
    }

    public ResultadoRegRetLoteRemessaDTO txCambioDtRegistro(BigDecimal txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
        return this;
    }

    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorCBSBRL
     **/
    @JsonProperty("valorCBSBRL")
    @NotNull
    public BigDecimal getValorCBSBRL() {
        return valorCBSBRL;
    }

    public void setValorCBSBRL(BigDecimal valorCBSBRL) {
        this.valorCBSBRL = valorCBSBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorCBSBRL(BigDecimal valorCBSBRL) {
        this.valorCBSBRL = valorCBSBRL;
        return this;
    }

    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSEstadualBRL
     **/
    @JsonProperty("valorIBSEstadualBRL")
    @NotNull
    public BigDecimal getValorIBSEstadualBRL() {
        return valorIBSEstadualBRL;
    }

    public void setValorIBSEstadualBRL(BigDecimal valorIBSEstadualBRL) {
        this.valorIBSEstadualBRL = valorIBSEstadualBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorIBSEstadualBRL(BigDecimal valorIBSEstadualBRL) {
        this.valorIBSEstadualBRL = valorIBSEstadualBRL;
        return this;
    }

    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSMunicipalBRL
     **/
    @JsonProperty("valorIBSMunicipalBRL")
    @NotNull
    public BigDecimal getValorIBSMunicipalBRL() {
        return valorIBSMunicipalBRL;
    }

    public void setValorIBSMunicipalBRL(BigDecimal valorIBSMunicipalBRL) {
        this.valorIBSMunicipalBRL = valorIBSMunicipalBRL;
    }

    public ResultadoRegRetLoteRemessaDTO valorIBSMunicipalBRL(BigDecimal valorIBSMunicipalBRL) {
        this.valorIBSMunicipalBRL = valorIBSMunicipalBRL;
        return this;
    }

    /**
     * Lista de ocorrências.
     *
     * @return ocorrencias
     **/
    @JsonProperty("ocorrencias")
    @NotNull
    public List<ResultadoOcorrenciaDTO> getOcorrencias() {
        return ocorrencias;
    }

    public void setOcorrencias(List<ResultadoOcorrenciaDTO> ocorrencias) {
        this.ocorrencias = ocorrencias;
    }

    public ResultadoRegRetLoteRemessaDTO ocorrencias(List<ResultadoOcorrenciaDTO> ocorrencias) {
        this.ocorrencias = ocorrencias;
        return this;
    }

    public ResultadoRegRetLoteRemessaDTO addOcorrenciasItem(ResultadoOcorrenciaDTO ocorrenciasItem) {
        this.ocorrencias.add(ocorrenciasItem);
        return this;
    }

    /**
     * Lista de mercadorias.
     *
     * @return mercadorias
     **/
    @JsonProperty("mercadorias")
    public List<ResultadoConsultaMercadoriaDTO> getMercadorias() {
        return mercadorias;
    }

    public void setMercadorias(List<ResultadoConsultaMercadoriaDTO> mercadorias) {
        this.mercadorias = mercadorias;
    }

    public ResultadoRegRetLoteRemessaDTO mercadorias(List<ResultadoConsultaMercadoriaDTO> mercadorias) {
        this.mercadorias = mercadorias;
        return this;
    }

    public ResultadoRegRetLoteRemessaDTO addMercadoriasItem(ResultadoConsultaMercadoriaDTO mercadoriasItem) {
        this.mercadorias.add(mercadoriasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoRegRetLoteRemessaDTO {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroDIR: " + toIndentedString(numeroDIR) + "\n" +
                "    versaoDIR: " + toIndentedString(versaoDIR) + "\n" +
                "    novaSituacaoRemessa: " + toIndentedString(novaSituacaoRemessa) + "\n" +
                "    valorTotalBRL: " + toIndentedString(valorTotalBRL) + "\n" +
                "    valorTotalUSD: " + toIndentedString(valorTotalUSD) + "\n" +
                "    valorTributavelBRL: " + toIndentedString(valorTributavelBRL) + "\n" +
                "    valorTributavelUSD: " + toIndentedString(valorTributavelUSD) + "\n" +
                "    valorFreteBRL: " + toIndentedString(valorFreteBRL) + "\n" +
                "    valorFreteUSD: " + toIndentedString(valorFreteUSD) + "\n" +
                "    valorIIBRL: " + toIndentedString(valorIIBRL) + "\n" +
                "    valorMultasBRL: " + toIndentedString(valorMultasBRL) + "\n" +
                "    txCambioDtRegistro: " + toIndentedString(txCambioDtRegistro) + "\n" +
                "    valorCBSBRL: " + toIndentedString(valorCBSBRL) + "\n" +
                "    valorIBSEstadualBRL: " + toIndentedString(valorIBSEstadualBRL) + "\n" +
                "    valorIBSMunicipalBRL: " + toIndentedString(valorIBSMunicipalBRL) + "\n" +
                "    ocorrencias: " + toIndentedString(ocorrencias) + "\n" +
                "    mercadorias: " + toIndentedString(mercadorias) + "\n" +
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
