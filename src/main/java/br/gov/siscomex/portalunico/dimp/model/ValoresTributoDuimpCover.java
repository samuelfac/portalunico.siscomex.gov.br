package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ValoresTributoDuimpCover", propOrder =
        {"calculado", "aReduzir", "devido", "suspenso", "aRecolher", "recolhido", "diferido", "complementar", "juros", "multaOficio"
        })

@XmlRootElement(name = "ValoresTributoDuimpCover")
public class ValoresTributoDuimpCover {

    @XmlElement(name = "calculado")
    @ApiModelProperty(example = "1598.73", value = "Valor do tributo calculado em R$ (Reais).Para Duimp COM situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, este valor corresponde ao somatório dos valores \"originalmente devidos\" dos itens.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor do tributo calculado em R$ (Reais).Para Duimp COM situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, este valor corresponde ao somatório dos valores \"originalmente devidos\" dos itens.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double calculado = null;

    @XmlElement(name = "aReduzir")
    @ApiModelProperty(example = "135.7", value = "Valor a Reduzir do Tributo em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor a Reduzir do Tributo em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double aReduzir = null;

    @XmlElement(name = "devido")
    @ApiModelProperty(example = "201.12", value = "Valor do tributo devido em R$ (Reais). Para Duimp COM situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, este valor corresponde ao somatório dos valores \"a recolher\" dos itens.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor do tributo devido em R$ (Reais). Para Duimp COM situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, este valor corresponde ao somatório dos valores \"a recolher\" dos itens.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double devido = null;

    @XmlElement(name = "suspenso")
    @ApiModelProperty(example = "16.7", value = "Valor Suspenso do Tributo em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor Suspenso do Tributo em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double suspenso = null;

    @XmlElement(name = "aRecolher")
    @ApiModelProperty(example = "16.7", value = "Valor a Recolher do Imposto de Importação em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor a Recolher do Imposto de Importação em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double aRecolher = null;

    @XmlElement(name = "recolhido")
    @ApiModelProperty(example = "16.7", value = "Valores Recolhidos (pagos) do Tributo.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valores Recolhidos (pagos) do Tributo.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double recolhido = null;

    @XmlElement(name = "diferido")
    @ApiModelProperty(example = "16.7", value = "Valores Diferidos do Tributo.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valores Diferidos do Tributo.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double diferido = null;

    @XmlElement(name = "complementar")
    @ApiModelProperty(example = "16.7", value = "Valores complementares para pagamento por tributos.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valores complementares para pagamento por tributos.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double complementar = null;

    @XmlElement(name = "juros")
    @ApiModelProperty(example = "16.7", value = "Valores de cálculo de juros.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valores de cálculo de juros.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double juros = null;

    @XmlElement(name = "multaOficio")
    @ApiModelProperty(example = "16.7", value = "Valores de cálculo de multa Ofício.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valores de cálculo de multa Ofício.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double multaOficio = null;

    /**
     * Valor do tributo calculado em R$ (Reais).Para Duimp COM situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, este valor corresponde ao somatório dos valores \&quot;originalmente devidos\&quot; dos itens.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return calculado
     **/
    @JsonProperty("calculado")
    public Double getCalculado() {
        return calculado;
    }

    public void setCalculado(Double calculado) {
        this.calculado = calculado;
    }

    public ValoresTributoDuimpCover calculado(Double calculado) {
        this.calculado = calculado;
        return this;
    }

    /**
     * Valor a Reduzir do Tributo em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return aReduzir
     **/
    @JsonProperty("aReduzir")
    public Double getAReduzir() {
        return aReduzir;
    }

    public void setAReduzir(Double aReduzir) {
        this.aReduzir = aReduzir;
    }

    public ValoresTributoDuimpCover aReduzir(Double aReduzir) {
        this.aReduzir = aReduzir;
        return this;
    }

    /**
     * Valor do tributo devido em R$ (Reais). Para Duimp COM situação especial de despacho, cujo motivo (da situação especial de despacho) indique cobrança de tributo suspenso, este valor corresponde ao somatório dos valores \&quot;a recolher\&quot; dos itens.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return devido
     **/
    @JsonProperty("devido")
    public Double getDevido() {
        return devido;
    }

    public void setDevido(Double devido) {
        this.devido = devido;
    }

    public ValoresTributoDuimpCover devido(Double devido) {
        this.devido = devido;
        return this;
    }

    /**
     * Valor Suspenso do Tributo em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return suspenso
     **/
    @JsonProperty("suspenso")
    public Double getSuspenso() {
        return suspenso;
    }

    public void setSuspenso(Double suspenso) {
        this.suspenso = suspenso;
    }

    public ValoresTributoDuimpCover suspenso(Double suspenso) {
        this.suspenso = suspenso;
        return this;
    }

    /**
     * Valor a Recolher do Imposto de Importação em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return aRecolher
     **/
    @JsonProperty("aRecolher")
    public Double getARecolher() {
        return aRecolher;
    }

    public void setARecolher(Double aRecolher) {
        this.aRecolher = aRecolher;
    }

    public ValoresTributoDuimpCover aRecolher(Double aRecolher) {
        this.aRecolher = aRecolher;
        return this;
    }

    /**
     * Valores Recolhidos (pagos) do Tributo.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return recolhido
     **/
    @JsonProperty("recolhido")
    public Double getRecolhido() {
        return recolhido;
    }

    public void setRecolhido(Double recolhido) {
        this.recolhido = recolhido;
    }

    public ValoresTributoDuimpCover recolhido(Double recolhido) {
        this.recolhido = recolhido;
        return this;
    }

    /**
     * Valores Diferidos do Tributo.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return diferido
     **/
    @JsonProperty("diferido")
    public Double getDiferido() {
        return diferido;
    }

    public void setDiferido(Double diferido) {
        this.diferido = diferido;
    }

    public ValoresTributoDuimpCover diferido(Double diferido) {
        this.diferido = diferido;
        return this;
    }

    /**
     * Valores complementares para pagamento por tributos.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return complementar
     **/
    @JsonProperty("complementar")
    public Double getComplementar() {
        return complementar;
    }

    public void setComplementar(Double complementar) {
        this.complementar = complementar;
    }

    public ValoresTributoDuimpCover complementar(Double complementar) {
        this.complementar = complementar;
        return this;
    }

    /**
     * Valores de cálculo de juros.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return juros
     **/
    @JsonProperty("juros")
    public Double getJuros() {
        return juros;
    }

    public void setJuros(Double juros) {
        this.juros = juros;
    }

    public ValoresTributoDuimpCover juros(Double juros) {
        this.juros = juros;
        return this;
    }

    /**
     * Valores de cálculo de multa Ofício.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return multaOficio
     **/
    @JsonProperty("multaOficio")
    public Double getMultaOficio() {
        return multaOficio;
    }

    public void setMultaOficio(Double multaOficio) {
        this.multaOficio = multaOficio;
    }

    public ValoresTributoDuimpCover multaOficio(Double multaOficio) {
        this.multaOficio = multaOficio;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ValoresTributoDuimpCover {\n" +
                "    calculado: " + toIndentedString(calculado) + "\n" +
                "    aReduzir: " + toIndentedString(aReduzir) + "\n" +
                "    devido: " + toIndentedString(devido) + "\n" +
                "    suspenso: " + toIndentedString(suspenso) + "\n" +
                "    aRecolher: " + toIndentedString(aRecolher) + "\n" +
                "    recolhido: " + toIndentedString(recolhido) + "\n" +
                "    diferido: " + toIndentedString(diferido) + "\n" +
                "    complementar: " + toIndentedString(complementar) + "\n" +
                "    juros: " + toIndentedString(juros) + "\n" +
                "    multaOficio: " + toIndentedString(multaOficio) + "\n" +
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
