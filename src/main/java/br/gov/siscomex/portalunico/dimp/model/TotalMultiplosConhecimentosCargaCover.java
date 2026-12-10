package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TotalMultiplosConhecimentosCargaCover", propOrder =
        {"freteCargaMoeda", "freteCargaValor", "freteCargaValorReal"
        })

@XmlRootElement(name = "TotalMultiplosConhecimentosCargaCover")
public class TotalMultiplosConhecimentosCargaCover {

    @XmlElement(name = "freteCargaMoeda")
    @ApiModelProperty(example = "USD", value = "Código da moeda negociada da carga principal. No caso de Duimp com múltiplos conhecimentos, esta moeda é utilizada como padrão para o somatório dos valores das cargas referenciadas (ISO-4217).<br>Tamanho: 3<br>Formato: 'AAA'")
    /**
     * Código da moeda negociada da carga principal. No caso de Duimp com múltiplos conhecimentos, esta moeda é utilizada como padrão para o somatório dos valores das cargas referenciadas (ISO-4217).<br>Tamanho: 3<br>Formato: 'AAA'
     **/
    private String freteCargaMoeda = null;

    @XmlElement(name = "freteCargaValor")
    @ApiModelProperty(example = "1234567890123456", value = "Quando se tratar de Duimp com múltiplos conhecimentos, corresponde ao valor na moeda negociada da soma dos valores de frete de todas as cargas referenciadas e o valor do frete da carga principal. Quando não se tratar de Duimp com múltiplos conhecimentos, conterá apenas o valor na moeda negociada da carga principal.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Quando se tratar de Duimp com múltiplos conhecimentos, corresponde ao valor na moeda negociada da soma dos valores de frete de todas as cargas referenciadas e o valor do frete da carga principal. Quando não se tratar de Duimp com múltiplos conhecimentos, conterá apenas o valor na moeda negociada da carga principal.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double freteCargaValor = null;

    @XmlElement(name = "freteCargaValorReal")
    @ApiModelProperty(example = "1234567890123456", value = "Quando se tratar de Duimp com múltiplos conhecimentos, corresponde ao valor em reais da soma dos valores de frete de todas as cargas referenciadas e o valor do frete da carga principal obtido na moeda negociada. Quando não se tratar de Duimp com múltiplos conhecimentos, conterá apenas o valor em reais da carga principal.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Quando se tratar de Duimp com múltiplos conhecimentos, corresponde ao valor em reais da soma dos valores de frete de todas as cargas referenciadas e o valor do frete da carga principal obtido na moeda negociada. Quando não se tratar de Duimp com múltiplos conhecimentos, conterá apenas o valor em reais da carga principal.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double freteCargaValorReal = null;

    /**
     * Código da moeda negociada da carga principal. No caso de Duimp com múltiplos conhecimentos, esta moeda é utilizada como padrão para o somatório dos valores das cargas referenciadas (ISO-4217).&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;AAA&#39;
     *
     * @return freteCargaMoeda
     **/
    @JsonProperty("freteCargaMoeda")
    public String getFreteCargaMoeda() {
        return freteCargaMoeda;
    }

    public void setFreteCargaMoeda(String freteCargaMoeda) {
        this.freteCargaMoeda = freteCargaMoeda;
    }

    public TotalMultiplosConhecimentosCargaCover freteCargaMoeda(String freteCargaMoeda) {
        this.freteCargaMoeda = freteCargaMoeda;
        return this;
    }

    /**
     * Quando se tratar de Duimp com múltiplos conhecimentos, corresponde ao valor na moeda negociada da soma dos valores de frete de todas as cargas referenciadas e o valor do frete da carga principal. Quando não se tratar de Duimp com múltiplos conhecimentos, conterá apenas o valor na moeda negociada da carga principal.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return freteCargaValor
     **/
    @JsonProperty("freteCargaValor")
    public Double getFreteCargaValor() {
        return freteCargaValor;
    }

    public void setFreteCargaValor(Double freteCargaValor) {
        this.freteCargaValor = freteCargaValor;
    }

    public TotalMultiplosConhecimentosCargaCover freteCargaValor(Double freteCargaValor) {
        this.freteCargaValor = freteCargaValor;
        return this;
    }

    /**
     * Quando se tratar de Duimp com múltiplos conhecimentos, corresponde ao valor em reais da soma dos valores de frete de todas as cargas referenciadas e o valor do frete da carga principal obtido na moeda negociada. Quando não se tratar de Duimp com múltiplos conhecimentos, conterá apenas o valor em reais da carga principal.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return freteCargaValorReal
     **/
    @JsonProperty("freteCargaValorReal")
    public Double getFreteCargaValorReal() {
        return freteCargaValorReal;
    }

    public void setFreteCargaValorReal(Double freteCargaValorReal) {
        this.freteCargaValorReal = freteCargaValorReal;
    }

    public TotalMultiplosConhecimentosCargaCover freteCargaValorReal(Double freteCargaValorReal) {
        this.freteCargaValorReal = freteCargaValorReal;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class TotalMultiplosConhecimentosCargaCover {\n" +
                "    freteCargaMoeda: " + toIndentedString(freteCargaMoeda) + "\n" +
                "    freteCargaValor: " + toIndentedString(freteCargaValor) + "\n" +
                "    freteCargaValorReal: " + toIndentedString(freteCargaValorReal) + "\n" +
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
