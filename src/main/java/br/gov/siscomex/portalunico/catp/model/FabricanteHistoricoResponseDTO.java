package br.gov.siscomex.portalunico.catp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FabricanteHistoricoResponseDTO", propOrder =
        {"data", "usuario", "operacao", "conhecido", "codigoPais", "cpfCnpjTin", "codigo", "nome"
        })

@XmlRootElement(name = "FabricanteHistoricoResponseDTO")
public class FabricanteHistoricoResponseDTO {

    @XmlElement(name = "data")
    @ApiModelProperty(value = "Data do evento.<br>Tamanho: 10<br>Formato: 'yyyy-MM-dd'")
    /**
     * Data do evento.<br>Tamanho: 10<br>Formato: 'yyyy-MM-dd'
     **/
    private OffsetDateTime data = null;

    @XmlElement(name = "usuario")
    @ApiModelProperty(example = "111.111.111-11", value = "CPF do usuário que efetuou a alteração (exemplo: '111.111.111-11') <br>Tamanho máximo: 14")
    /**
     * CPF do usuário que efetuou a alteração (exemplo: '111.111.111-11') <br>Tamanho máximo: 14
     **/
    private String usuario = null;

    @XmlElement(name = "operacao")
    @ApiModelProperty(example = "Inclusão", value = "Código e descrição da operação <br>Domínio: <br>(Inclusão <br>Exclusão)")
    /**
     * Código e descrição da operação <br>Domínio: <br>(Inclusão <br>Exclusão)
     **/
    private String operacao = null;

    @XmlElement(name = "conhecido")
    @ApiModelProperty(example = "true", value = "Fabricante conhecido? <br>Domínio: <br>(true <br>false)")
    /**
     * Fabricante conhecido? <br>Domínio: <br>(true <br>false)
     **/
    private String conhecido = null;

    @XmlElement(name = "codigoPais")
    @ApiModelProperty(example = "DE", value = "Código do país de origem no formato ISO 3166<br>Tamanho: 2<br>Formato: 'AA'")
    /**
     * Código do país de origem no formato ISO 3166<br>Tamanho: 2<br>Formato: 'AA'
     **/
    private String codigoPais = null;

    @XmlElement(name = "cpfCnpjTin")
    @ApiModelProperty(value = "CPF ou CNPJ ou TIN do fabricante")
    /**
     * CPF ou CNPJ ou TIN do fabricante
     **/
    private String cpfCnpjTin = null;

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "OPE_1", value = "Código do Operador Estrangeiro<br>Tamanho: 35")
    /**
     * Código do Operador Estrangeiro<br>Tamanho: 35
     **/
    private String codigo = null;

    @XmlElement(name = "nome")
    @ApiModelProperty(example = "Fornecedor 123", value = "Nome/Razão Social do Operador Estrangeiro<br>Tamanho mínimo: 1<br>Tamanho máximo: 150")
    /**
     * Nome/Razão Social do Operador Estrangeiro<br>Tamanho mínimo: 1<br>Tamanho máximo: 150
     **/
    private String nome = null;

    /**
     * Data do evento.&lt;br&gt;Tamanho: 10&lt;br&gt;Formato: &#39;yyyy-MM-dd&#39;
     *
     * @return data
     **/
    @JsonProperty("data")
    public OffsetDateTime getData() {
        return data;
    }

    public void setData(OffsetDateTime data) {
        this.data = data;
    }

    public FabricanteHistoricoResponseDTO data(OffsetDateTime data) {
        this.data = data;
        return this;
    }

    /**
     * CPF do usuário que efetuou a alteração (exemplo: &#39;111.111.111-11&#39;) &lt;br&gt;Tamanho máximo: 14
     *
     * @return usuario
     **/
    @JsonProperty("usuario")
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public FabricanteHistoricoResponseDTO usuario(String usuario) {
        this.usuario = usuario;
        return this;
    }

    /**
     * Código e descrição da operação &lt;br&gt;Domínio: &lt;br&gt;(Inclusão &lt;br&gt;Exclusão)
     *
     * @return operacao
     **/
    @JsonProperty("operacao")
    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    public FabricanteHistoricoResponseDTO operacao(String operacao) {
        this.operacao = operacao;
        return this;
    }

    /**
     * Fabricante conhecido? &lt;br&gt;Domínio: &lt;br&gt;(true &lt;br&gt;false)
     *
     * @return conhecido
     **/
    @JsonProperty("conhecido")
    public String getConhecido() {
        return conhecido;
    }

    public void setConhecido(String conhecido) {
        this.conhecido = conhecido;
    }

    public FabricanteHistoricoResponseDTO conhecido(String conhecido) {
        this.conhecido = conhecido;
        return this;
    }

    /**
     * Código do país de origem no formato ISO 3166&lt;br&gt;Tamanho: 2&lt;br&gt;Formato: &#39;AA&#39;
     *
     * @return codigoPais
     **/
    @JsonProperty("codigoPais")
    public String getCodigoPais() {
        return codigoPais;
    }

    public void setCodigoPais(String codigoPais) {
        this.codigoPais = codigoPais;
    }

    public FabricanteHistoricoResponseDTO codigoPais(String codigoPais) {
        this.codigoPais = codigoPais;
        return this;
    }

    /**
     * CPF ou CNPJ ou TIN do fabricante
     *
     * @return cpfCnpjTin
     **/
    @JsonProperty("cpfCnpjTin")
    public String getCpfCnpjTin() {
        return cpfCnpjTin;
    }

    public void setCpfCnpjTin(String cpfCnpjTin) {
        this.cpfCnpjTin = cpfCnpjTin;
    }

    public FabricanteHistoricoResponseDTO cpfCnpjTin(String cpfCnpjTin) {
        this.cpfCnpjTin = cpfCnpjTin;
        return this;
    }

    /**
     * Código do Operador Estrangeiro&lt;br&gt;Tamanho: 35
     *
     * @return codigo
     **/
    @JsonProperty("codigo")
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public FabricanteHistoricoResponseDTO codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Nome/Razão Social do Operador Estrangeiro&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 150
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

    public FabricanteHistoricoResponseDTO nome(String nome) {
        this.nome = nome;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class FabricanteHistoricoResponseDTO {\n" +
                "    data: " + toIndentedString(data) + "\n" +
                "    usuario: " + toIndentedString(usuario) + "\n" +
                "    operacao: " + toIndentedString(operacao) + "\n" +
                "    conhecido: " + toIndentedString(conhecido) + "\n" +
                "    codigoPais: " + toIndentedString(codigoPais) + "\n" +
                "    cpfCnpjTin: " + toIndentedString(cpfCnpjTin) + "\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
                "    nome: " + toIndentedString(nome) + "\n" +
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
