package br.gov.siscomex.portalunico.dimp.model;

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
@XmlType(name = "TratamentoAdministrativoCover", propOrder =
        {"identificacao", "itensTratamentoAdministrativo", "resultadoProcessamentoTA"
        })

@XmlRootElement(name = "TratamentoAdministrativoCover")
public class TratamentoAdministrativoCover {

    @XmlElement(name = "identificacao")
    @ApiModelProperty(value = "")
    @Valid
    private IdentificadorDuimpCover identificacao = null;

    @XmlElement(name = "itensTratamentoAdministrativo")
    @ApiModelProperty(value = "")
    @Valid
    private List<ItemTratamentoAdministrativoCover> itensTratamentoAdministrativo = null;

    @XmlElement(name = "resultadoProcessamentoTA")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoProcessamentoTACover resultadoProcessamentoTA = null;

    /**
     * Get identificacao
     *
     * @return identificacao
     **/
    @JsonProperty("identificacao")
    public IdentificadorDuimpCover getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(IdentificadorDuimpCover identificacao) {
        this.identificacao = identificacao;
    }

    public TratamentoAdministrativoCover identificacao(IdentificadorDuimpCover identificacao) {
        this.identificacao = identificacao;
        return this;
    }

    /**
     * Get itensTratamentoAdministrativo
     *
     * @return itensTratamentoAdministrativo
     **/
    @JsonProperty("itensTratamentoAdministrativo")
    public List<ItemTratamentoAdministrativoCover> getItensTratamentoAdministrativo() {
        return itensTratamentoAdministrativo;
    }

    public void setItensTratamentoAdministrativo(List<ItemTratamentoAdministrativoCover> itensTratamentoAdministrativo) {
        this.itensTratamentoAdministrativo = itensTratamentoAdministrativo;
    }

    public TratamentoAdministrativoCover itensTratamentoAdministrativo(List<ItemTratamentoAdministrativoCover> itensTratamentoAdministrativo) {
        this.itensTratamentoAdministrativo = itensTratamentoAdministrativo;
        return this;
    }

    public TratamentoAdministrativoCover addItensTratamentoAdministrativoItem(ItemTratamentoAdministrativoCover itensTratamentoAdministrativoItem) {
        this.itensTratamentoAdministrativo.add(itensTratamentoAdministrativoItem);
        return this;
    }

    /**
     * Get resultadoProcessamentoTA
     *
     * @return resultadoProcessamentoTA
     **/
    @JsonProperty("resultadoProcessamentoTA")
    public ResultadoProcessamentoTACover getResultadoProcessamentoTA() {
        return resultadoProcessamentoTA;
    }

    public void setResultadoProcessamentoTA(ResultadoProcessamentoTACover resultadoProcessamentoTA) {
        this.resultadoProcessamentoTA = resultadoProcessamentoTA;
    }

    public TratamentoAdministrativoCover resultadoProcessamentoTA(ResultadoProcessamentoTACover resultadoProcessamentoTA) {
        this.resultadoProcessamentoTA = resultadoProcessamentoTA;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class TratamentoAdministrativoCover {\n" +
                "    identificacao: " + toIndentedString(identificacao) + "\n" +
                "    itensTratamentoAdministrativo: " + toIndentedString(itensTratamentoAdministrativo) + "\n" +
                "    resultadoProcessamentoTA: " + toIndentedString(resultadoProcessamentoTA) + "\n" +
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
