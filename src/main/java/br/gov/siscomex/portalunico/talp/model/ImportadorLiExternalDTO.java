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
@XmlType(name = "ImportadorLiExternalDTO", propOrder =
        {"tipoImportador", "identificacao", "nome", "paisImportador", "atividadeEconomica", "naturezaJuridica", "endereco", "telefone"
        })

@XmlRootElement(name = "ImportadorLiExternalDTO")
public class ImportadorLiExternalDTO {

    @XmlElement(name = "tipoImportador")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO tipoImportador = null;

    @XmlElement(name = "identificacao")
    @ApiModelProperty(value = "")
    private String identificacao = null;

    @XmlElement(name = "nome")
    @ApiModelProperty(value = "")
    private String nome = null;

    @XmlElement(name = "paisImportador")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO paisImportador = null;

    @XmlElement(name = "atividadeEconomica")
    @ApiModelProperty(value = "")
    private String atividadeEconomica = null;

    @XmlElement(name = "naturezaJuridica")
    @ApiModelProperty(value = "")
    private String naturezaJuridica = null;

    @XmlElement(name = "endereco")
    @ApiModelProperty(value = "")
    @Valid
    private EnderecoLiExternalDTO endereco = null;

    @XmlElement(name = "telefone")
    @ApiModelProperty(value = "")
    private String telefone = null;

    /**
     * Get tipoImportador
     *
     * @return tipoImportador
     **/
    @JsonProperty("tipoImportador")
    public CodigoDescricaoExternalDTO getTipoImportador() {
        return tipoImportador;
    }

    public void setTipoImportador(CodigoDescricaoExternalDTO tipoImportador) {
        this.tipoImportador = tipoImportador;
    }

    public ImportadorLiExternalDTO tipoImportador(CodigoDescricaoExternalDTO tipoImportador) {
        this.tipoImportador = tipoImportador;
        return this;
    }

    /**
     * Get identificacao
     *
     * @return identificacao
     **/
    @JsonProperty("identificacao")
    public String getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(String identificacao) {
        this.identificacao = identificacao;
    }

    public ImportadorLiExternalDTO identificacao(String identificacao) {
        this.identificacao = identificacao;
        return this;
    }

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

    public ImportadorLiExternalDTO nome(String nome) {
        this.nome = nome;
        return this;
    }

    /**
     * Get paisImportador
     *
     * @return paisImportador
     **/
    @JsonProperty("paisImportador")
    public CodigoDescricaoExternalDTO getPaisImportador() {
        return paisImportador;
    }

    public void setPaisImportador(CodigoDescricaoExternalDTO paisImportador) {
        this.paisImportador = paisImportador;
    }

    public ImportadorLiExternalDTO paisImportador(CodigoDescricaoExternalDTO paisImportador) {
        this.paisImportador = paisImportador;
        return this;
    }

    /**
     * Get atividadeEconomica
     *
     * @return atividadeEconomica
     **/
    @JsonProperty("atividadeEconomica")
    public String getAtividadeEconomica() {
        return atividadeEconomica;
    }

    public void setAtividadeEconomica(String atividadeEconomica) {
        this.atividadeEconomica = atividadeEconomica;
    }

    public ImportadorLiExternalDTO atividadeEconomica(String atividadeEconomica) {
        this.atividadeEconomica = atividadeEconomica;
        return this;
    }

    /**
     * Get naturezaJuridica
     *
     * @return naturezaJuridica
     **/
    @JsonProperty("naturezaJuridica")
    public String getNaturezaJuridica() {
        return naturezaJuridica;
    }

    public void setNaturezaJuridica(String naturezaJuridica) {
        this.naturezaJuridica = naturezaJuridica;
    }

    public ImportadorLiExternalDTO naturezaJuridica(String naturezaJuridica) {
        this.naturezaJuridica = naturezaJuridica;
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

    public ImportadorLiExternalDTO endereco(EnderecoLiExternalDTO endereco) {
        this.endereco = endereco;
        return this;
    }

    /**
     * Get telefone
     *
     * @return telefone
     **/
    @JsonProperty("telefone")
    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public ImportadorLiExternalDTO telefone(String telefone) {
        this.telefone = telefone;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ImportadorLiExternalDTO {\n" +
                "    tipoImportador: " + toIndentedString(tipoImportador) + "\n" +
                "    identificacao: " + toIndentedString(identificacao) + "\n" +
                "    nome: " + toIndentedString(nome) + "\n" +
                "    paisImportador: " + toIndentedString(paisImportador) + "\n" +
                "    atividadeEconomica: " + toIndentedString(atividadeEconomica) + "\n" +
                "    naturezaJuridica: " + toIndentedString(naturezaJuridica) + "\n" +
                "    endereco: " + toIndentedString(endereco) + "\n" +
                "    telefone: " + toIndentedString(telefone) + "\n" +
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
