package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoConsultaPessoaDTO", propOrder =
        {"nome", "conta", "endereco"
        })

@XmlRootElement(name = "ResultadoConsultaPessoaDTO")
public class ResultadoConsultaPessoaDTO {

    @XmlElement(name = "nome")
    @ApiModelProperty(value = "Nome da pessoa física ou jurídica. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Nome da pessoa física ou jurídica. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String nome = null;

    @XmlElement(name = "conta")
    @ApiModelProperty(value = "Código da conta da pessoa com o operador. Máximo de 10 caracteres alfanuméricos.")
    /**
     * Código da conta da pessoa com o operador. Máximo de 10 caracteres alfanuméricos.
     **/
    private String conta = null;

    @XmlElement(name = "endereco")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaPessoaEnderecoDTO endereco = null;

    /**
     * Nome da pessoa física ou jurídica. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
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

    public ResultadoConsultaPessoaDTO nome(String nome) {
        this.nome = nome;
        return this;
    }

    /**
     * Código da conta da pessoa com o operador. Máximo de 10 caracteres alfanuméricos.
     *
     * @return conta
     **/
    @JsonProperty("conta")
    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public ResultadoConsultaPessoaDTO conta(String conta) {
        this.conta = conta;
        return this;
    }

    /**
     * Get endereco
     *
     * @return endereco
     **/
    @JsonProperty("endereco")
    public ResultadoConsultaPessoaEnderecoDTO getEndereco() {
        return endereco;
    }

    public void setEndereco(ResultadoConsultaPessoaEnderecoDTO endereco) {
        this.endereco = endereco;
    }

    public ResultadoConsultaPessoaDTO endereco(ResultadoConsultaPessoaEnderecoDTO endereco) {
        this.endereco = endereco;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaPessoaDTO {\n" +
                "    nome: " + toIndentedString(nome) + "\n" +
                "    conta: " + toIndentedString(conta) + "\n" +
                "    endereco: " + toIndentedString(endereco) + "\n" +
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
