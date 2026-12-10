package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DeclaracaoConsultaDepositarioCover", propOrder =
        {"numeroDeclaracao", "itemDeclaracao"
        })

@XmlRootElement(name = "DeclaracaoConsultaDepositarioCover")
/**
 * Declaração vinculada ao item de uma Duimp para o perfil Depositário.
 **/
@ApiModel(description = "Declaração vinculada ao item de uma Duimp para o perfil Depositário.")
public class DeclaracaoConsultaDepositarioCover {

    @XmlElement(name = "numeroDeclaracao")
    @ApiModelProperty(example = "23BR00001010550", value = "Número da declaração vinculada.")
    /**
     * Número da declaração vinculada.
     **/
    private String numeroDeclaracao = null;

    @XmlElement(name = "itemDeclaracao")
    @ApiModelProperty(example = "1", value = "Item da declaração vinculada.")
    /**
     * Item da declaração vinculada.
     **/
    private Integer itemDeclaracao = null;

    /**
     * Número da declaração vinculada.
     *
     * @return numeroDeclaracao
     **/
    @JsonProperty("numeroDeclaracao")
    public String getNumeroDeclaracao() {
        return numeroDeclaracao;
    }

    public void setNumeroDeclaracao(String numeroDeclaracao) {
        this.numeroDeclaracao = numeroDeclaracao;
    }

    public DeclaracaoConsultaDepositarioCover numeroDeclaracao(String numeroDeclaracao) {
        this.numeroDeclaracao = numeroDeclaracao;
        return this;
    }

    /**
     * Item da declaração vinculada.
     *
     * @return itemDeclaracao
     **/
    @JsonProperty("itemDeclaracao")
    public Integer getItemDeclaracao() {
        return itemDeclaracao;
    }

    public void setItemDeclaracao(Integer itemDeclaracao) {
        this.itemDeclaracao = itemDeclaracao;
    }

    public DeclaracaoConsultaDepositarioCover itemDeclaracao(Integer itemDeclaracao) {
        this.itemDeclaracao = itemDeclaracao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DeclaracaoConsultaDepositarioCover {\n" +
                "    numeroDeclaracao: " + toIndentedString(numeroDeclaracao) + "\n" +
                "    itemDeclaracao: " + toIndentedString(itemDeclaracao) + "\n" +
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
