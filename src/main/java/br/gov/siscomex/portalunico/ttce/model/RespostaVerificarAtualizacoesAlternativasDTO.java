package br.gov.siscomex.portalunico.ttce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespostaVerificarAtualizacoesAlternativasDTO", propOrder =
        {"data", "hashes"
        })

@XmlRootElement(name = "RespostaVerificarAtualizacoesAlternativasDTO")
public class RespostaVerificarAtualizacoesAlternativasDTO {

    @XmlElement(name = "data")
    @ApiModelProperty(example = "2024-06-01", value = "Data dos dados retornados, no formato YYYY-MM-DD.")
    /**
     * Data dos dados retornados, no formato YYYY-MM-DD.
     **/
    private String data = null;

    @XmlElement(name = "hashes")
    @ApiModelProperty(value = "")
    @Valid
    private List<HashAlternativaDTO> hashes = null;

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

    public RespostaVerificarAtualizacoesAlternativasDTO data(String data) {
        this.data = data;
        return this;
    }

    /**
     * Get hashes
     *
     * @return hashes
     **/
    @JsonProperty("hashes")
    public List<HashAlternativaDTO> getHashes() {
        return hashes;
    }

    public void setHashes(List<HashAlternativaDTO> hashes) {
        this.hashes = hashes;
    }

    public RespostaVerificarAtualizacoesAlternativasDTO hashes(List<HashAlternativaDTO> hashes) {
        this.hashes = hashes;
        return this;
    }

    public RespostaVerificarAtualizacoesAlternativasDTO addHashesItem(HashAlternativaDTO hashesItem) {
        this.hashes.add(hashesItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RespostaVerificarAtualizacoesAlternativasDTO {\n" +
                "    data: " + toIndentedString(data) + "\n" +
                "    hashes: " + toIndentedString(hashes) + "\n" +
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
