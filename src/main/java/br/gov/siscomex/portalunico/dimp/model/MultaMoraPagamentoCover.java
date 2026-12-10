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
@XmlType(name = "MultaMoraPagamentoCover", propOrder =
        {"codigoReceita", "valor", "dataPagamentoMultaMora", "bancoMultaMora", "agenciaMultaMora", "contaMultaMora"
        })

@XmlRootElement(name = "MultaMoraPagamentoCover")
/**
 * Informações sobre a Multa de Mora.
 **/
@ApiModel(description = "Informações sobre a Multa de Mora.")
public class MultaMoraPagamentoCover {

    @XmlElement(name = "codigoReceita")
    @ApiModelProperty(example = "5602", value = "Código da receita.<br>Tamanho: 4<br>Formato: 'NNNN'")
    /**
     * Código da receita.<br>Tamanho: 4<br>Formato: 'NNNN'
     **/
    private String codigoReceita = null;

    @XmlElement(name = "valor")
    @ApiModelProperty(example = "100.1", value = "Valor de multa de mora.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    /**
     * Valor de multa de mora.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private Double valor = null;

    @XmlElement(name = "dataPagamentoMultaMora")
    @ApiModelProperty(example = "2021-05-25T15:53:18-0300", value = "Data de pagamento de multa de mora.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'")
    /**
     * Data de pagamento de multa de mora.<br>Formato: 'yyyy-MM-dd'T'HH:mm:ssZ'
     **/
    private String dataPagamentoMultaMora = null;

    @XmlElement(name = "bancoMultaMora")
    @ApiModelProperty(example = "001", value = "Código do banco.<br>Valor mínimo: 1<br>Valor máximo: 999")
    /**
     * Código do banco.<br>Valor mínimo: 1<br>Valor máximo: 999
     **/
    private String bancoMultaMora = null;

    @XmlElement(name = "agenciaMultaMora")
    @ApiModelProperty(example = "3521", value = "Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4")
    /**
     * Número da agência<br>Tamanho mínimo: 1<br>Tamanho máximo: 4
     **/
    private String agenciaMultaMora = null;

    @XmlElement(name = "contaMultaMora")
    @ApiModelProperty(example = "707070", value = "Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10")
    /**
     * Número da conta<br>Tamanho mínimo: 1<br>Tamanho máximo: 10
     **/
    private String contaMultaMora = null;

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

    public MultaMoraPagamentoCover codigoReceita(String codigoReceita) {
        this.codigoReceita = codigoReceita;
        return this;
    }

    /**
     * Valor de multa de mora.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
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

    public MultaMoraPagamentoCover valor(Double valor) {
        this.valor = valor;
        return this;
    }

    /**
     * Data de pagamento de multa de mora.&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;T&#39;HH:mm:ssZ&#39;
     *
     * @return dataPagamentoMultaMora
     **/
    @JsonProperty("dataPagamentoMultaMora")
    public String getDataPagamentoMultaMora() {
        return dataPagamentoMultaMora;
    }

    public void setDataPagamentoMultaMora(String dataPagamentoMultaMora) {
        this.dataPagamentoMultaMora = dataPagamentoMultaMora;
    }

    public MultaMoraPagamentoCover dataPagamentoMultaMora(String dataPagamentoMultaMora) {
        this.dataPagamentoMultaMora = dataPagamentoMultaMora;
        return this;
    }

    /**
     * Código do banco.&lt;br&gt;Valor mínimo: 1&lt;br&gt;Valor máximo: 999
     *
     * @return bancoMultaMora
     **/
    @JsonProperty("bancoMultaMora")
    public String getBancoMultaMora() {
        return bancoMultaMora;
    }

    public void setBancoMultaMora(String bancoMultaMora) {
        this.bancoMultaMora = bancoMultaMora;
    }

    public MultaMoraPagamentoCover bancoMultaMora(String bancoMultaMora) {
        this.bancoMultaMora = bancoMultaMora;
        return this;
    }

    /**
     * Número da agência&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 4
     *
     * @return agenciaMultaMora
     **/
    @JsonProperty("agenciaMultaMora")
    public String getAgenciaMultaMora() {
        return agenciaMultaMora;
    }

    public void setAgenciaMultaMora(String agenciaMultaMora) {
        this.agenciaMultaMora = agenciaMultaMora;
    }

    public MultaMoraPagamentoCover agenciaMultaMora(String agenciaMultaMora) {
        this.agenciaMultaMora = agenciaMultaMora;
        return this;
    }

    /**
     * Número da conta&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 10
     *
     * @return contaMultaMora
     **/
    @JsonProperty("contaMultaMora")
    public String getContaMultaMora() {
        return contaMultaMora;
    }

    public void setContaMultaMora(String contaMultaMora) {
        this.contaMultaMora = contaMultaMora;
    }

    public MultaMoraPagamentoCover contaMultaMora(String contaMultaMora) {
        this.contaMultaMora = contaMultaMora;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class MultaMoraPagamentoCover {\n" +
                "    codigoReceita: " + toIndentedString(codigoReceita) + "\n" +
                "    valor: " + toIndentedString(valor) + "\n" +
                "    dataPagamentoMultaMora: " + toIndentedString(dataPagamentoMultaMora) + "\n" +
                "    bancoMultaMora: " + toIndentedString(bancoMultaMora) + "\n" +
                "    agenciaMultaMora: " + toIndentedString(agenciaMultaMora) + "\n" +
                "    contaMultaMora: " + toIndentedString(contaMultaMora) + "\n" +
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
