package br.gov.siscomex.portalunico.talp.model;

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
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SimularTaEfeito", propOrder =
        {"descricao", "condicoes"
        })

@XmlRootElement(name = "SimularTaEfeito")
/**
 * Efeito da aplicação de um tratamento administrativo retornado pela simulação de TA
 **/
@ApiModel(description = "Efeito da aplicação de um tratamento administrativo retornado pela simulação de TA")
public class SimularTaEfeito {

    @XmlElement(name = "descricao", required = true)
    @ApiModelProperty(example = "Requer LPCO se:", required = true, value = "Descrição do efeito aplicado. Pode depender das condições descritas no próximo campo")
    /**
     * Descrição do efeito aplicado. Pode depender das condições descritas no próximo campo
     **/
    private String descricao = null;

    @XmlElement(name = "condicoes")
    @ApiModelProperty(value = "Lista de condições para que o efeito seja aplicado. Se não existir, indica que este efeito será aplicado sempre para uma operação com os filtros informados")
    @Valid
    /**
     * Lista de condições para que o efeito seja aplicado. Se não existir, indica que este efeito será aplicado sempre para uma operação com os filtros informados
     **/
    private List<CondicaoSimulacao> condicoes = null;

    /**
     * Descrição do efeito aplicado. Pode depender das condições descritas no próximo campo
     *
     * @return descricao
     **/
    @JsonProperty("descricao")
    @NotNull
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public SimularTaEfeito descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * Lista de condições para que o efeito seja aplicado. Se não existir, indica que este efeito será aplicado sempre para uma operação com os filtros informados
     *
     * @return condicoes
     **/
    @JsonProperty("condicoes")
    public List<CondicaoSimulacao> getCondicoes() {
        return condicoes;
    }

    public void setCondicoes(List<CondicaoSimulacao> condicoes) {
        this.condicoes = condicoes;
    }

    public SimularTaEfeito condicoes(List<CondicaoSimulacao> condicoes) {
        this.condicoes = condicoes;
        return this;
    }

    public SimularTaEfeito addCondicoesItem(CondicaoSimulacao condicoesItem) {
        this.condicoes.add(condicoesItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SimularTaEfeito {\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    condicoes: " + toIndentedString(condicoes) + "\n" +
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
