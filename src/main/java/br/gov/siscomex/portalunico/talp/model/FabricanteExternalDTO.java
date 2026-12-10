package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FabricanteExternalDTO", propOrder =
        {"nome", "paisOrigem", "responsavel", "email", "endereco", "paisAquisicao"
        })

@XmlRootElement(name = "FabricanteExternalDTO")
public class FabricanteExternalDTO {

    @XmlElement(name = "nome")
    @ApiModelProperty(value = "")
    private String nome = null;

    @XmlElement(name = "paisOrigem")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO paisOrigem = null;

    @XmlElement(name = "responsavel")
    @ApiModelProperty(value = "")
    private String responsavel = null;

    @XmlElement(name = "email")
    @ApiModelProperty(value = "")
    private String email = null;

    @XmlElement(name = "endereco")
    @ApiModelProperty(value = "")
    @Valid
    private EnderecoLiExternalDTO endereco = null;

    @XmlElement(name = "paisAquisicao")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO paisAquisicao = null;

    /**
     * Get nome
     *
     * @return nome
     **/
    @JsonProperty("nome")
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public FabricanteExternalDTO nome(String nome) {
        this.nome = nome;
        return this;
    }

    /**
     * Get paisOrigem
     *
     * @return paisOrigem
     **/
    @JsonProperty("paisOrigem")
    public CodigoDescricaoExternalDTO getPaisOrigem() {
        return paisOrigem;
    }

    public void setPaisOrigem(CodigoDescricaoExternalDTO paisOrigem) {
        this.paisOrigem = paisOrigem;
    }

    public FabricanteExternalDTO paisOrigem(CodigoDescricaoExternalDTO paisOrigem) {
        this.paisOrigem = paisOrigem;
        return this;
    }

    /**
     * Get responsavel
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

    public FabricanteExternalDTO responsavel(String responsavel) {
        this.responsavel = responsavel;
        return this;
    }

    /**
     * Get email
     *
     * @return email
     **/
    @JsonProperty("email")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public FabricanteExternalDTO email(String email) {
        this.email = email;
        return this;
    }

    /**
     * Get endereco
     *
     * @return endereco
     **/
    @JsonProperty("endereco")
    public EnderecoLiExternalDTO getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoLiExternalDTO endereco) {
        this.endereco = endereco;
    }

    public FabricanteExternalDTO endereco(EnderecoLiExternalDTO endereco) {
        this.endereco = endereco;
        return this;
    }

    /**
     * Get paisAquisicao
     *
     * @return paisAquisicao
     **/
    @JsonProperty("paisAquisicao")
    public CodigoDescricaoExternalDTO getPaisAquisicao() {
        return paisAquisicao;
    }

    public void setPaisAquisicao(CodigoDescricaoExternalDTO paisAquisicao) {
        this.paisAquisicao = paisAquisicao;
    }

    public FabricanteExternalDTO paisAquisicao(CodigoDescricaoExternalDTO paisAquisicao) {
        this.paisAquisicao = paisAquisicao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class FabricanteExternalDTO {\n" +
                "    nome: " + toIndentedString(nome) + "\n" +
                "    paisOrigem: " + toIndentedString(paisOrigem) + "\n" +
                "    responsavel: " + toIndentedString(responsavel) + "\n" +
                "    email: " + toIndentedString(email) + "\n" +
                "    endereco: " + toIndentedString(endereco) + "\n" +
                "    paisAquisicao: " + toIndentedString(paisAquisicao) + "\n" +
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
