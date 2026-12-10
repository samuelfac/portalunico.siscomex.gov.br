package br.gov.siscomex.portalunico.ttce.model;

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
@XmlType(name = "HashCapituloDTO", propOrder =
        {"capitulo", "hash", "status"
        })

@XmlRootElement(name = "HashCapituloDTO")
/**
 * Lista de hashes relativos aos arquivos dos Capítulos das Nomenclaturas Vigentes (NCM).
 **/
@ApiModel(description = "Lista de hashes relativos aos arquivos dos Capítulos das Nomenclaturas Vigentes (NCM).")
public class HashCapituloDTO {

    @XmlElement(name = "capitulo", required = true)
    @ApiModelProperty(required = true, value = "Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado.")
    /**
     * Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado.
     **/
    private String capitulo = null;

    @XmlElement(name = "hash", required = true)
    @ApiModelProperty(required = true, value = "Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.<br/>Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.")
    /**
     * Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.<br/>Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.
     **/
    private String hash = null;

    @XmlElement(name = "status", required = true)
    @ApiModelProperty(required = true, value = "Status que identifica o estado do processo de geração do arquivo Json. Os valores possíveis são:<br/>C-Concluído - O arquivo está pronto para ser baixado.<br/>G-Gerando - O processo de geração do arquivo está em andamento.<br/>E-Erro - Ocorreu algum erro no processo de geração do arquivo.")
    /**
     * Status que identifica o estado do processo de geração do arquivo Json. Os valores possíveis são:<br/>C-Concluído - O arquivo está pronto para ser baixado.<br/>G-Gerando - O processo de geração do arquivo está em andamento.<br/>E-Erro - Ocorreu algum erro no processo de geração do arquivo.
     **/
    private String status = null;

    /**
     * Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado.
     *
     * @return capitulo
     **/
    @JsonProperty("capitulo")
    @NotNull
    public String getCapitulo() {
        return capitulo;
    }

    public void setCapitulo(String capitulo) {
        this.capitulo = capitulo;
    }

    public HashCapituloDTO capitulo(String capitulo) {
        this.capitulo = capitulo;
        return this;
    }

    /**
     * Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.&lt;br/&gt;Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.
     *
     * @return hash
     **/
    @JsonProperty("hash")
    @NotNull
    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public HashCapituloDTO hash(String hash) {
        this.hash = hash;
        return this;
    }

    /**
     * Status que identifica o estado do processo de geração do arquivo Json. Os valores possíveis são:&lt;br/&gt;C-Concluído - O arquivo está pronto para ser baixado.&lt;br/&gt;G-Gerando - O processo de geração do arquivo está em andamento.&lt;br/&gt;E-Erro - Ocorreu algum erro no processo de geração do arquivo.
     *
     * @return status
     **/
    @JsonProperty("status")
    @NotNull
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public HashCapituloDTO status(String status) {
        this.status = status;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class HashCapituloDTO {\n" +
                "    capitulo: " + toIndentedString(capitulo) + "\n" +
                "    hash: " + toIndentedString(hash) + "\n" +
                "    status: " + toIndentedString(status) + "\n" +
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
