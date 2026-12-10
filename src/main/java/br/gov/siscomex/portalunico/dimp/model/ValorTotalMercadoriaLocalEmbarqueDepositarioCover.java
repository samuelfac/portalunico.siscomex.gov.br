package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ValorTotalMercadoriaLocalEmbarqueDepositarioCover", propOrder =
        {"valorMercadoriaLocalEmbarqueTotalDolar", "valorMercadoriaLocalEmbarqueTotalReal"
        })

@XmlRootElement(name = "ValorTotalMercadoriaLocalEmbarqueDepositarioCover")
public class ValorTotalMercadoriaLocalEmbarqueDepositarioCover {

    @XmlElement(name = "valorMercadoriaLocalEmbarqueTotalDolar")
    @ApiModelProperty(example = "30.22", value = "Valor total da mercadoria no local de embarque em R$ (Reais). <br> Para Duimps com situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, será retornado o valor nulo (**null**)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor total da mercadoria no local de embarque em R$ (Reais). <br> Para Duimps com situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, será retornado o valor nulo (**null**)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double valorMercadoriaLocalEmbarqueTotalDolar = null;

    @XmlElement(name = "valorMercadoriaLocalEmbarqueTotalReal")
    @ApiModelProperty(example = "30.22", value = "Valor total da mercadoria no local de embarque em US$ (Dólares). <br> Para Duimps com situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, será retornado o valor nulo (**null**)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor total da mercadoria no local de embarque em US$ (Dólares). <br> Para Duimps com situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, será retornado o valor nulo (**null**)<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double valorMercadoriaLocalEmbarqueTotalReal = null;

    /**
     * Valor total da mercadoria no local de embarque em R$ (Reais). &lt;br&gt; Para Duimps com situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, será retornado o valor nulo (**null**)&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorMercadoriaLocalEmbarqueTotalDolar
     **/
    @JsonProperty("valorMercadoriaLocalEmbarqueTotalDolar")
    public Double getValorMercadoriaLocalEmbarqueTotalDolar() {
        return valorMercadoriaLocalEmbarqueTotalDolar;
    }

    public void setValorMercadoriaLocalEmbarqueTotalDolar(Double valorMercadoriaLocalEmbarqueTotalDolar) {
        this.valorMercadoriaLocalEmbarqueTotalDolar = valorMercadoriaLocalEmbarqueTotalDolar;
    }

    public ValorTotalMercadoriaLocalEmbarqueDepositarioCover valorMercadoriaLocalEmbarqueTotalDolar(Double valorMercadoriaLocalEmbarqueTotalDolar) {
        this.valorMercadoriaLocalEmbarqueTotalDolar = valorMercadoriaLocalEmbarqueTotalDolar;
        return this;
    }

    /**
     * Valor total da mercadoria no local de embarque em US$ (Dólares). &lt;br&gt; Para Duimps com situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, será retornado o valor nulo (**null**)&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorMercadoriaLocalEmbarqueTotalReal
     **/
    @JsonProperty("valorMercadoriaLocalEmbarqueTotalReal")
    public Double getValorMercadoriaLocalEmbarqueTotalReal() {
        return valorMercadoriaLocalEmbarqueTotalReal;
    }

    public void setValorMercadoriaLocalEmbarqueTotalReal(Double valorMercadoriaLocalEmbarqueTotalReal) {
        this.valorMercadoriaLocalEmbarqueTotalReal = valorMercadoriaLocalEmbarqueTotalReal;
    }

    public ValorTotalMercadoriaLocalEmbarqueDepositarioCover valorMercadoriaLocalEmbarqueTotalReal(Double valorMercadoriaLocalEmbarqueTotalReal) {
        this.valorMercadoriaLocalEmbarqueTotalReal = valorMercadoriaLocalEmbarqueTotalReal;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ValorTotalMercadoriaLocalEmbarqueDepositarioCover {\n" +
                "    valorMercadoriaLocalEmbarqueTotalDolar: " + toIndentedString(valorMercadoriaLocalEmbarqueTotalDolar) + "\n" +
                "    valorMercadoriaLocalEmbarqueTotalReal: " + toIndentedString(valorMercadoriaLocalEmbarqueTotalReal) + "\n" +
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
