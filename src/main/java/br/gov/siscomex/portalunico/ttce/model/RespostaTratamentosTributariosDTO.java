package br.gov.siscomex.portalunico.ttce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespostaTratamentosTributariosDTO", propOrder =
        {"dataFatoGerador", "capitulo", "hash", "codigoFundamentoLegal", "intervalosNcm"
        })

@XmlRootElement(name = "RespostaTratamentosTributariosDTO")
/**
 * DTO de resposta do serviço que obtem os dados de Tratamentos Tributários de Importação.
 **/
@ApiModel(description = "DTO de resposta do serviço que obtem os dados de Tratamentos Tributários de Importação.")
public class RespostaTratamentosTributariosDTO {

    @XmlElement(name = "dataFatoGerador", required = true)
    @ApiModelProperty(example = "2020-12-20", required = true, value = "Data do fato gerador, no formato YYYY-MM-DD.")
    /**
     * Data do fato gerador, no formato YYYY-MM-DD.
     **/
    private String dataFatoGerador = null;

    @XmlElement(name = "capitulo")
    @ApiModelProperty(example = "01", value = "Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado.")
    /**
     * Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado.
     **/
    private String capitulo = null;

    @XmlElement(name = "hash")
    @ApiModelProperty(example = "C62279B41EF28365F68C799EF91AE4C006BC4F58E75A239E6E7A5E974EE888B5", value = "Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.<br/>Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.")
    /**
     * Código Hash gerado a partir do conteúdo das informações de tratamentos tributários que constam no arquivo Json.<br/>Em caso de erro na geração do arquivo, o conteúdo desse campo ficará vazio.
     **/
    private String hash = null;

    @XmlElement(name = "codigoFundamentoLegal")
    @ApiModelProperty(example = "0003", value = "Código identificador do Fundamento Legal de nomenclatura alternativa, com 4 dígitos. Quando este atributo estiver preenchido, o atributo capitulo não será retornado.")
    /**
     * Código identificador do Fundamento Legal de nomenclatura alternativa, com 4 dígitos. Quando este atributo estiver preenchido, o atributo capitulo não será retornado.
     **/
    private String codigoFundamentoLegal = null;

    @XmlElement(name = "intervalosNcm", required = true)
    @ApiModelProperty(required = true, value = "Lista de intervalos de NCMs/Origens/Destinos/Tratamentos Tributários e seus atributos.")
    @Valid
    /**
     * Lista de intervalos de NCMs/Origens/Destinos/Tratamentos Tributários e seus atributos.
     **/
    private List<IntervaloNcmDTO> intervalosNcm = new ArrayList<>();

    /**
     * Data do fato gerador, no formato YYYY-MM-DD.
     *
     * @return dataFatoGerador
     **/
    @JsonProperty("dataFatoGerador")
    @NotNull
    public String getDataFatoGerador() {
        return dataFatoGerador;
    }

    public void setDataFatoGerador(String dataFatoGerador) {
        this.dataFatoGerador = dataFatoGerador;
    }

    public RespostaTratamentosTributariosDTO dataFatoGerador(String dataFatoGerador) {
        this.dataFatoGerador = dataFatoGerador;
        return this;
    }

    /**
     * Código do capítulo da NCM. Quando este atributo estiver preenchido, o atributo codigoFundamentoLegal não será retornado.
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

    public RespostaTratamentosTributariosDTO capitulo(String capitulo) {
        this.capitulo = capitulo;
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

    public RespostaTratamentosTributariosDTO hash(String hash) {
        this.hash = hash;
        return this;
    }

    /**
     * Código identificador do Fundamento Legal de nomenclatura alternativa, com 4 dígitos. Quando este atributo estiver preenchido, o atributo capitulo não será retornado.
     *
     * @return codigoFundamentoLegal
     **/
    @JsonProperty("codigoFundamentoLegal")
    public String getCodigoFundamentoLegal() {
        return codigoFundamentoLegal;
    }

    public void setCodigoFundamentoLegal(String codigoFundamentoLegal) {
        this.codigoFundamentoLegal = codigoFundamentoLegal;
    }

    public RespostaTratamentosTributariosDTO codigoFundamentoLegal(String codigoFundamentoLegal) {
        this.codigoFundamentoLegal = codigoFundamentoLegal;
        return this;
    }

    /**
     * Lista de intervalos de NCMs/Origens/Destinos/Tratamentos Tributários e seus atributos.
     *
     * @return intervalosNcm
     **/
    @JsonProperty("intervalosNcm")
    @NotNull
    public List<IntervaloNcmDTO> getIntervalosNcm() {
        return intervalosNcm;
    }

    public void setIntervalosNcm(List<IntervaloNcmDTO> intervalosNcm) {
        this.intervalosNcm = intervalosNcm;
    }

    public RespostaTratamentosTributariosDTO intervalosNcm(List<IntervaloNcmDTO> intervalosNcm) {
        this.intervalosNcm = intervalosNcm;
        return this;
    }

    public RespostaTratamentosTributariosDTO addIntervalosNcmItem(IntervaloNcmDTO intervalosNcmItem) {
        this.intervalosNcm.add(intervalosNcmItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class RespostaTratamentosTributariosDTO {\n" +
                "    dataFatoGerador: " + toIndentedString(dataFatoGerador) + "\n" +
                "    capitulo: " + toIndentedString(capitulo) + "\n" +
                "    hash: " + toIndentedString(hash) + "\n" +
                "    codigoFundamentoLegal: " + toIndentedString(codigoFundamentoLegal) + "\n" +
                "    intervalosNcm: " + toIndentedString(intervalosNcm) + "\n" +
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
