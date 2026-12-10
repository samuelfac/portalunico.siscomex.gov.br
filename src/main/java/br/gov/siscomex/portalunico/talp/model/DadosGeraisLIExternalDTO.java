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
@XmlType(name = "DadosGeraisLIExternalDTO", propOrder =
        {"numeroLI", "situacao", "numeroLISubstituida", "numeroLISubstitutiva", "dadosCancelamento", "dataSituacao", "dataRegistro", "dataRestricaoEmbarque", "dataValidadeEmbarque", "dataValidadeDespacho"
        })

@XmlRootElement(name = "DadosGeraisLIExternalDTO")
public class DadosGeraisLIExternalDTO {

    @XmlElement(name = "numeroLI")
    @ApiModelProperty(value = "")
    private String numeroLI = null;

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO situacao = null;

    @XmlElement(name = "numeroLISubstituida")
    @ApiModelProperty(value = "")
    private String numeroLISubstituida = null;

    @XmlElement(name = "numeroLISubstitutiva")
    @ApiModelProperty(value = "")
    private String numeroLISubstitutiva = null;

    @XmlElement(name = "dadosCancelamento")
    @ApiModelProperty(value = "")
    @Valid
    private DadosCancelamentoExternalDTO dadosCancelamento = null;

    @XmlElement(name = "dataSituacao")
    @ApiModelProperty(value = "")
    private String dataSituacao = null;

    @XmlElement(name = "dataRegistro")
    @ApiModelProperty(value = "")
    private String dataRegistro = null;

    @XmlElement(name = "dataRestricaoEmbarque")
    @ApiModelProperty(value = "")
    private String dataRestricaoEmbarque = null;

    @XmlElement(name = "dataValidadeEmbarque")
    @ApiModelProperty(value = "")
    private String dataValidadeEmbarque = null;

    @XmlElement(name = "dataValidadeDespacho")
    @ApiModelProperty(value = "")
    private String dataValidadeDespacho = null;

    /**
     * Get numeroLI
     *
     * @return numeroLI
     **/
    @JsonProperty("numeroLI")
    public String getNumeroLI() {
        return numeroLI;
    }

    public void setNumeroLI(String numeroLI) {
        this.numeroLI = numeroLI;
    }

    public DadosGeraisLIExternalDTO numeroLI(String numeroLI) {
        this.numeroLI = numeroLI;
        return this;
    }

    /**
     * Get situacao
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public CodigoDescricaoExternalDTO getSituacao() {
        return situacao;
    }

    public void setSituacao(CodigoDescricaoExternalDTO situacao) {
        this.situacao = situacao;
    }

    public DadosGeraisLIExternalDTO situacao(CodigoDescricaoExternalDTO situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Get numeroLISubstituida
     *
     * @return numeroLISubstituida
     **/
    @JsonProperty("numeroLISubstituida")
    public String getNumeroLISubstituida() {
        return numeroLISubstituida;
    }

    public void setNumeroLISubstituida(String numeroLISubstituida) {
        this.numeroLISubstituida = numeroLISubstituida;
    }

    public DadosGeraisLIExternalDTO numeroLISubstituida(String numeroLISubstituida) {
        this.numeroLISubstituida = numeroLISubstituida;
        return this;
    }

    /**
     * Get numeroLISubstitutiva
     *
     * @return numeroLISubstitutiva
     **/
    @JsonProperty("numeroLISubstitutiva")
    public String getNumeroLISubstitutiva() {
        return numeroLISubstitutiva;
    }

    public void setNumeroLISubstitutiva(String numeroLISubstitutiva) {
        this.numeroLISubstitutiva = numeroLISubstitutiva;
    }

    public DadosGeraisLIExternalDTO numeroLISubstitutiva(String numeroLISubstitutiva) {
        this.numeroLISubstitutiva = numeroLISubstitutiva;
        return this;
    }

    /**
     * Get dadosCancelamento
     *
     * @return dadosCancelamento
     **/
    @JsonProperty("dadosCancelamento")
    public DadosCancelamentoExternalDTO getDadosCancelamento() {
        return dadosCancelamento;
    }

    public void setDadosCancelamento(DadosCancelamentoExternalDTO dadosCancelamento) {
        this.dadosCancelamento = dadosCancelamento;
    }

    public DadosGeraisLIExternalDTO dadosCancelamento(DadosCancelamentoExternalDTO dadosCancelamento) {
        this.dadosCancelamento = dadosCancelamento;
        return this;
    }

    /**
     * Get dataSituacao
     *
     * @return dataSituacao
     **/
    @JsonProperty("dataSituacao")
    public String getDataSituacao() {
        return dataSituacao;
    }

    public void setDataSituacao(String dataSituacao) {
        this.dataSituacao = dataSituacao;
    }

    public DadosGeraisLIExternalDTO dataSituacao(String dataSituacao) {
        this.dataSituacao = dataSituacao;
        return this;
    }

    /**
     * Get dataRegistro
     *
     * @return dataRegistro
     **/
    @JsonProperty("dataRegistro")
    public String getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(String dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public DadosGeraisLIExternalDTO dataRegistro(String dataRegistro) {
        this.dataRegistro = dataRegistro;
        return this;
    }

    /**
     * Get dataRestricaoEmbarque
     *
     * @return dataRestricaoEmbarque
     **/
    @JsonProperty("dataRestricaoEmbarque")
    public String getDataRestricaoEmbarque() {
        return dataRestricaoEmbarque;
    }

    public void setDataRestricaoEmbarque(String dataRestricaoEmbarque) {
        this.dataRestricaoEmbarque = dataRestricaoEmbarque;
    }

    public DadosGeraisLIExternalDTO dataRestricaoEmbarque(String dataRestricaoEmbarque) {
        this.dataRestricaoEmbarque = dataRestricaoEmbarque;
        return this;
    }

    /**
     * Get dataValidadeEmbarque
     *
     * @return dataValidadeEmbarque
     **/
    @JsonProperty("dataValidadeEmbarque")
    public String getDataValidadeEmbarque() {
        return dataValidadeEmbarque;
    }

    public void setDataValidadeEmbarque(String dataValidadeEmbarque) {
        this.dataValidadeEmbarque = dataValidadeEmbarque;
    }

    public DadosGeraisLIExternalDTO dataValidadeEmbarque(String dataValidadeEmbarque) {
        this.dataValidadeEmbarque = dataValidadeEmbarque;
        return this;
    }

    /**
     * Get dataValidadeDespacho
     *
     * @return dataValidadeDespacho
     **/
    @JsonProperty("dataValidadeDespacho")
    public String getDataValidadeDespacho() {
        return dataValidadeDespacho;
    }

    public void setDataValidadeDespacho(String dataValidadeDespacho) {
        this.dataValidadeDespacho = dataValidadeDespacho;
    }

    public DadosGeraisLIExternalDTO dataValidadeDespacho(String dataValidadeDespacho) {
        this.dataValidadeDespacho = dataValidadeDespacho;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosGeraisLIExternalDTO {\n" +
                "    numeroLI: " + toIndentedString(numeroLI) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    numeroLISubstituida: " + toIndentedString(numeroLISubstituida) + "\n" +
                "    numeroLISubstitutiva: " + toIndentedString(numeroLISubstitutiva) + "\n" +
                "    dadosCancelamento: " + toIndentedString(dadosCancelamento) + "\n" +
                "    dataSituacao: " + toIndentedString(dataSituacao) + "\n" +
                "    dataRegistro: " + toIndentedString(dataRegistro) + "\n" +
                "    dataRestricaoEmbarque: " + toIndentedString(dataRestricaoEmbarque) + "\n" +
                "    dataValidadeEmbarque: " + toIndentedString(dataValidadeEmbarque) + "\n" +
                "    dataValidadeDespacho: " + toIndentedString(dataValidadeDespacho) + "\n" +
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
