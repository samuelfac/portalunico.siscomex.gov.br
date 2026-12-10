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
@XmlType(name = "CargaDuimpSeguroConsultaDepositarioCover", propOrder =
        {"codigoMoedaNegociada", "valorMoedaNegociada", "valorReal"
        })

@XmlRootElement(name = "CargaDuimpSeguroConsultaDepositarioCover")
/**
 * Dados do seguro.
 **/
@ApiModel(description = "Dados do seguro.")
public class CargaDuimpSeguroConsultaDepositarioCover {

    @XmlElement(name = "codigoMoedaNegociada")
    @ApiModelProperty(example = "USD", value = "Código da moeda negociada do seguro (ISO-4217).<br>Tamanho: 3<br>Formato: 'AAA' Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo")
    /**
     * Código da moeda negociada do seguro (ISO-4217).<br>Tamanho: 3<br>Formato: 'AAA' Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     **/
    private String codigoMoedaNegociada = null;

    @XmlElement(name = "valorMoedaNegociada")
    @ApiModelProperty(example = "30.22", value = "Valor do seguro na moeda negociada.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto. Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo")
    /**
     * Valor do seguro na moeda negociada.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto. Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     **/
    private Double valorMoedaNegociada = null;

    @XmlElement(name = "valorReal")
    @ApiModelProperty(example = "30.22", value = "Valor do seguro em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto. Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo")
    /**
     * Valor do seguro em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto. Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     **/
    private Double valorReal = null;

    /**
     * Código da moeda negociada do seguro (ISO-4217).&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;AAA&#39; Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     *
     * @return codigoMoedaNegociada
     **/
    @JsonProperty("codigoMoedaNegociada")
    public String getCodigoMoedaNegociada() {
        return codigoMoedaNegociada;
    }

    public void setCodigoMoedaNegociada(String codigoMoedaNegociada) {
        this.codigoMoedaNegociada = codigoMoedaNegociada;
    }

    public CargaDuimpSeguroConsultaDepositarioCover codigoMoedaNegociada(String codigoMoedaNegociada) {
        this.codigoMoedaNegociada = codigoMoedaNegociada;
        return this;
    }

    /**
     * Valor do seguro na moeda negociada.&lt;br&gt;Tamanho: 13,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto. Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     *
     * @return valorMoedaNegociada
     **/
    @JsonProperty("valorMoedaNegociada")
    public Double getValorMoedaNegociada() {
        return valorMoedaNegociada;
    }

    public void setValorMoedaNegociada(Double valorMoedaNegociada) {
        this.valorMoedaNegociada = valorMoedaNegociada;
    }

    public CargaDuimpSeguroConsultaDepositarioCover valorMoedaNegociada(Double valorMoedaNegociada) {
        this.valorMoedaNegociada = valorMoedaNegociada;
        return this;
    }

    /**
     * Valor do seguro em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto. Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     *
     * @return valorReal
     **/
    @JsonProperty("valorReal")
    public Double getValorReal() {
        return valorReal;
    }

    public void setValorReal(Double valorReal) {
        this.valorReal = valorReal;
    }

    public CargaDuimpSeguroConsultaDepositarioCover valorReal(Double valorReal) {
        this.valorReal = valorReal;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CargaDuimpSeguroConsultaDepositarioCover {\n" +
                "    codigoMoedaNegociada: " + toIndentedString(codigoMoedaNegociada) + "\n" +
                "    valorMoedaNegociada: " + toIndentedString(valorMoedaNegociada) + "\n" +
                "    valorReal: " + toIndentedString(valorReal) + "\n" +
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
