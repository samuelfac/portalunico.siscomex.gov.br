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
@XmlType(name = "DuimpConsultaCoverApiDepositario", propOrder =
        {"identificacao", "situacao", "carga", "quantidadeItens", "itens"
        })

@XmlRootElement(name = "DuimpConsultaCoverApiDepositario")
public class DuimpConsultaCoverApiDepositario {

    @XmlElement(name = "identificacao")
    @ApiModelProperty(value = "")
    @Valid
    private IdentificacaoDuimpConsultaDepositarioCover identificacao = null;

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "")
    @Valid
    private SituacaoDuimpConsultaDepositarioCover situacao = null;

    @XmlElement(name = "carga")
    @ApiModelProperty(value = "")
    @Valid
    private CargaDuimpConsultaDepositarioCover carga = null;

    @XmlElement(name = "quantidadeItens")
    @ApiModelProperty(value = "")
    private Integer quantidadeItens = null;

    @XmlElement(name = "itens")
    @ApiModelProperty(value = "")
    @Valid
    private List<ItemConsultaDuimpCover> itens = null;

    /**
     * Get identificacao
     *
     * @return identificacao
     **/
    @JsonProperty("identificacao")
    public IdentificacaoDuimpConsultaDepositarioCover getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(IdentificacaoDuimpConsultaDepositarioCover identificacao) {
        this.identificacao = identificacao;
    }

    public DuimpConsultaCoverApiDepositario identificacao(IdentificacaoDuimpConsultaDepositarioCover identificacao) {
        this.identificacao = identificacao;
        return this;
    }

    /**
     * Get situacao
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public SituacaoDuimpConsultaDepositarioCover getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoDuimpConsultaDepositarioCover situacao) {
        this.situacao = situacao;
    }

    public DuimpConsultaCoverApiDepositario situacao(SituacaoDuimpConsultaDepositarioCover situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Get carga
     *
     * @return carga
     **/
    @JsonProperty("carga")
    public CargaDuimpConsultaDepositarioCover getCarga() {
        return carga;
    }

    public void setCarga(CargaDuimpConsultaDepositarioCover carga) {
        this.carga = carga;
    }

    public DuimpConsultaCoverApiDepositario carga(CargaDuimpConsultaDepositarioCover carga) {
        this.carga = carga;
        return this;
    }

    /**
     * Get quantidadeItens
     *
     * @return quantidadeItens
     **/
    @JsonProperty("quantidadeItens")
    public Integer getQuantidadeItens() {
        return quantidadeItens;
    }

    public void setQuantidadeItens(Integer quantidadeItens) {
        this.quantidadeItens = quantidadeItens;
    }

    public DuimpConsultaCoverApiDepositario quantidadeItens(Integer quantidadeItens) {
        this.quantidadeItens = quantidadeItens;
        return this;
    }

    /**
     * Get itens
     *
     * @return itens
     **/
    @JsonProperty("itens")
    public List<ItemConsultaDuimpCover> getItens() {
        return itens;
    }

    public void setItens(List<ItemConsultaDuimpCover> itens) {
        this.itens = itens;
    }

    public DuimpConsultaCoverApiDepositario itens(List<ItemConsultaDuimpCover> itens) {
        this.itens = itens;
        return this;
    }

    public DuimpConsultaCoverApiDepositario addItensItem(ItemConsultaDuimpCover itensItem) {
        this.itens.add(itensItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DuimpConsultaCoverApiDepositario {\n" +
                "    identificacao: " + toIndentedString(identificacao) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    carga: " + toIndentedString(carga) + "\n" +
                "    quantidadeItens: " + toIndentedString(quantidadeItens) + "\n" +
                "    itens: " + toIndentedString(itens) + "\n" +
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
