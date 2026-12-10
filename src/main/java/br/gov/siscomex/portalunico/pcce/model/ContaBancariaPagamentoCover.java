package br.gov.siscomex.portalunico.pcce.model;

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
@XmlType(name = "ContaBancariaPagamentoCover", propOrder =
        {"codBanco", "dvConta", "numAgencia", "numConta"
        })

@XmlRootElement(name = "ContaBancariaPagamentoCover")
/**
 * Dados da conta bancária
 **/
@ApiModel(description = "Dados da conta bancária")
public class ContaBancariaPagamentoCover {

    @XmlElement(name = "codBanco", required = true)
    @ApiModelProperty(example = "001", required = true, value = "Código da instituição financeira (COMPE)<br>Formato: Inteiro, com até 3 digitos")
    /**
     * Código da instituição financeira (COMPE)<br>Formato: Inteiro, com até 3 digitos
     **/
    private String codBanco = null;

    @XmlElement(name = "dvConta", required = true)
    @ApiModelProperty(example = "7", required = true, value = "Dígito verificador da conta<br>Tamanho: 1 caractere")
    /**
     * Dígito verificador da conta<br>Tamanho: 1 caractere
     **/
    private String dvConta = null;

    @XmlElement(name = "numAgencia", required = true)
    @ApiModelProperty(example = "1234", required = true, value = "Número da agência sem dígito verificador<br>Formato: Inteiro, com até 4 digitos")
    /**
     * Número da agência sem dígito verificador<br>Formato: Inteiro, com até 4 digitos
     **/
    private String numAgencia = null;

    @XmlElement(name = "numConta", required = true)
    @ApiModelProperty(example = "123456789", required = true, value = "Número da conta sem dígito verificador<br>Tamanho máximo: 15 caracteres")
    /**
     * Número da conta sem dígito verificador<br>Tamanho máximo: 15 caracteres
     **/
    private String numConta = null;

    /**
     * Código da instituição financeira (COMPE)&lt;br&gt;Formato: Inteiro, com até 3 digitos
     *
     * @return codBanco
     **/
    @JsonProperty("codBanco")
    @NotNull
    public String getCodBanco() {
        return codBanco;
    }

    public void setCodBanco(String codBanco) {
        this.codBanco = codBanco;
    }

    public ContaBancariaPagamentoCover codBanco(String codBanco) {
        this.codBanco = codBanco;
        return this;
    }

    /**
     * Dígito verificador da conta&lt;br&gt;Tamanho: 1 caractere
     *
     * @return dvConta
     **/
    @JsonProperty("dvConta")
    @NotNull
    public String getDvConta() {
        return dvConta;
    }

    public void setDvConta(String dvConta) {
        this.dvConta = dvConta;
    }

    public ContaBancariaPagamentoCover dvConta(String dvConta) {
        this.dvConta = dvConta;
        return this;
    }

    /**
     * Número da agência sem dígito verificador&lt;br&gt;Formato: Inteiro, com até 4 digitos
     *
     * @return numAgencia
     **/
    @JsonProperty("numAgencia")
    @NotNull
    public String getNumAgencia() {
        return numAgencia;
    }

    public void setNumAgencia(String numAgencia) {
        this.numAgencia = numAgencia;
    }

    public ContaBancariaPagamentoCover numAgencia(String numAgencia) {
        this.numAgencia = numAgencia;
        return this;
    }

    /**
     * Número da conta sem dígito verificador&lt;br&gt;Tamanho máximo: 15 caracteres
     *
     * @return numConta
     **/
    @JsonProperty("numConta")
    @NotNull
    public String getNumConta() {
        return numConta;
    }

    public void setNumConta(String numConta) {
        this.numConta = numConta;
    }

    public ContaBancariaPagamentoCover numConta(String numConta) {
        this.numConta = numConta;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ContaBancariaPagamentoCover {\n" +
                "    codBanco: " + toIndentedString(codBanco) + "\n" +
                "    dvConta: " + toIndentedString(dvConta) + "\n" +
                "    numAgencia: " + toIndentedString(numAgencia) + "\n" +
                "    numConta: " + toIndentedString(numConta) + "\n" +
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
