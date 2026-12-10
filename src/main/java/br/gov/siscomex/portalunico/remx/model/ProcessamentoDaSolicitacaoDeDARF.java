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
import java.time.OffsetDateTime;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProcessamentoDaSolicitacaoDeDARF", propOrder =
        {"numeroProtocolo", "situacao", "cnpj", "dataHorarioEnvio", "dataHoraProcessamento", "contribuinte", "numeroDocumento", "valorTotalPagamento", "dataHoraEmissao", "codigoBarrasDarf", "codigoBarrasCampo1", "codigoBarrasCampo2", "codigoBarrasCampo3", "codigoBarrasCampo4", "qrCodePix", "dataLimitePagamento", "erros"
        })

@XmlRootElement(name = "ProcessamentoDaSolicitacaoDeDARF")
public class ProcessamentoDaSolicitacaoDeDARF {

    @XmlElement(name = "numeroProtocolo", required = true)
    @ApiModelProperty(required = true, value = "Número do protocolo composto por 36 caracteres alfanuméricos. Este campo é criado pelo sistema e deve ser usado para consulta do resultado.")
    /**
     * Número do protocolo composto por 36 caracteres alfanuméricos. Este campo é criado pelo sistema e deve ser usado para consulta do resultado.
     **/
    private String numeroProtocolo = null;

    @XmlElement(name = "situacao", required = true)
    @ApiModelProperty(required = true, value = "Situacao do processamento. Valores pré-definidos:<br/>0 - Aguardando processamento;<br/>1 - Processamento concluído.")
    /**
     * Situacao do processamento. Valores pré-definidos:<br/>0 - Aguardando processamento;<br/>1 - Processamento concluído.
     **/
    private Integer situacao = null;

    @XmlElement(name = "cnpj", required = true)
    @ApiModelProperty(required = true, value = "CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.")
    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.
     **/
    private String cnpj = null;

    @XmlElement(name = "dataHorarioEnvio", required = true)
    @ApiModelProperty(required = true, value = "Data e horário do envio do Json de consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do envio do Json de consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHorarioEnvio = null;

    @XmlElement(name = "dataHoraProcessamento")
    @ApiModelProperty(value = "Data e horário do processamento da consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do processamento da consulta.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHoraProcessamento = null;

    @XmlElement(name = "contribuinte", required = true)
    @ApiModelProperty(required = true, value = "CPF ou CNPJ do contribuinte. Composto por onze (11) caracteres numéricos para CPF ou quatorze (14) caracteres alfanuméricos para CNPJ. Não deve conter caracteres como ‘.’,’-‘ e ‘/’.")
    /**
     * CPF ou CNPJ do contribuinte. Composto por onze (11) caracteres numéricos para CPF ou quatorze (14) caracteres alfanuméricos para CNPJ. Não deve conter caracteres como ‘.’,’-‘ e ‘/’.
     **/
    private String contribuinte = null;

    @XmlElement(name = "numeroDocumento", required = true)
    @ApiModelProperty(required = true, value = "Número do documento gerado pelo SENDA.  O número do documento é composto por 17 caracteres numéricos.")
    /**
     * Número do documento gerado pelo SENDA.  O número do documento é composto por 17 caracteres numéricos.
     **/
    private String numeroDocumento = null;

    @XmlElement(name = "valorTotalPagamento", required = true)
    @ApiModelProperty(required = true, value = "Valor total a ser pago pelo DARF. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total a ser pago pelo DARF. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalPagamento = null;

    @XmlElement(name = "dataHoraEmissao")
    @ApiModelProperty(value = "Data/Hora do momento da emissão do documento pelo SENDA. <br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data/Hora do momento da emissão do documento pelo SENDA. <br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHoraEmissao = null;

    @XmlElement(name = "codigoBarrasDarf")
    @ApiModelProperty(value = "O número do código de barras completo é composto por 44 caracteres numéricos, ou seja, sem os DV dos quatro campos da barra.")
    /**
     * O número do código de barras completo é composto por 44 caracteres numéricos, ou seja, sem os DV dos quatro campos da barra.
     **/
    private String codigoBarrasDarf = null;

    @XmlElement(name = "codigoBarrasCampo1")
    @ApiModelProperty(value = " Primeira parte do código de barras do DARF, composto por 12 caracteres numéricos.")
    /**
     *  Primeira parte do código de barras do DARF, composto por 12 caracteres numéricos.
     **/
    private String codigoBarrasCampo1 = null;

    @XmlElement(name = "codigoBarrasCampo2")
    @ApiModelProperty(value = " Segunda parte do código de barras do DARF, composto por 12 caracteres numéricos.")
    /**
     *  Segunda parte do código de barras do DARF, composto por 12 caracteres numéricos.
     **/
    private String codigoBarrasCampo2 = null;

    @XmlElement(name = "codigoBarrasCampo3")
    @ApiModelProperty(value = " Terceira parte do código de barras do DARF, composto por 12 caracteres numéricos.")
    /**
     *  Terceira parte do código de barras do DARF, composto por 12 caracteres numéricos.
     **/
    private String codigoBarrasCampo3 = null;

    @XmlElement(name = "codigoBarrasCampo4")
    @ApiModelProperty(value = " Quarta parte do código de barras do DARF, composto por 12 caracteres numéricos.")
    /**
     *  Quarta parte do código de barras do DARF, composto por 12 caracteres numéricos.
     **/
    private String codigoBarrasCampo4 = null;

    @XmlElement(name = "qrCodePix")
    @ApiModelProperty(value = "QrCode Pix do documento para pagamento no formato Pix-Copia-e-Cola")
    /**
     * QrCode Pix do documento para pagamento no formato Pix-Copia-e-Cola
     **/
    private String qrCodePix = null;

    @XmlElement(name = "dataLimitePagamento")
    @ApiModelProperty(value = "Data limite para pagamento do DARF, preenchida com o valor idêntico à data de venciomento.")
    /**
     * Data limite para pagamento do DARF, preenchida com o valor idêntico à data de venciomento.
     **/
    private OffsetDateTime dataLimitePagamento = null;

    @XmlElement(name = "erros")
    @ApiModelProperty(value = "Lista de erros.")
    @Valid
    /**
     * Lista de erros.
     **/
    private List<ResultadoErroDTO> erros = null;

    /**
     * Número do protocolo composto por 36 caracteres alfanuméricos. Este campo é criado pelo sistema e deve ser usado para consulta do resultado.
     *
     * @return numeroProtocolo
     **/
    @JsonProperty("numeroProtocolo")
    @NotNull
    public String getNumeroProtocolo() {
        return numeroProtocolo;
    }

    public void setNumeroProtocolo(String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
    }

    public ProcessamentoDaSolicitacaoDeDARF numeroProtocolo(String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
        return this;
    }

    /**
     * Situacao do processamento. Valores pré-definidos:&lt;br/&gt;0 - Aguardando processamento;&lt;br/&gt;1 - Processamento concluído.
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    @NotNull
    public Integer getSituacao() {
        return situacao;
    }

    public void setSituacao(Integer situacao) {
        this.situacao = situacao;
    }

    public ProcessamentoDaSolicitacaoDeDARF situacao(Integer situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como &#39;.&#39;, &#39;-&#39; e &#39;/&#39;.
     *
     * @return cnpj
     **/
    @JsonProperty("cnpj")
    @NotNull
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public ProcessamentoDaSolicitacaoDeDARF cnpj(String cnpj) {
        this.cnpj = cnpj;
        return this;
    }

    /**
     * Data e horário do envio do Json de consulta.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHorarioEnvio
     **/
    @JsonProperty("dataHorarioEnvio")
    @NotNull
    public OffsetDateTime getDataHorarioEnvio() {
        return dataHorarioEnvio;
    }

    public void setDataHorarioEnvio(OffsetDateTime dataHorarioEnvio) {
        this.dataHorarioEnvio = dataHorarioEnvio;
    }

    public ProcessamentoDaSolicitacaoDeDARF dataHorarioEnvio(OffsetDateTime dataHorarioEnvio) {
        this.dataHorarioEnvio = dataHorarioEnvio;
        return this;
    }

    /**
     * Data e horário do processamento da consulta.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHoraProcessamento
     **/
    @JsonProperty("dataHoraProcessamento")
    public OffsetDateTime getDataHoraProcessamento() {
        return dataHoraProcessamento;
    }

    public void setDataHoraProcessamento(OffsetDateTime dataHoraProcessamento) {
        this.dataHoraProcessamento = dataHoraProcessamento;
    }

    public ProcessamentoDaSolicitacaoDeDARF dataHoraProcessamento(OffsetDateTime dataHoraProcessamento) {
        this.dataHoraProcessamento = dataHoraProcessamento;
        return this;
    }

    /**
     * CPF ou CNPJ do contribuinte. Composto por onze (11) caracteres numéricos para CPF ou quatorze (14) caracteres alfanuméricos para CNPJ. Não deve conter caracteres como ‘.’,’-‘ e ‘/’.
     *
     * @return contribuinte
     **/
    @JsonProperty("contribuinte")
    @NotNull
    public String getContribuinte() {
        return contribuinte;
    }

    public void setContribuinte(String contribuinte) {
        this.contribuinte = contribuinte;
    }

    public ProcessamentoDaSolicitacaoDeDARF contribuinte(String contribuinte) {
        this.contribuinte = contribuinte;
        return this;
    }

    /**
     * Número do documento gerado pelo SENDA.  O número do documento é composto por 17 caracteres numéricos.
     *
     * @return numeroDocumento
     **/
    @JsonProperty("numeroDocumento")
    @NotNull
    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public ProcessamentoDaSolicitacaoDeDARF numeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
        return this;
    }

    /**
     * Valor total a ser pago pelo DARF. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalPagamento
     **/
    @JsonProperty("valorTotalPagamento")
    @NotNull
    public BigDecimal getValorTotalPagamento() {
        return valorTotalPagamento;
    }

    public void setValorTotalPagamento(BigDecimal valorTotalPagamento) {
        this.valorTotalPagamento = valorTotalPagamento;
    }

    public ProcessamentoDaSolicitacaoDeDARF valorTotalPagamento(BigDecimal valorTotalPagamento) {
        this.valorTotalPagamento = valorTotalPagamento;
        return this;
    }

    /**
     * Data/Hora do momento da emissão do documento pelo SENDA. &lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHoraEmissao
     **/
    @JsonProperty("dataHoraEmissao")
    public OffsetDateTime getDataHoraEmissao() {
        return dataHoraEmissao;
    }

    public void setDataHoraEmissao(OffsetDateTime dataHoraEmissao) {
        this.dataHoraEmissao = dataHoraEmissao;
    }

    public ProcessamentoDaSolicitacaoDeDARF dataHoraEmissao(OffsetDateTime dataHoraEmissao) {
        this.dataHoraEmissao = dataHoraEmissao;
        return this;
    }

    /**
     * O número do código de barras completo é composto por 44 caracteres numéricos, ou seja, sem os DV dos quatro campos da barra.
     *
     * @return codigoBarrasDarf
     **/
    @JsonProperty("codigoBarrasDarf")
    public String getCodigoBarrasDarf() {
        return codigoBarrasDarf;
    }

    public void setCodigoBarrasDarf(String codigoBarrasDarf) {
        this.codigoBarrasDarf = codigoBarrasDarf;
    }

    public ProcessamentoDaSolicitacaoDeDARF codigoBarrasDarf(String codigoBarrasDarf) {
        this.codigoBarrasDarf = codigoBarrasDarf;
        return this;
    }

    /**
     * Primeira parte do código de barras do DARF, composto por 12 caracteres numéricos.
     *
     * @return codigoBarrasCampo1
     **/
    @JsonProperty("codigoBarrasCampo1")
    public String getCodigoBarrasCampo1() {
        return codigoBarrasCampo1;
    }

    public void setCodigoBarrasCampo1(String codigoBarrasCampo1) {
        this.codigoBarrasCampo1 = codigoBarrasCampo1;
    }

    public ProcessamentoDaSolicitacaoDeDARF codigoBarrasCampo1(String codigoBarrasCampo1) {
        this.codigoBarrasCampo1 = codigoBarrasCampo1;
        return this;
    }

    /**
     * Segunda parte do código de barras do DARF, composto por 12 caracteres numéricos.
     *
     * @return codigoBarrasCampo2
     **/
    @JsonProperty("codigoBarrasCampo2")
    public String getCodigoBarrasCampo2() {
        return codigoBarrasCampo2;
    }

    public void setCodigoBarrasCampo2(String codigoBarrasCampo2) {
        this.codigoBarrasCampo2 = codigoBarrasCampo2;
    }

    public ProcessamentoDaSolicitacaoDeDARF codigoBarrasCampo2(String codigoBarrasCampo2) {
        this.codigoBarrasCampo2 = codigoBarrasCampo2;
        return this;
    }

    /**
     * Terceira parte do código de barras do DARF, composto por 12 caracteres numéricos.
     *
     * @return codigoBarrasCampo3
     **/
    @JsonProperty("codigoBarrasCampo3")
    public String getCodigoBarrasCampo3() {
        return codigoBarrasCampo3;
    }

    public void setCodigoBarrasCampo3(String codigoBarrasCampo3) {
        this.codigoBarrasCampo3 = codigoBarrasCampo3;
    }

    public ProcessamentoDaSolicitacaoDeDARF codigoBarrasCampo3(String codigoBarrasCampo3) {
        this.codigoBarrasCampo3 = codigoBarrasCampo3;
        return this;
    }

    /**
     * Quarta parte do código de barras do DARF, composto por 12 caracteres numéricos.
     *
     * @return codigoBarrasCampo4
     **/
    @JsonProperty("codigoBarrasCampo4")
    public String getCodigoBarrasCampo4() {
        return codigoBarrasCampo4;
    }

    public void setCodigoBarrasCampo4(String codigoBarrasCampo4) {
        this.codigoBarrasCampo4 = codigoBarrasCampo4;
    }

    public ProcessamentoDaSolicitacaoDeDARF codigoBarrasCampo4(String codigoBarrasCampo4) {
        this.codigoBarrasCampo4 = codigoBarrasCampo4;
        return this;
    }

    /**
     * QrCode Pix do documento para pagamento no formato Pix-Copia-e-Cola
     *
     * @return qrCodePix
     **/
    @JsonProperty("qrCodePix")
    public String getQrCodePix() {
        return qrCodePix;
    }

    public void setQrCodePix(String qrCodePix) {
        this.qrCodePix = qrCodePix;
    }

    public ProcessamentoDaSolicitacaoDeDARF qrCodePix(String qrCodePix) {
        this.qrCodePix = qrCodePix;
        return this;
    }

    /**
     * Data limite para pagamento do DARF, preenchida com o valor idêntico à data de venciomento.
     *
     * @return dataLimitePagamento
     **/
    @JsonProperty("dataLimitePagamento")
    public OffsetDateTime getDataLimitePagamento() {
        return dataLimitePagamento;
    }

    public void setDataLimitePagamento(OffsetDateTime dataLimitePagamento) {
        this.dataLimitePagamento = dataLimitePagamento;
    }

    public ProcessamentoDaSolicitacaoDeDARF dataLimitePagamento(OffsetDateTime dataLimitePagamento) {
        this.dataLimitePagamento = dataLimitePagamento;
        return this;
    }

    /**
     * Lista de erros.
     *
     * @return erros
     **/
    @JsonProperty("erros")
    public List<ResultadoErroDTO> getErros() {
        return erros;
    }

    public void setErros(List<ResultadoErroDTO> erros) {
        this.erros = erros;
    }

    public ProcessamentoDaSolicitacaoDeDARF erros(List<ResultadoErroDTO> erros) {
        this.erros = erros;
        return this;
    }

    public ProcessamentoDaSolicitacaoDeDARF addErrosItem(ResultadoErroDTO errosItem) {
        this.erros.add(errosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ProcessamentoDaSolicitacaoDeDARF {\n" +
                "    numeroProtocolo: " + toIndentedString(numeroProtocolo) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    cnpj: " + toIndentedString(cnpj) + "\n" +
                "    dataHorarioEnvio: " + toIndentedString(dataHorarioEnvio) + "\n" +
                "    dataHoraProcessamento: " + toIndentedString(dataHoraProcessamento) + "\n" +
                "    contribuinte: " + toIndentedString(contribuinte) + "\n" +
                "    numeroDocumento: " + toIndentedString(numeroDocumento) + "\n" +
                "    valorTotalPagamento: " + toIndentedString(valorTotalPagamento) + "\n" +
                "    dataHoraEmissao: " + toIndentedString(dataHoraEmissao) + "\n" +
                "    codigoBarrasDarf: " + toIndentedString(codigoBarrasDarf) + "\n" +
                "    codigoBarrasCampo1: " + toIndentedString(codigoBarrasCampo1) + "\n" +
                "    codigoBarrasCampo2: " + toIndentedString(codigoBarrasCampo2) + "\n" +
                "    codigoBarrasCampo3: " + toIndentedString(codigoBarrasCampo3) + "\n" +
                "    codigoBarrasCampo4: " + toIndentedString(codigoBarrasCampo4) + "\n" +
                "    qrCodePix: " + toIndentedString(qrCodePix) + "\n" +
                "    dataLimitePagamento: " + toIndentedString(dataLimitePagamento) + "\n" +
                "    erros: " + toIndentedString(erros) + "\n" +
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
