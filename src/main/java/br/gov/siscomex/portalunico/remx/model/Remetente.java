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
@XmlType(name = "Remetente", propOrder =
        {"tipoDocumento", "documentoIdentificacaoFiscal", "nome", "conta", "enderecoRemetente"
        })

@XmlRootElement(name = "Remetente")
public class Remetente {

    @XmlElement(name = "tipoDocumento")
    @ApiModelProperty(example = "1", value = "Tipo do documento de identificação fiscal da pessoa.<br/>1 – CPF.<br/>2 – CNPJ.<br/>3 – Passaporte.<br/>5 – TIN Number.<br/>Sempre que o atributo 'documento' for inserido no Json, o atributo 'tipoDocumento' deve acompanhá-lo.")
    /**
     * Tipo do documento de identificação fiscal da pessoa.<br/>1 – CPF.<br/>2 – CNPJ.<br/>3 – Passaporte.<br/>5 – TIN Number.<br/>Sempre que o atributo 'documento' for inserido no Json, o atributo 'tipoDocumento' deve acompanhá-lo.
     **/
    private String tipoDocumento = null;

    @XmlElement(name = "documentoIdentificacaoFiscal")
    @ApiModelProperty(example = "98765432100", value = "Documento de identificação fiscal da pessoa.<br/>Caso seja CPF – 11 caracteres numéricos.<br/>Caso seja CNPJ – 14 caracteres alfanuméricos.<br/>Caso seja Passaporte – Até 10 caracteres alfanuméricos.<br/>Sempre que o atributo 'documento' for inserido no Json, o atributo 'tipoDocumento' deve acompanhá-lo.")
    /**
     * Documento de identificação fiscal da pessoa.<br/>Caso seja CPF – 11 caracteres numéricos.<br/>Caso seja CNPJ – 14 caracteres alfanuméricos.<br/>Caso seja Passaporte – Até 10 caracteres alfanuméricos.<br/>Sempre que o atributo 'documento' for inserido no Json, o atributo 'tipoDocumento' deve acompanhá-lo.
     **/
    private String documentoIdentificacaoFiscal = null;

    @XmlElement(name = "nome")
    @ApiModelProperty(example = "Maria dos Santos", value = "Nome da pessoa física ou jurídica. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Nome da pessoa física ou jurídica. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String nome = null;

    @XmlElement(name = "conta")
    @ApiModelProperty(example = "654321", value = "Código da conta da pessoa com o operador. Máximo de 10 caracteres alfanuméricos.")
    /**
     * Código da conta da pessoa com o operador. Máximo de 10 caracteres alfanuméricos.
     **/
    private String conta = null;

    @XmlElement(name = "enderecoRemetente")
    @ApiModelProperty(value = "")
    @Valid
    private Endereco enderecoRemetente = null;

    /**
     * Tipo do documento de identificação fiscal da pessoa.&lt;br/&gt;1 – CPF.&lt;br/&gt;2 – CNPJ.&lt;br/&gt;3 – Passaporte.&lt;br/&gt;5 – TIN Number.&lt;br/&gt;Sempre que o atributo &#39;documento&#39; for inserido no Json, o atributo &#39;tipoDocumento&#39; deve acompanhá-lo.
     *
     * @return tipoDocumento
     **/
    @JsonProperty("tipoDocumento")
    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Remetente tipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
        return this;
    }

    /**
     * Documento de identificação fiscal da pessoa.&lt;br/&gt;Caso seja CPF – 11 caracteres numéricos.&lt;br/&gt;Caso seja CNPJ – 14 caracteres alfanuméricos.&lt;br/&gt;Caso seja Passaporte – Até 10 caracteres alfanuméricos.&lt;br/&gt;Sempre que o atributo &#39;documento&#39; for inserido no Json, o atributo &#39;tipoDocumento&#39; deve acompanhá-lo.
     *
     * @return documentoIdentificacaoFiscal
     **/
    @JsonProperty("documentoIdentificacaoFiscal")
    public String getDocumentoIdentificacaoFiscal() {
        return documentoIdentificacaoFiscal;
    }

    public void setDocumentoIdentificacaoFiscal(String documentoIdentificacaoFiscal) {
        this.documentoIdentificacaoFiscal = documentoIdentificacaoFiscal;
    }

    public Remetente documentoIdentificacaoFiscal(String documentoIdentificacaoFiscal) {
        this.documentoIdentificacaoFiscal = documentoIdentificacaoFiscal;
        return this;
    }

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

    public Remetente nome(String nome) {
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

    public Remetente conta(String conta) {
        this.conta = conta;
        return this;
    }

    /**
     * Get enderecoRemetente
     *
     * @return enderecoRemetente
     **/
    @JsonProperty("enderecoRemetente")
    public Endereco getEnderecoRemetente() {
        return enderecoRemetente;
    }

    public void setEnderecoRemetente(Endereco enderecoRemetente) {
        this.enderecoRemetente = enderecoRemetente;
    }

    public Remetente enderecoRemetente(Endereco enderecoRemetente) {
        this.enderecoRemetente = enderecoRemetente;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Remetente {\n" +
                "    tipoDocumento: " + toIndentedString(tipoDocumento) + "\n" +
                "    documentoIdentificacaoFiscal: " + toIndentedString(documentoIdentificacaoFiscal) + "\n" +
                "    nome: " + toIndentedString(nome) + "\n" +
                "    conta: " + toIndentedString(conta) + "\n" +
                "    enderecoRemetente: " + toIndentedString(enderecoRemetente) + "\n" +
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
