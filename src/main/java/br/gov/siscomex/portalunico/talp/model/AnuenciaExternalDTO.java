package br.gov.siscomex.portalunico.talp.model;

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
@XmlType(name = "AnuenciaExternalDTO", propOrder =
        {"prorrogacoes", "orgaoAnuente", "tratamentoAdministrativo", "dataRestricaoEmbarque", "dataValidadeEmbarque", "dataValidadeDespacho", "anuenciaAutomatizada", "historicoAnuencia"
        })

@XmlRootElement(name = "AnuenciaExternalDTO")
public class AnuenciaExternalDTO {

    @XmlElement(name = "prorrogacoes")
    @ApiModelProperty(value = "")
    @Valid
    private List<ProrrogacaoLiExternalDTO> prorrogacoes = null;

    @XmlElement(name = "orgaoAnuente")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO orgaoAnuente = null;

    @XmlElement(name = "tratamentoAdministrativo")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO tratamentoAdministrativo = null;

    @XmlElement(name = "dataRestricaoEmbarque")
    @ApiModelProperty(value = "")
    private String dataRestricaoEmbarque = null;

    @XmlElement(name = "dataValidadeEmbarque")
    @ApiModelProperty(value = "")
    private String dataValidadeEmbarque = null;

    @XmlElement(name = "dataValidadeDespacho")
    @ApiModelProperty(value = "")
    private String dataValidadeDespacho = null;

    @XmlElement(name = "anuenciaAutomatizada")
    @ApiModelProperty(value = "")
    @Valid
    private AnuenciaAutomatizadaExternalDTO anuenciaAutomatizada = null;

    @XmlElement(name = "historicoAnuencia")
    @ApiModelProperty(value = "")
    @Valid
    private List<HistoricoAnuenciaExternalDTO> historicoAnuencia = null;

    /**
     * Get prorrogacoes
     *
     * @return prorrogacoes
     **/
    @JsonProperty("prorrogacoes")
    public List<ProrrogacaoLiExternalDTO> getProrrogacoes() {
        return prorrogacoes;
    }

    public void setProrrogacoes(List<ProrrogacaoLiExternalDTO> prorrogacoes) {
        this.prorrogacoes = prorrogacoes;
    }

    public AnuenciaExternalDTO prorrogacoes(List<ProrrogacaoLiExternalDTO> prorrogacoes) {
        this.prorrogacoes = prorrogacoes;
        return this;
    }

    public AnuenciaExternalDTO addProrrogacoesItem(ProrrogacaoLiExternalDTO prorrogacoesItem) {
        this.prorrogacoes.add(prorrogacoesItem);
        return this;
    }

    /**
     * Get orgaoAnuente
     *
     * @return orgaoAnuente
     **/
    @JsonProperty("orgaoAnuente")
    public CodigoDescricaoExternalDTO getOrgaoAnuente() {
        return orgaoAnuente;
    }

    public void setOrgaoAnuente(CodigoDescricaoExternalDTO orgaoAnuente) {
        this.orgaoAnuente = orgaoAnuente;
    }

    public AnuenciaExternalDTO orgaoAnuente(CodigoDescricaoExternalDTO orgaoAnuente) {
        this.orgaoAnuente = orgaoAnuente;
        return this;
    }

    /**
     * Get tratamentoAdministrativo
     *
     * @return tratamentoAdministrativo
     **/
    @JsonProperty("tratamentoAdministrativo")
    public CodigoDescricaoExternalDTO getTratamentoAdministrativo() {
        return tratamentoAdministrativo;
    }

    public void setTratamentoAdministrativo(CodigoDescricaoExternalDTO tratamentoAdministrativo) {
        this.tratamentoAdministrativo = tratamentoAdministrativo;
    }

    public AnuenciaExternalDTO tratamentoAdministrativo(CodigoDescricaoExternalDTO tratamentoAdministrativo) {
        this.tratamentoAdministrativo = tratamentoAdministrativo;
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

    public AnuenciaExternalDTO dataRestricaoEmbarque(String dataRestricaoEmbarque) {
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

    public AnuenciaExternalDTO dataValidadeEmbarque(String dataValidadeEmbarque) {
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

    public AnuenciaExternalDTO dataValidadeDespacho(String dataValidadeDespacho) {
        this.dataValidadeDespacho = dataValidadeDespacho;
        return this;
    }

    /**
     * Get anuenciaAutomatizada
     *
     * @return anuenciaAutomatizada
     **/
    @JsonProperty("anuenciaAutomatizada")
    public AnuenciaAutomatizadaExternalDTO getAnuenciaAutomatizada() {
        return anuenciaAutomatizada;
    }

    public void setAnuenciaAutomatizada(AnuenciaAutomatizadaExternalDTO anuenciaAutomatizada) {
        this.anuenciaAutomatizada = anuenciaAutomatizada;
    }

    public AnuenciaExternalDTO anuenciaAutomatizada(AnuenciaAutomatizadaExternalDTO anuenciaAutomatizada) {
        this.anuenciaAutomatizada = anuenciaAutomatizada;
        return this;
    }

    /**
     * Get historicoAnuencia
     *
     * @return historicoAnuencia
     **/
    @JsonProperty("historicoAnuencia")
    public List<HistoricoAnuenciaExternalDTO> getHistoricoAnuencia() {
        return historicoAnuencia;
    }

    public void setHistoricoAnuencia(List<HistoricoAnuenciaExternalDTO> historicoAnuencia) {
        this.historicoAnuencia = historicoAnuencia;
    }

    public AnuenciaExternalDTO historicoAnuencia(List<HistoricoAnuenciaExternalDTO> historicoAnuencia) {
        this.historicoAnuencia = historicoAnuencia;
        return this;
    }

    public AnuenciaExternalDTO addHistoricoAnuenciaItem(HistoricoAnuenciaExternalDTO historicoAnuenciaItem) {
        this.historicoAnuencia.add(historicoAnuenciaItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class AnuenciaExternalDTO {\n" +
                "    prorrogacoes: " + toIndentedString(prorrogacoes) + "\n" +
                "    orgaoAnuente: " + toIndentedString(orgaoAnuente) + "\n" +
                "    tratamentoAdministrativo: " + toIndentedString(tratamentoAdministrativo) + "\n" +
                "    dataRestricaoEmbarque: " + toIndentedString(dataRestricaoEmbarque) + "\n" +
                "    dataValidadeEmbarque: " + toIndentedString(dataValidadeEmbarque) + "\n" +
                "    dataValidadeDespacho: " + toIndentedString(dataValidadeDespacho) + "\n" +
                "    anuenciaAutomatizada: " + toIndentedString(anuenciaAutomatizada) + "\n" +
                "    historicoAnuencia: " + toIndentedString(historicoAnuencia) + "\n" +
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
