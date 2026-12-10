package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MultaOficioPagamentoCover", propOrder =
        {"codigoReceita", "valor", "dataPagamentoMultaOficio", "bancoMultaOficio", "agenciaMultaOficio", "contaMultaOficio"
        })

@XmlRootElement(name = "MultaOficioPagamentoCover")
/**
 * Informações sobre a Multa de Ofício.
 **/
@ApiModel(description = "Informações sobre a Multa de Ofício.")
public class MultaOficioPagamentoCover {

    @XmlElement(name = "codigoReceita")
    @ApiModelProperty(example = "5602", value = "Código da receita.<br>Tamanho: 4<br>Formato: 'NNNN'")
    /**
     * Código da receita.<br>Tamanho: 4<br>Formato: 'NNNN'
     **/
    private String codigoReceita = null;

    @XmlElement(name = "valor")
    @ApiModelProperty(example = "100.1", value = "Valor de multa de ofício.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    /**
     * Valor de multa de ofício.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private Double valor = null;

    @XmlElement(name = "dataPagamentoMultaOficio")
    @ApiModelProperty(example = "2021-05-25T15:53:18-0300", value = "Data de pagamento de multa de ofício.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'")
    /**
     * Data de pagamento de multa de ofício.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'
     **/
    private String dataPagamentoMultaOficio = null;

    @XmlElement(name = "bancoMultaOficio")
    @ApiModelProperty(example = "001", value = "Código do banco.<br>Valor mínimo: 1<br>Valor máximo: 999")
    /**
     * Código do banco.<br>Valor mínimo: 1<br>Valor máximo: 999
     **/
    private String bancoMultaOficio = null;

    @XmlElement(name = "agenciaMultaOficio")
    @ApiModelProperty(example = "3521", value = "Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4")
    /**
     * Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4
     **/
    private String agenciaMultaOficio = null;

    @XmlElement(name = "contaMultaOficio")
    @ApiModelProperty(example = "707070", value = "Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10")
    /**
     * Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10
     **/
    private String contaMultaOficio = null;

    /**
     * Código da receita.&lt;br&gt;Tamanho: 4&lt;br&gt;Formato: &#39;NNNN&#39;
     *
     * @return codigoReceita
     **/
    @JsonProperty("codigoReceita")
    public String getCodigoReceita() {
        return codigoReceita;
    }

    public void setCodigoReceita(String codigoReceita) {
        this.codigoReceita = codigoReceita;
    }

    public MultaOficioPagamentoCover codigoReceita(String codigoReceita) {
        this.codigoReceita = codigoReceita;
        return this;
    }

    /**
     * Valor de multa de ofício.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valor
     **/
    @JsonProperty("valor")
    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public MultaOficioPagamentoCover valor(Double valor) {
        this.valor = valor;
        return this;
    }

    /**
     * Data de pagamento de multa de ofício.&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ssZ&#39;
     *
     * @return dataPagamentoMultaOficio
     **/
    @JsonProperty("dataPagamentoMultaOficio")
    public String getDataPagamentoMultaOficio() {
        return dataPagamentoMultaOficio;
    }

    public void setDataPagamentoMultaOficio(String dataPagamentoMultaOficio) {
        this.dataPagamentoMultaOficio = dataPagamentoMultaOficio;
    }

    public MultaOficioPagamentoCover dataPagamentoMultaOficio(String dataPagamentoMultaOficio) {
        this.dataPagamentoMultaOficio = dataPagamentoMultaOficio;
        return this;
    }

    /**
     * Código do banco.&lt;br&gt;Valor mínimo: 1&lt;br&gt;Valor máximo: 999
     *
     * @return bancoMultaOficio
     **/
    @JsonProperty("bancoMultaOficio")
    public String getBancoMultaOficio() {
        return bancoMultaOficio;
    }

    public void setBancoMultaOficio(String bancoMultaOficio) {
        this.bancoMultaOficio = bancoMultaOficio;
    }

    public MultaOficioPagamentoCover bancoMultaOficio(String bancoMultaOficio) {
        this.bancoMultaOficio = bancoMultaOficio;
        return this;
    }

    /**
     * Número da agência&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 4
     *
     * @return agenciaMultaOficio
     **/
    @JsonProperty("agenciaMultaOficio")
    public String getAgenciaMultaOficio() {
        return agenciaMultaOficio;
    }

    public void setAgenciaMultaOficio(String agenciaMultaOficio) {
        this.agenciaMultaOficio = agenciaMultaOficio;
    }

    public MultaOficioPagamentoCover agenciaMultaOficio(String agenciaMultaOficio) {
        this.agenciaMultaOficio = agenciaMultaOficio;
        return this;
    }

    /**
     * Número da conta&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 10
     *
     * @return contaMultaOficio
     **/
    @JsonProperty("contaMultaOficio")
    public String getContaMultaOficio() {
        return contaMultaOficio;
    }

    public void setContaMultaOficio(String contaMultaOficio) {
        this.contaMultaOficio = contaMultaOficio;
    }

    public MultaOficioPagamentoCover contaMultaOficio(String contaMultaOficio) {
        this.contaMultaOficio = contaMultaOficio;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class MultaOficioPagamentoCover {\n" +
                "    codigoReceita: " + toIndentedString(codigoReceita) + "\n" +
                "    valor: " + toIndentedString(valor) + "\n" +
                "    dataPagamentoMultaOficio: " + toIndentedString(dataPagamentoMultaOficio) + "\n" +
                "    bancoMultaOficio: " + toIndentedString(bancoMultaOficio) + "\n" +
                "    agenciaMultaOficio: " + toIndentedString(agenciaMultaOficio) + "\n" +
                "    contaMultaOficio: " + toIndentedString(contaMultaOficio) + "\n" +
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
