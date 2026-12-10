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
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CondicaoSimulacao", propOrder =
        {"descricaoCondicao", "valores"
        })

@XmlRootElement(name = "CondicaoSimulacao")
/**
 * Condição para aplicação de um efeito de um tratamento administrativo retornado pela simulação de TA
 **/
@ApiModel(description = "Condição para aplicação de um efeito de um tratamento administrativo retornado pela simulação de TA")
public class CondicaoSimulacao {

    @XmlElement(name = "descricaoCondicao", required = true)
    @ApiModelProperty(example = "Unidade declarada for:", required = true, value = "Descrição da condição. Vai depender dos valores descritos no próximo campo")
    /**
     * Descrição da condição. Vai depender dos valores descritos no próximo campo
     **/
    private String descricaoCondicao = null;

    @XmlElement(name = "valores", required = true)
    @ApiModelProperty(required = true, value = "Valores conferidos na condição")
    @Valid
    /**
     * Valores conferidos na condição
     **/
    private List<IdDescricao> valores = new ArrayList<>();

    /**
     * Descrição da condição. Vai depender dos valores descritos no próximo campo
     *
     * @return descricaoCondicao
     **/
    @JsonProperty("descricaoCondicao")
    @NotNull
    public String getDescricaoCondicao() {
        return descricaoCondicao;
    }

    public void setDescricaoCondicao(String descricaoCondicao) {
        this.descricaoCondicao = descricaoCondicao;
    }

    public CondicaoSimulacao descricaoCondicao(String descricaoCondicao) {
        this.descricaoCondicao = descricaoCondicao;
        return this;
    }

    /**
     * Valores conferidos na condição
     *
     * @return valores
     **/
    @JsonProperty("valores")
    @NotNull
    public List<IdDescricao> getValores() {
        return valores;
    }

    public void setValores(List<IdDescricao> valores) {
        this.valores = valores;
    }

    public CondicaoSimulacao valores(List<IdDescricao> valores) {
        this.valores = valores;
        return this;
    }

    public CondicaoSimulacao addValoresItem(IdDescricao valoresItem) {
        this.valores.add(valoresItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CondicaoSimulacao {\n" +
                "    descricaoCondicao: " + toIndentedString(descricaoCondicao) + "\n" +
                "    valores: " + toIndentedString(valores) + "\n" +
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
