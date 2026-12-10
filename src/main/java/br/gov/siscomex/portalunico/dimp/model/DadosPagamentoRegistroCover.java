package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DadosPagamentoRegistroCover", propOrder =
        {"banco", "agencia", "conta", "contaDV"
        })

@XmlRootElement(name = "DadosPagamentoRegistroCover")
/**
 * Dados bancários para pagamento. Tem que estar cadastrado no PCCE.
 **/
@ApiModel(description = "Dados bancários para pagamento. Tem que estar cadastrado no PCCE.")
public class DadosPagamentoRegistroCover {

    @XmlElement(name = "banco", required = true)
    @ApiModelProperty(example = "001", required = true, value = "Código do banco.<br>Tamanho: 3<br>Formato: 'NNN'")
    /**
     * Código do banco.<br>Tamanho: 3<br>Formato: 'NNN'
     **/
    private String banco = null;

    @XmlElement(name = "agencia", required = true)
    @ApiModelProperty(example = "0123", required = true, value = "Código da agência.<br>Tamanho: 4<br>Formato: 'NNNN'")
    /**
     * Código da agência.<br>Tamanho: 4<br>Formato: 'NNNN'
     **/
    private String agencia = null;

    @XmlElement(name = "conta", required = true)
    @ApiModelProperty(example = "012345678912345", required = true, value = "Número da conta.<br>Tamanho mínimo: 1<br>Tamanho máximo: 15<br>Formato: 'NNNNNNNNNNNNNNN'")
    /**
     * Número da conta.<br>Tamanho mínimo: 1<br>Tamanho máximo: 15<br>Formato: 'NNNNNNNNNNNNNNN'
     **/
    private String conta = null;

    @XmlElement(name = "contaDV", required = true)
    @ApiModelProperty(example = "1", required = true, value = "Dígito verificador da conta.<br>Tamanho: 1<br>Formato: 'N'")
    /**
     * Dígito verificador da conta.<br>Tamanho: 1<br>Formato: 'N'
     **/
    private String contaDV = null;

    /**
     * Código do banco.&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;NNN&#39;
     *
     * @return banco
     **/
    @JsonProperty("banco")
    @NotNull
    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public DadosPagamentoRegistroCover banco(String banco) {
        this.banco = banco;
        return this;
    }

    /**
     * Código da agência.&lt;br&gt;Tamanho: 4&lt;br&gt;Formato: &#39;NNNN&#39;
     *
     * @return agencia
     **/
    @JsonProperty("agencia")
    @NotNull
    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public DadosPagamentoRegistroCover agencia(String agencia) {
        this.agencia = agencia;
        return this;
    }

    /**
     * Número da conta.&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 15&lt;br&gt;Formato: &#39;NNNNNNNNNNNNNNN&#39;
     *
     * @return conta
     **/
    @JsonProperty("conta")
    @NotNull
    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public DadosPagamentoRegistroCover conta(String conta) {
        this.conta = conta;
        return this;
    }

    /**
     * Dígito verificador da conta.&lt;br&gt;Tamanho: 1&lt;br&gt;Formato: &#39;N&#39;
     *
     * @return contaDV
     **/
    @JsonProperty("contaDV")
    @NotNull
    public String getContaDV() {
        return contaDV;
    }

    public void setContaDV(String contaDV) {
        this.contaDV = contaDV;
    }

    public DadosPagamentoRegistroCover contaDV(String contaDV) {
        this.contaDV = contaDV;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosPagamentoRegistroCover {\n" +
                "    banco: " + toIndentedString(banco) + "\n" +
                "    agencia: " + toIndentedString(agencia) + "\n" +
                "    conta: " + toIndentedString(conta) + "\n" +
                "    contaDV: " + toIndentedString(contaDV) + "\n" +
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
