package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EnderecoLiExternalDTO", propOrder =
        {"logradouro", "numero", "complemento", "bairro", "cidade", "cep", "uf", "estado"
        })

@XmlRootElement(name = "EnderecoLiExternalDTO")
public class EnderecoLiExternalDTO {

    @XmlElement(name = "logradouro")
    @ApiModelProperty(value = "")
    private String logradouro = null;

    @XmlElement(name = "numero")
    @ApiModelProperty(value = "")
    private String numero = null;

    @XmlElement(name = "complemento")
    @ApiModelProperty(value = "")
    private String complemento = null;

    @XmlElement(name = "bairro")
    @ApiModelProperty(value = "")
    private String bairro = null;

    @XmlElement(name = "cidade")
    @ApiModelProperty(value = "")
    private String cidade = null;

    @XmlElement(name = "cep")
    @ApiModelProperty(value = "")
    private String cep = null;

    @XmlElement(name = "uf")
    @ApiModelProperty(value = "")
    private String uf = null;

    @XmlElement(name = "estado")
    @ApiModelProperty(value = "")
    private String estado = null;

    /**
     * Get logradouro
     *
     * @return logradouro
     **/
    @JsonProperty("logradouro")
    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public EnderecoLiExternalDTO logradouro(String logradouro) {
        this.logradouro = logradouro;
        return this;
    }

    /**
     * Get numero
     *
     * @return numero
     **/
    @JsonProperty("numero")
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public EnderecoLiExternalDTO numero(String numero) {
        this.numero = numero;
        return this;
    }

    /**
     * Get complemento
     *
     * @return complemento
     **/
    @JsonProperty("complemento")
    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public EnderecoLiExternalDTO complemento(String complemento) {
        this.complemento = complemento;
        return this;
    }

    /**
     * Get bairro
     *
     * @return bairro
     **/
    @JsonProperty("bairro")
    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public EnderecoLiExternalDTO bairro(String bairro) {
        this.bairro = bairro;
        return this;
    }

    /**
     * Get cidade
     *
     * @return cidade
     **/
    @JsonProperty("cidade")
    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public EnderecoLiExternalDTO cidade(String cidade) {
        this.cidade = cidade;
        return this;
    }

    /**
     * Get cep
     *
     * @return cep
     **/
    @JsonProperty("cep")
    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public EnderecoLiExternalDTO cep(String cep) {
        this.cep = cep;
        return this;
    }

    /**
     * Get uf
     *
     * @return uf
     **/
    @JsonProperty("uf")
    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public EnderecoLiExternalDTO uf(String uf) {
        this.uf = uf;
        return this;
    }

    /**
     * Get estado
     *
     * @return estado
     **/
    @JsonProperty("estado")
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public EnderecoLiExternalDTO estado(String estado) {
        this.estado = estado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class EnderecoLiExternalDTO {\n" +
                "    logradouro: " + toIndentedString(logradouro) + "\n" +
                "    numero: " + toIndentedString(numero) + "\n" +
                "    complemento: " + toIndentedString(complemento) + "\n" +
                "    bairro: " + toIndentedString(bairro) + "\n" +
                "    cidade: " + toIndentedString(cidade) + "\n" +
                "    cep: " + toIndentedString(cep) + "\n" +
                "    uf: " + toIndentedString(uf) + "\n" +
                "    estado: " + toIndentedString(estado) + "\n" +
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
