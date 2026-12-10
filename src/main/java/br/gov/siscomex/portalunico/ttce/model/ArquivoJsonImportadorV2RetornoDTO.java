package br.gov.siscomex.portalunico.ttce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArquivoJsonImportadorV2RetornoDTO", propOrder =
        {"data", "capitulo", "fundamento", "nomeArquivo", "hash"
        })

@XmlRootElement(name = "ArquivoJsonImportadorV2RetornoDTO")
/**
 * DTO de retorno da consulta do hash relativo aos dados do capítulo ou fundamento legal.
 **/
@ApiModel(description = "DTO de retorno da consulta do hash relativo aos dados do capítulo ou fundamento legal.")
public class ArquivoJsonImportadorV2RetornoDTO {

    @XmlElement(name = "data")
    @ApiModelProperty(example = "2024-06-01", value = "Data dos dados retornados, no formato YYYY-MM-DD.")
    /**
     * Data dos dados retornados, no formato YYYY-MM-DD.
     **/
    private String data = null;

    @XmlElement(name = "capitulo")
    @ApiModelProperty(example = "01", value = "Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado. Retornado apenas quando consulta por Capítulo de NCM.")
    /**
     * Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado. Retornado apenas quando consulta por Capítulo de NCM.
     **/
    private String capitulo = null;

    @XmlElement(name = "fundamento")
    @ApiModelProperty(example = "0003", value = "Código identificador do Fundamento Legal de nomenclatura alternativa, com 4 dígitos. Quando este atributo estiver preenchido, o atributo capitulo não será retornado. Retornado apenas quando consulta por Fundamento Legal.")
    /**
     * Código identificador do Fundamento Legal de nomenclatura alternativa, com 4 dígitos. Quando este atributo estiver preenchido, o atributo capitulo não será retornado. Retornado apenas quando consulta por Fundamento Legal.
     **/
    private String fundamento = null;

    @XmlElement(name = "nomeArquivo")
    @ApiModelProperty(example = "V_01_2026-01-01.json", value = "Nome do arquivo gerado.")
    /**
     * Nome do arquivo gerado.
     **/
    private String nomeArquivo = null;

    @XmlElement(name = "hash")
    @ApiModelProperty(example = "C62279B41EF28365F68C799EF91AE4C006BC4F58E75A239E6E7A5E974EE888B5", value = "Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.<br/>Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.")
    /**
     * Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.<br/>Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.
     **/
    private String hash = null;

    /**
     * Data dos dados retornados, no formato YYYY-MM-DD.
     *
     * @return data
     **/
    @JsonProperty("data")
    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public ArquivoJsonImportadorV2RetornoDTO data(String data) {
        this.data = data;
        return this;
    }

    /**
     * Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado. Retornado apenas quando consulta por Capítulo de NCM.
     *
     * @return capitulo
     **/
    @JsonProperty("capitulo")
    public String getCapitulo() {
        return capitulo;
    }

    public void setCapitulo(String capitulo) {
        this.capitulo = capitulo;
    }

    public ArquivoJsonImportadorV2RetornoDTO capitulo(String capitulo) {
        this.capitulo = capitulo;
        return this;
    }

    /**
     * Código identificador do Fundamento Legal de nomenclatura alternativa, com 4 dígitos. Quando este atributo estiver preenchido, o atributo capitulo não será retornado. Retornado apenas quando consulta por Fundamento Legal.
     *
     * @return fundamento
     **/
    @JsonProperty("fundamento")
    public String getFundamento() {
        return fundamento;
    }

    public void setFundamento(String fundamento) {
        this.fundamento = fundamento;
    }

    public ArquivoJsonImportadorV2RetornoDTO fundamento(String fundamento) {
        this.fundamento = fundamento;
        return this;
    }

    /**
     * Nome do arquivo gerado.
     *
     * @return nomeArquivo
     **/
    @JsonProperty("nomeArquivo")
    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public ArquivoJsonImportadorV2RetornoDTO nomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
        return this;
    }

    /**
     * Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.&lt;br/&gt;Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.
     *
     * @return hash
     **/
    @JsonProperty("hash")
    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public ArquivoJsonImportadorV2RetornoDTO hash(String hash) {
        this.hash = hash;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ArquivoJsonImportadorV2RetornoDTO {\n" +
                "    data: " + toIndentedString(data) + "\n" +
                "    capitulo: " + toIndentedString(capitulo) + "\n" +
                "    fundamento: " + toIndentedString(fundamento) + "\n" +
                "    nomeArquivo: " + toIndentedString(nomeArquivo) + "\n" +
                "    hash: " + toIndentedString(hash) + "\n" +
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
